// Builds every design-token output from afnon-mihrab/tokens.json, the one source of truth:
//   app/src/main/java/tv/afnon/home/Tokens.java   (Java constants, names as the app uses them)
//   app/src/main/res/values/colors.xml            (window background etc.)
//   site/src/styles/tokens.css                    (CSS custom properties for the preview site)
// Night mode: afnon-mihrab/tokens.night.json overrides colours by the same paths (references follow), the usual
// Style Dictionary theme. Tokens.java gets both palettes, its colours as fields that Tokens.use(night) switches,
// and colors.xml the night colours that differ, as night_<name>.
// Colour schemes (Settings → Display → Colours): afnon-mihrab/tokens.themes.json, one override like the night one
// per scheme after tokens.json's own (lapis). Tokens.java gets each changed colour by scheme, which
// Tokens.use(theme, night) picks from (night mode's palette replaces any scheme), and tokens.css a
// .tv[data-theme='<id>'] block per scheme. colors.xml keeps lapis: the window behind the screens is never seen.
// `--check` writes nothing and fails if the app's committed outputs differ (for CI).
import StyleDictionary from 'style-dictionary';
import { readFileSync, writeFileSync, mkdirSync } from 'node:fs';
import { dirname, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

const root = resolve(dirname(fileURLToPath(import.meta.url)), '../..');
const check = process.argv.includes('--check');
const HEADER = 'Generated from afnon-mihrab/tokens.json by site/scripts/tokens.mjs. Do not edit: run `npm run tokens` in site/.';

const ext = (t) => t.$extensions?.['tv.afnon'] ?? {};
// Colours drop their group name (color.lapis-900 -> LAPIS_900); everything else keeps its full path.
const path = (t) => (t.path[0] === 'color' ? t.path.slice(1) : t.path);
const constName = (t) => ext(t).java ?? path(t).join('_').replace(/-/g, '_').toUpperCase() + (t.$type === 'duration' ? '_MS' : '');

/** "#AARRGGBB" from any CSS colour Style Dictionary resolved, as a Java int literal. */
const javaColor = (hex8android) => '0x' + hex8android.slice(1).toUpperCase();
const durationMs = (v) => {
  const m = /^([\d.]+)(ms|s|min)$/.exec(v);
  if (!m) throw new Error(`bad duration ${v}`);
  return Number(m[1]) * { ms: 1, s: 1000, min: 60000 }[m[2]];
};

/** Night values by Java name (colours only), filled in from tokens.night.json before the formats run. */
const night = new Map();
const nightAndroid = new Map();
/** Scheme ids in Settings order (lapis, then tokens.themes.json's), and each one's colours by Java name. */
const themeIds = ['lapis'];
const themeColors = [];

function javaLine(t) {
  const v = t.$value;
  switch (t.$type) {
    case 'color':
      // Not final: Tokens.use switches the palette, and every reader must see the field, not an inlined copy.
      return `static int ${constName(t)} = ${javaColor(v)};`;
    case 'dimension':
      return `static final float ${constName(t)} = ${parseFloat(v)}f;`;
    case 'number':
      return `static final float ${constName(t)} = ${v}f;`;
    case 'sizes':
      return `static final float[] ${constName(t)} = {${v.map((n) => `${n}f`).join(', ')}};`;
    case 'duration': {
      const ms = durationMs(v);
      if (ext(t).unit === 'min') return `static final int ${constName(t)} = ${ms / 60000};`;
      return `static final long ${constName(t)} = ${ms};`;
    }
    default:
      return null; // fontFamily, cubicBezier: not used as Java constants
  }
}

StyleDictionary.registerFormat({
  name: 'afnon/java',
  format: ({ dictionary }) => {
    const seen = new Set();
    const body = dictionary.allTokens
      .map((t) => {
        const line = javaLine(t);
        if (!line) return null;
        if (seen.has(constName(t))) throw new Error(`duplicate Java name ${constName(t)}`);
        seen.add(constName(t));
        const doc = `${t.path.join('.')}${t.$description ? ': ' + t.$description : ''}`;
        return `    /** ${doc.replace(/\*\//g, '* /')} */\n    ${line}`;
      })
      .filter(Boolean)
      .join('\n');
    const colors = dictionary.allTokens.filter((t) => t.$type === 'color');
    const byScheme = (t) => themeColors.map((m) => m.get(constName(t)) ?? t.$value);
    const varies = (t) => byScheme(t).some((v) => v !== t.$value);
    const changes = colors
      .filter((t) => night.get(constName(t)) !== t.$value || varies(t))
      .map((t) => `        ${constName(t)} = night ? ${javaColor(night.get(constName(t)))} : `
        + (varies(t) ? `Schemes.${constName(t)}[theme];` : `${javaColor(t.$value)};`))
      .join('\n');
    const schemes = colors.filter(varies)
      .map((t) => `        static final int[] ${constName(t)} = {${byScheme(t).map(javaColor).join(', ')}};`)
      .join('\n');
    return `package tv.afnon.home;

// ${HEADER}

/**
 * Design tokens in px at 1920×1080. Multiply lengths by {@link Ui#px}. Colours are the day palette in lapis until
 * {@link #use} switches them to another colour scheme (afnon-mihrab/tokens.themes.json) or to night mode's
 * (afnon-mihrab/tokens.night.json).
 */
final class Tokens {
    private Tokens() {}

${body}

    /** Colour schemes (Settings → Display → Colours) by the id Prefs saves, in Text.themes() order. */
    static final String[] THEMES = {${themeIds.map((id) => `"${id}"`).join(', ')}};

    /** Which of {@link #THEMES} the colours above are, by day. */
    static int theme;

    /** Whether the colours above are night mode's, which replace any scheme's. */
    static boolean night;

    /**
     * A colour scheme by day, or the night palette, for every colour above. Views take their colours when they are
     * built, so a screen in front rebuilds after a switch; the others build in the new palette when they next open.
     */
    static void use(int theme, boolean night) {
        if (theme < 0 || theme >= THEMES.length) theme = 0;
        if (Tokens.theme == theme && Tokens.night == night) return;
        Tokens.theme = theme;
        Tokens.night = night;
${changes}
    }

    /** Each colour that a scheme changes, by scheme in {@link #THEMES} order (also Settings' samples of each). */
    static final class Schemes {
${schemes}
    }
}
`;
  },
});

StyleDictionary.registerFormat({
  name: 'afnon/android-colors',
  format: ({ dictionary }) => {
    const name = (t) => path(t).join('_').replace(/-/g, '_');
    const colors = dictionary.allTokens.filter((t) => t.path[0] === 'color');
    const rows = colors.map((t) => `    <color name="${name(t)}">${t.$value}</color>`).join('\n');
    const nightRows = colors
      .filter((t) => nightAndroid.get(name(t)) !== t.$value)
      .map((t) => `    <color name="night_${name(t)}">${nightAndroid.get(name(t))}</color>`)
      .join('\n');
    return `<?xml version="1.0" encoding="utf-8"?>\n<!-- ${HEADER} -->\n<resources>\n${rows}\n`
      + `    <!-- Night mode (tokens.night.json): the colours that differ. -->\n${nightRows}\n</resources>\n`;
  },
});

const DAY = resolve(root, 'afnon-mihrab/tokens.json');
const NIGHT = resolve(root, 'afnon-mihrab/tokens.night.json');
const THEMES = resolve(root, 'afnon-mihrab/tokens.themes.json');

// Every night or scheme token must override a day one: a misspelt path would otherwise add a colour nothing reads.
const leaves = (o, at = []) => Object.entries(o).flatMap(([k, v]) =>
  k.startsWith('$') || typeof v !== 'object' ? [] : '$value' in v ? [[...at, k].join('.')] : leaves(v, [...at, k]));
const dayTokens = JSON.parse(readFileSync(DAY, 'utf8'));
const dayPaths = new Set(leaves(dayTokens));
const themes = JSON.parse(readFileSync(THEMES, 'utf8'));
const schemeIds = Object.keys(themes).filter((k) => !k.startsWith('$'));
const overrides = [['tokens.night.json', JSON.parse(readFileSync(NIGHT, 'utf8'))],
  ...schemeIds.map((id) => [`tokens.themes.json "${id}"`, themes[id]])];
for (const [name, tokens] of overrides) {
  const unknown = leaves(tokens).filter((p) => !dayPaths.has(p));
  if (unknown.length) {
    console.error(`${name} has paths that tokens.json lacks:\n  ` + unknown.join('\n  '));
    process.exit(1);
  }
}

// The night theme: tokens.json underneath, tokens.night.json on top; references resolve against the merge.
const sdNight = new StyleDictionary({
  include: [DAY],
  source: [NIGHT],
  log: { verbosity: 'silent', warnings: 'error' },
  platforms: {
    java: { transforms: ['attribute/cti', 'name/constant', 'color/hex8android'] },
    android: { transforms: ['attribute/cti', 'name/snake', 'color/hex8android'] },
    css: { transforms: ['attribute/cti', 'name/kebab', 'color/css'] },
  },
});
for (const t of (await sdNight.getPlatformTokens('java')).allTokens) if (t.$type === 'color') night.set(constName(t), t.$value);
/** The site's night block: every colour whose resolved value differs at night, as a literal (a var() reference
 *  resolves where it is declared, on :root, so references must be repeated with their night value). */
const nightCss = new Map();
for (const t of (await sdNight.getPlatformTokens('css')).allTokens) if (t.$type === 'color') nightCss.set(t.name, t.$value);
for (const t of (await sdNight.getPlatformTokens('android')).allTokens) {
  if (t.path[0] === 'color') nightAndroid.set(path(t).join('_').replace(/-/g, '_'), t.$value);
}

// Each colour scheme the same way: tokens.json with the scheme on top. Lapis is tokens.json itself, so its colours
// are Tokens.java's field values (an empty map: every colour falls back to the day value).
const merge = (a, b) => {
  const out = { ...a };
  for (const [k, v] of Object.entries(b)) {
    out[k] = v && typeof v === 'object' && !('$value' in v) && a[k] ? merge(a[k], v) : v;
  }
  return out;
};
themeColors.push(new Map());
/** The site's block for each scheme after lapis: its id and every colour's resolved value (as for night). */
const themeCss = [];
for (const id of schemeIds) {
  const sdTheme = new StyleDictionary({
    tokens: merge(dayTokens, themes[id]),
    log: { verbosity: 'silent', warnings: 'error' },
    platforms: {
      java: { transforms: ['attribute/cti', 'name/constant', 'color/hex8android'] },
      css: { transforms: ['attribute/cti', 'name/kebab', 'color/css'] },
    },
  });
  const java = new Map(), css = new Map();
  for (const t of (await sdTheme.getPlatformTokens('java')).allTokens) if (t.$type === 'color') java.set(constName(t), t.$value);
  for (const t of (await sdTheme.getPlatformTokens('css')).allTokens) if (t.$type === 'color') css.set(t.name, t.$value);
  themeIds.push(id);
  themeColors.push(java);
  themeCss.push([id, css]);
}

const sd = new StyleDictionary({
  source: [DAY],
  log: { verbosity: 'silent', warnings: 'error' },
  platforms: {
    css: {
      transforms: ['attribute/cti', 'name/kebab', 'color/css', 'fontFamily/css', 'cubicBezier/css'],
      buildPath: resolve(root, 'site/src/styles') + '/',
      files: [{ destination: 'tokens.css', format: 'css/variables', options: { outputReferences: true, fileHeader: () => [HEADER] } }],
    },
    java: {
      transforms: ['attribute/cti', 'name/constant', 'color/hex8android'],
      buildPath: resolve(root, 'app/src/main/java/tv/afnon/home') + '/',
      files: [{ destination: 'Tokens.java', format: 'afnon/java' }],
    },
    android: {
      transforms: ['attribute/cti', 'name/snake', 'color/hex8android'],
      buildPath: resolve(root, 'app/src/main/res/values') + '/',
      files: [{ destination: 'colors.xml', format: 'afnon/android-colors' }],
    },
  },
});

let stale = [];
// The CSS is gitignored and rebuilt with the site, so --check covers only the app's committed files.
for (const platform of check ? ['java', 'android'] : ['css', 'java', 'android']) {
  for (let { output, destination } of await sd.formatPlatform(platform)) {
    if (platform === 'css') {
      const day = (await sd.getPlatformTokens('css')).allTokens.filter((t) => t.$type === 'color');
      for (const [id, css] of themeCss) {
        const lines = day.filter((t) => css.get(t.name) !== t.$value).map((t) => `  --${t.name}: ${css.get(t.name)};`);
        output += `\n/* Colour scheme "${id}" (afnon-mihrab/tokens.themes.json): the colours that differ, on the TV stage. */\n`
          + `.tv[data-theme='${id}'] {\n${lines.join('\n')}\n}\n`;
      }
      // Night mode last, so that it wins over any scheme.
      const lines = day.filter((t) => nightCss.get(t.name) !== t.$value).map((t) => `  --${t.name}: ${nightCss.get(t.name)};`);
      output += `\n/* Night mode (afnon-mihrab/tokens.night.json): the colours that differ, on the TV stage. */\n`
        + `.tv[data-night] {\n${lines.join('\n')}\n}\n`;
    }
    let old = null;
    try { old = readFileSync(destination, 'utf8'); } catch {}
    if (old === output) continue;
    if (check) { stale.push(destination); continue; }
    mkdirSync(dirname(destination), { recursive: true });
    writeFileSync(destination, output);
    console.log('wrote', destination.slice(root.length + 1));
  }
}
if (stale.length) {
  console.error('Out of date with tokens.json (run `npm run tokens` in site/):\n  ' + stale.join('\n  '));
  process.exit(1);
}
