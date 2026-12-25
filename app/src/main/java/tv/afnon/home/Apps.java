package tv.afnon.home;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.ImageView;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** The apps Afnon shows: which exist, their names and icons, launching, and the saved favourites order. */
final class Apps {
    private Apps() {}

    /** Home's favourites row is never shorter than this: when fewer are saved, other apps fill it. */
    static final int FAVOURITE_SLOTS = 4;
    /** How many favourites can be saved: Home shows them all at once, the tiles narrowing to fit five or six. */
    static final int FAVOURITES_MAX = 6;

    private static final String[] DEFAULT_FAVOURITES = {
        "com.google.android.youtube.tv", "net.mbc.shahidTV", "dev.ctv.tv", "com.tcl.browser"};
    /** Home's "More" row picks these first (minus favourites), then fills from the rest. */
    static final String[] MORE_FIRST = {
        "com.google.android.youtube.tvmusic", "com.android.vending", "com.tcl.ui_mediaCenter",
        "com.alphainventor.filemanager", "com.sami.salaty_tv"};
    /**
     * Never listed: this launcher, the previous one, the TV's own input/Live TV plumbing, and TCL's remote pairing
     * service, whose launcher entry is only a test screen ("TCL_BT_RCU_Service").
     */
    private static final Set<String> HIDDEN = new HashSet<>(Arrays.asList(
        "tv.afnon.home", "com.gathin.tvhome", "com.tcl.suspension", "com.tcl.tv", "com.tcl.tcl_bt_rcu_service"));

    private static final Map<String, String> AR_NAMES = new HashMap<>();
    private static final Map<String, String> EN_NAMES = new HashMap<>();
    static {
        AR_NAMES.put("com.google.android.youtube.tv", "يوتيوب");
        AR_NAMES.put("net.mbc.shahidTV", "شاهد");
        AR_NAMES.put("com.google.android.youtube.tvmusic", "يوتيوب ميوزك");
        AR_NAMES.put("com.android.vending", "متجر Play");
        AR_NAMES.put("com.tcl.ui_mediaCenter", "مشغل الوسائط");
        AR_NAMES.put("com.sami.salaty_tv", "صلاتي");
        AR_NAMES.put("com.android.tv.settings", "الإعدادات");
        AR_NAMES.put("com.google.android.play.games", "ألعاب Google Play");
        EN_NAMES.put("com.google.android.youtube.tv", "YouTube");
        EN_NAMES.put("net.mbc.shahidTV", "Shahid");
        EN_NAMES.put("com.android.vending", "Play Store");
    }

    private static List<String> cached;
    private static long cachedAt;

    /** Drops the cached app list, after an install or uninstall. */
    static void forget() { cached = null; }

    /**
     * Every app that has a TV or a phone-style launcher entry, one per package, not hidden. Cached for two
     * seconds: one screen build asks several times, and each query is slow on this TV.
     *
     * A phone-style entry alone does not count for a preinstalled, never-updated system app, unless Afnon knows it
     * by name or it is a saved favourite: on a Xiaomi MiTV-MOOQ0 those are Clock, MediaTek's Netflix watcher and a
     * vendor disclaimer screen, which showed up on Home as "com.mediatek.tv.serv…". Sideloaded phone apps still count.
     */
    static synchronized List<String> installed(Context c) {
        long now = android.os.SystemClock.uptimeMillis();
        if (cached != null && now - cachedAt < 2000) return new ArrayList<>(cached);
        PackageManager pm = c.getPackageManager();
        Set<String> found = new LinkedHashSet<>();
        Set<String> known = null;
        for (ResolveInfo r : pm.queryIntentActivities(
                new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER), 0)) {
            String p = r.activityInfo.packageName;
            if (!HIDDEN.contains(p)) found.add(p);
        }
        for (ResolveInfo r : pm.queryIntentActivities(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER), 0)) {
            String p = r.activityInfo.packageName;
            if (HIDDEN.contains(p) || found.contains(p)) continue;
            int flags = r.activityInfo.applicationInfo.flags;
            boolean stock = (flags & android.content.pm.ApplicationInfo.FLAG_SYSTEM) != 0
                && (flags & android.content.pm.ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) == 0;
            if (stock) {
                if (known == null) known = known(c);
                if (!known.contains(p)) continue;
            }
            found.add(p);
        }
        cached = new ArrayList<>(found);
        cachedAt = now;
        return new ArrayList<>(cached);
    }

    /** Packages Afnon names, suggests or was told to keep on Home: always listed when installed. */
    private static Set<String> known(Context c) {
        Set<String> out = new HashSet<>(Arrays.asList(DEFAULT_FAVOURITES));
        out.addAll(Arrays.asList(MORE_FIRST));
        out.addAll(AR_NAMES.keySet());
        out.addAll(EN_NAMES.keySet());
        out.addAll(favourites(c));
        return out;
    }

    /** Favourites first, in their saved order; then the rest by name in the screen's language. */
    static List<String> sorted(Context c, Text t) {
        List<String> all = installed(c);
        List<String> favs = favourites(c);
        List<String> rest = new ArrayList<>();
        for (String p : all) if (!favs.contains(p)) rest.add(p);
        Collator col = Collator.getInstance(t.locale());
        Map<String, String> names = new HashMap<>();
        for (String p : rest) names.put(p, name(c, t, p));
        rest.sort((a, b) -> col.compare(names.get(a), names.get(b)));
        List<String> out = new ArrayList<>();
        for (String p : favs) if (all.contains(p)) out.add(p);
        out.addAll(rest);
        return out;
    }

    /**
     * Home's "More" row: the preferred picks that are installed and not on the favourites row, filled up from the
     * rest. The row is what Home shows (slots), not only the saved favourites: when a saved one isn't installed,
     * another app fills its slot and would otherwise show twice.
     */
    static List<String> more(Context c, Text t, int count) {
        List<String> favs = slots(c, t);
        List<String> all = installed(c);
        List<String> out = new ArrayList<>();
        for (String p : MORE_FIRST) if (out.size() < count && all.contains(p) && !favs.contains(p)) out.add(p);
        for (String p : sorted(c, t)) if (out.size() < count && !favs.contains(p) && !out.contains(p)) out.add(p);
        return out;
    }

    // ---------------------------------------------------------------- favourites

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("afnon", Context.MODE_PRIVATE);
    }

    /**
     * The saved favourites, in Home order. Uninstalled ones are kept, so a reinstall brings them back; with those
     * there may be more than the {@link #FAVOURITES_MAX} Home shows.
     */
    static List<String> favourites(Context c) {
        String s = prefs(c).getString("favourites", null);
        if (s == null) return new ArrayList<>(Arrays.asList(DEFAULT_FAVOURITES));
        List<String> out = new ArrayList<>();
        for (String p : s.split(",")) if (!p.isEmpty()) out.add(p);
        return out;
    }

    /**
     * Home's favourites row: the saved favourites that are installed, up to {@link #FAVOURITES_MAX}, topped up to
     * {@link #FAVOURITE_SLOTS} from the rest if fewer are saved or some went away. Fewer on a TV with fewer apps;
     * Home shows the missing ones as empty tiles.
     */
    static List<String> slots(Context c, Text t) {
        List<String> installed = installed(c);
        List<String> out = new ArrayList<>();
        for (String p : favourites(c)) if (installed.contains(p) && out.size() < FAVOURITES_MAX) out.add(p);
        for (String p : sorted(c, t)) if (out.size() < FAVOURITE_SLOTS && !out.contains(p)) out.add(p);
        return out;
    }

    /**
     * Saves Home's row as someone arranged it. A saved app that isn't installed just now was never on the row for
     * them to remove, so it keeps its place and comes back with a reinstall.
     */
    static void saveFavourites(Context c, List<String> shown) {
        List<String> out = new ArrayList<>(shown);
        // The defaults are not anyone's choice: only what was saved is kept.
        if (prefs(c).contains("favourites")) {
            List<String> installed = installed(c), saved = favourites(c);
            for (int i = 0; i < saved.size(); i++) {
                String p = saved.get(i);
                if (!installed.contains(p) && !out.contains(p)) out.add(Math.min(i, out.size()), p);
            }
        }
        prefs(c).edit().putString("favourites", TextUtils.join(",", out)).apply();
    }

    // ---------------------------------------------------------------- one app

    static String name(Context c, Text t, String pkg) {
        if (t.ar && AR_NAMES.containsKey(pkg)) return AR_NAMES.get(pkg);
        if (EN_NAMES.containsKey(pkg)) return EN_NAMES.get(pkg);
        try {
            PackageManager pm = c.getPackageManager();
            return pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString();
        } catch (PackageManager.NameNotFoundException e) {
            return pkg;
        }
    }

    static Drawable icon(Context c, String pkg) {
        if (pkg == null) return null;
        try {
            return c.getPackageManager().getApplicationIcon(pkg);
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    /** The app's icon at its largest density, for Home's icons-only favourites; null if it has none of its own. */
    static Drawable largeIcon(Context c, String pkg) {
        if (pkg == null) return null;
        try {
            PackageManager pm = c.getPackageManager();
            ApplicationInfo info = pm.getApplicationInfo(pkg, 0);
            if (info.icon == 0) return null;
            return pm.getResourcesForApplication(info).getDrawableForDensity(info.icon, DisplayMetrics.DENSITY_XXXHIGH, null);
        } catch (PackageManager.NameNotFoundException | Resources.NotFoundException e) {
            return null;
        }
    }

    /**
     * Whether an icon fills its square, so it can be a tile by itself. A round one, one with a clear background or
     * margins, or one that isn't square doesn't: it is drawn small and looked at near its corners and sides. Corners
     * as round as a tile's still count as filled.
     */
    static boolean fillsSquare(Drawable d) {
        if (d == null || d.getIntrinsicWidth() != d.getIntrinsicHeight()) return false;
        int size = 48, last = size - 1, side = 2, corner = 5, mid = size / 2;
        Bitmap b = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Rect was = d.copyBounds();
        d.setBounds(0, 0, size, size);
        d.draw(new Canvas(b));
        d.setBounds(was);
        int[][] at = {{corner, corner}, {last - corner, corner}, {corner, last - corner}, {last - corner, last - corner},
            {side, mid}, {last - side, mid}, {mid, side}, {mid, last - side}};
        boolean fills = true;
        for (int[] p : at) fills &= Color.alpha(b.getPixel(p[0], p[1])) > 200;
        b.recycle();
        return fills;
    }

    /**
     * Shows an app's icon. In night mode it is multiplied by color.app-icon-tint: one colour filter on the
     * drawable (ImageView mutates it first, so the icon elsewhere is untouched), dimmer and a little warm, so a
     * bright logo doesn't glare. No extra view or layer. By day there is no filter.
     */
    static void showIcon(ImageView v, Drawable d) {
        if (d == null) return;
        v.setImageDrawable(d);
        if (Tokens.night) v.setColorFilter(Tokens.APP_ICON_TINT, PorterDuff.Mode.MULTIPLY);
    }

    /** Opens the app's TV entry, or its phone-style one; back at its main screen, not wherever it was left. */
    /** The app's TV launch intent, or its phone one, or null if it isn't installed. */
    static Intent launchIntent(Context c, String pkg) {
        PackageManager pm = c.getPackageManager();
        Intent i = pm.getLeanbackLaunchIntentForPackage(pkg);
        return i != null ? i : pm.getLaunchIntentForPackage(pkg);
    }

    static void launch(Context c, String pkg) {
        Intent i = launchIntent(c, pkg);
        if (i == null) return;
        try {
            c.startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED));
        } catch (ActivityNotFoundException | SecurityException ignored) {
            // The app went away or refuses outside launches; stay where we are.
        }
    }

    static boolean isLatin(String s) {
        for (int i = 0; i < s.length(); i++) if (Character.UnicodeBlock.of(s.charAt(i)) == Character.UnicodeBlock.ARABIC) return false;
        return true;
    }
}
