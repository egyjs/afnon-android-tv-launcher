// The app's data, read from its Java sources by scripts/extract.mjs.
import citiesJson from '../data/cities.json';
import methodsJson from '../data/methods.json';
import regionsJson from '../data/regions.json';
import stationsJson from '../data/stations.json';
import tokensJson from '../../../afnon-mihrab/tokens.json';
import themesJson from '../../../afnon-mihrab/tokens.themes.json';

export type City = (typeof citiesJson)[number];
export type Station = (typeof stationsJson)[number];

export const CITIES: City[] = citiesJson;
export const METHODS: string[] = methodsJson;
/** Each region's countries (English names), in the order of the regions string list. */
export const REGIONS: string[][] = regionsJson;
export const STATIONS: Station[] = stationsJson;

/** Viewer preferences, as Afnon Settings keeps them on the TV. Saved in this browser only. */
export type Prefs = {
  city: string;
  method: string | null; // null: the city's own method
  hanafi: boolean;
  hijriOffset: number;
  clock: 'system' | '12' | '24';
  digits: 'auto' | 'eastern' | 'western';
  remind: number;
  adhan: boolean;
  station: string;
  voice?: string; voiceFajr?: string; // adhan voices (Adhans ids); unset: the app's defaults
  radioResume?: boolean; radioDark?: number; // Settings' radio rows
  adjust?: number[]; // Settings → Adjust the times: minutes added to Fajr…Isha, −30 to +30 (Prefs.adjustments)
  night?: boolean; // night mode (Prefs.night): tokens.night.json's palette
  theme?: string; // Settings → Display → Colours (Prefs.theme): one of THEMES; unset is lapis
  saver?: (typeof SAVERS)[number]; saverTime?: boolean; // Settings → Display → Screensaver (Prefs.saver); saverTime on when unset
  favIcons?: boolean; // Home's favourites as icons only (Prefs.favIconsOnly)
};

/** Colour schemes (Tokens.THEMES): lapis (tokens.json), then tokens.themes.json's, as Text.themes() names them. */
export const THEMES = ['lapis', ...Object.keys(themesJson).filter((k) => !k.startsWith('$'))];
export const themeOf = (p: Prefs) => Math.max(0, THEMES.indexOf(p.theme ?? 'lapis'));
/** Each scheme's sample in Settings' Colours list: its ground and, in the middle, its raised colour. */
export const THEME_SWATCHES = THEMES.map((id) => (['lapis-900', 'lapis-700'] as const).map((k) =>
  (id === 'lapis' ? tokensJson.color[k] : (themesJson as Record<string, any>)[id].color[k]).$value as string));

/** What the screensaver shows (Prefs.SAVER_*), as Text.savers() names them. */
export const SAVERS = ['prayer', 'mushaf', 'revelation', 'day'] as const;
export const saverOf = (p: Prefs) => Math.max(0, SAVERS.indexOf(p.saver ?? 'prayer'));

/** The six adjustments, zeros when unset. */
export const adjustOf = (p: Prefs) => [0, 1, 2, 3, 4, 5].map((i) => Math.max(-30, Math.min(30, p.adjust?.[i] ?? 0)));

export const DEFAULT_PREFS: Prefs = {
  city: 'cairo', method: null, hanafi: false, hijriOffset: 0, clock: 'system', digits: 'auto',
  remind: 15, adhan: true, station: 'cairo',
};

export const cityOf = (p: Prefs) => CITIES.find((c) => c.id === p.city) ?? CITIES[0];
export const methodOf = (p: Prefs) => p.method ?? cityOf(p).method;
export const stationOf = (p: Prefs) => STATIONS.find((s) => s.id === p.station) ?? STATIONS[0];
