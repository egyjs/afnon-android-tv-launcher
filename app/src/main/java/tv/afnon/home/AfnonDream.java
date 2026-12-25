package tv.afnon.home;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.service.dreams.DreamService;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Date;
import java.util.Random;

/**
 * The screensaver (design/Screensaver.dc.html), as the TV's system screensaver so it starts from any app after
 * the idle timeout: black, a dim arch outline, the clock, the date and the next prayer. The whole group moves to
 * a new spot every 60 seconds, fading out and in, so nothing burns into the panel. Not interactive: any key wakes
 * the TV back to whatever was on.
 *
 * Settings → Display → Screensaver can show the Quran's verses instead (Mushaf), one after another from where they
 * stopped last time, first surah to last or in the order of revelation, or one verse all day; with the translation in
 * English and, unless it is turned off, a line with the time and the next prayer. Each verse has its own spot, and the
 * verse of the day a new one every 60 seconds, so nothing burns in.
 */
public class AfnonDream extends DreamService {

    private static final float W = 440, H = 640;
    private static final long DRIFT_MS = 60_000, FADE_MS = 800;

    /** True while the screensaver is showing; the reminders wait for it, and it steps aside for the call. */
    static boolean running;
    /** Test only (`--es test saver`): when the screensaver acts as if a prayer's time has begun; 0 for never. */
    static long testCallAt;

    private final Handler tick = new Handler(Looper.getMainLooper());
    private final Random random = new Random();
    private Text t;
    private FrameLayout root, group;
    private TextView clock, date, next, left;
    /** The clock's ص/م font where its digits are Marcellus; else null. */
    private Typeface marker;
    private PrayerDay day;
    private long lastDrift, lastMinute = -1;
    /** The radio line under the countdown, and the screen-off step while it plays (Settings → Radio). */
    private LinearLayout radioRow;
    private RadioBars radioBars;
    private TextView radioText;
    private long dreamStart;
    private boolean dark;

    // ---- the Quran's verses (Settings → Display → Screensaver)

    /** The widest a verse gets, and the tallest: the safe area's height. Longer verses take smaller steps to fit. */
    private static final float VERSE_W = 1480, VERSE_H = 1080 - 2 * 56;
    /** The verse of the day moves about, so it leaves at least this much of the height free, if its text can. */
    private static final float DAILY_ROOM = 160;

    /** Prefs.SAVER_*, and whether it is one of the verses' (false too when their text can't be read). */
    private int saver;
    private boolean verses;
    /** Counts attaches and detaches: what an earlier one started (the text's reading, a fade) sees it is over. */
    private int session;
    private Mushaf mushaf;
    private int surah, ayah;
    private TextView basmala, arabic, translation, reference, footer;
    /**
     * When the verse on screen came up, and how long it stays; 0 while none is up or one is fading. As
     * SystemClock.elapsedRealtime, less the time the screen was dark (since darkAt) for the radio.
     */
    private long verseAt, verseFor, darkAt;

    private final Runnable everySecond = new Runnable() {
        @Override
        public void run() {
            render();
            long now = System.currentTimeMillis();
            if (verses) {
                // Not while the screen is dark for the radio: no verse goes by unseen.
                if (verseAt > 0 && !dark && SystemClock.elapsedRealtime() - verseAt >= verseFor) nextVerse();
            } else if (now - lastDrift >= DRIFT_MS) drift(true);
            tick.postDelayed(this, 1000 - (now % 1000) + 5);
        }
    };

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        // Android may attach the same instance again: nothing from the last time counts.
        session++;
        mushaf = null;
        verseAt = 0;
        setInteractive(false);
        setFullscreen(true);
        setScreenBright(false);
        Ui.init(this);
        t = Screen.loadText(this);
        // Night mode dims the screensaver's text and arch too (tokens.night.json, screensaver.*).
        Prefs.usePalette(this);
        int ink = Tokens.SCREENSAVER_TEXT, dim = Tokens.SCREENSAVER_TEXT_DIM, gold = Tokens.SCREENSAVER_NEXT;

        Typeface ui = getResources().getFont(R.font.alexandria_regular);
        Typeface display = getResources().getFont(t.ar ? R.font.amiri_regular : R.font.marcellus_regular);
        Typeface numbers = numbers();

        root = new FrameLayout(this);
        root.setBackgroundColor(Tokens.SCREENSAVER_GROUND);
        root.setLayoutDirection(t.ar ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);
        root.setClipChildren(false);
        setContentView(root);

        saver = Prefs.saver(this);
        verses = saver != Prefs.SAVER_PRAYER;
        if (verses) versesUp(ui, ink, dim, gold);
        else prayerUp(ui, display, numbers, ink, dim, gold);
    }

    /** The clock, the date and the next prayer inside the arch (design/Screensaver.dc.html). */
    private void prayerUp(Typeface ui, Typeface display, Typeface numbers, int ink, int dim, int gold) {
        group = new FrameLayout(this);
        group.addView(new Outline(this), new FrameLayout.LayoutParams(-1, -1));
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setGravity(Gravity.CENTER_HORIZONTAL);
        clock = text(numbers, 128, ink);
        clock.setTextDirection(t.ar ? View.TEXT_DIRECTION_RTL : View.TEXT_DIRECTION_LTR);
        date = text(ui, 24, dim);
        View rule = new View(this);
        rule.setBackgroundColor(Tokens.SCREENSAVER_ARCH_LINE);
        next = text(ui, 28, gold);
        next.setTextDirection(t.ar ? View.TEXT_DIRECTION_RTL : View.TEXT_DIRECTION_LTR);
        left = text(ui, 24, dim);
        col.addView(clock, wrap(0));
        col.addView(date, wrap(10));
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(Ui.ipx(80), Math.max(1, Ui.ipx(1)));
        rlp.topMargin = Ui.ipx(10 + 18);
        rlp.bottomMargin = Ui.ipx(18);
        col.addView(rule, rlp);
        col.addView(next, wrap(10));
        col.addView(left, wrap(10));
        col.addView(radioRow(ui, dim, gold), wrap(22));
        Screen.lineHeight(clock, 1f);
        FrameLayout.LayoutParams clp = new FrameLayout.LayoutParams(-1, -2, Gravity.TOP);
        clp.leftMargin = Ui.ipx(20);
        clp.rightMargin = Ui.ipx(20);
        clp.topMargin = Ui.ipx(190);
        group.addView(col, clp);
        group.setClipChildren(false);
        // Pinned to the physical top-left, so the drift's translation means the same in Arabic and English.
        root.addView(group, new FrameLayout.LayoutParams(Ui.ipx(W), Ui.ipx(H), Gravity.TOP | Gravity.LEFT));

        // The design's own spot first; drifting starts a minute later.
        place(1140, 250);
        lastDrift = System.currentTimeMillis();
    }

    /** The radio line: the bars and the station, shown while it plays. */
    private LinearLayout radioRow(Typeface ui, int dim, int gold) {
        radioRow = new LinearLayout(this);
        radioRow.setGravity(Gravity.CENTER_VERTICAL);
        radioBars = new RadioBars(this, 3);
        radioBars.setColor(gold);
        radioRow.addView(radioBars, new LinearLayout.LayoutParams(Ui.ipx(22), Ui.ipx(20)));
        radioText = text(ui, 22, dim);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(-2, -2);
        tlp.setMarginStart(Ui.ipx(12));
        radioRow.addView(radioText, tlp);
        return radioRow;
    }

    /** The verse, its translation in English, its reference, and the line with the time. Empty until it is read. */
    private void versesUp(Typeface ui, int ink, int dim, int gold) {
        Typeface amiri = getResources().getFont(R.font.amiri_regular);
        group = new FrameLayout(this);
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setGravity(Gravity.CENTER_HORIZONTAL);
        basmala = text(amiri, 40, dim);
        arabic = text(amiri, Tokens.VERSE_ARABIC_SIZES[0], gold);
        for (TextView v : new TextView[] {basmala, arabic}) {
            v.setTextDirection(View.TEXT_DIRECTION_RTL);
            v.setTextLocale(new java.util.Locale("ar"));
            v.setIncludeFontPadding(false);   // quranSize leaves its own room
        }
        translation = text(ui, Tokens.VERSE_ENGLISH_SIZES[0], ink);
        // The width showVerse measures with, or the layout would wrap the text at the screen's.
        // Lines of even length, so no word is left alone on the last.
        for (TextView v : new TextView[] {basmala, arabic, translation}) {
            v.setMaxWidth(Ui.ipx(VERSE_W));
            v.setBreakStrategy(android.text.Layout.BREAK_STRATEGY_BALANCED);
        }
        translation.setTextDirection(View.TEXT_DIRECTION_LTR);
        translation.setLineSpacing(0, 1.25f);
        reference = text(ui, 24, dim);
        footer = text(ui, 24, dim);
        col.addView(basmala, wrap(0));
        col.addView(arabic, wrap(0));
        col.addView(translation, wrap(20));
        col.addView(reference, wrap(18));
        View rule = new View(this);
        rule.setBackgroundColor(Tokens.SCREENSAVER_ARCH_LINE);
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(Ui.ipx(80), Math.max(1, Ui.ipx(1)));
        rlp.topMargin = Ui.ipx(24);
        col.addView(rule, rlp);
        col.addView(footer, wrap(20));
        col.addView(radioRow(ui, dim, gold), wrap(16));
        boolean time = Prefs.saverTime(this);
        rule.setVisibility(time ? View.VISIBLE : View.GONE);
        footer.setVisibility(time ? View.VISIBLE : View.GONE);
        group.addView(col, new FrameLayout.LayoutParams(-2, -2));
        group.setAlpha(0f);
        root.addView(group, new FrameLayout.LayoutParams(-2, -2, Gravity.TOP | Gravity.LEFT));

        if (saver != Prefs.SAVER_DAY) {
            int[] from = Prefs.saverVerse(this, saver);
            surah = from[0];
            ayah = from[1];
        }
        // The text is about 1.3 MB: read off the main thread. Without it, the next prayer as before.
        boolean english = !t.ar;
        int mine = session;
        new Thread(() -> {
            Mushaf m = Mushaf.load(this, english);
            tick.post(() -> {
                if (mine != session) return;
                mushaf = m;
                if (m != null) {
                    if (saver == Prefs.SAVER_DAY) verseOfTheDay();
                    showVerse();
                    group.animate().alpha(1f).setDuration(FADE_MS).start();
                    return;
                }
                verses = false;
                root.removeView(group);
                prayerUp(ui, getResources().getFont(t.ar ? R.font.amiri_regular : R.font.marcellus_regular), numbers(), ink, dim, gold);
                lastMinute = -1;
                render();
            });
        }, "mushaf").start();
    }

    /** The same verse all day, by the TV's date alone, and the next one tomorrow. */
    private void verseOfTheDay() {
        int[] v = mushaf.ofDay(java.time.LocalDate.now().toEpochDay());
        surah = v[0];
        ayah = v[1];
    }

    /** The verse at {@link #surah}:{@link #ayah}, as large as fits, in a spot of its own; in order, saved to resume. */
    private void showVerse() {
        Mushaf.Verse v = mushaf.get(surah, ayah);
        surah = v.surah;
        ayah = v.ayah;
        boolean daily = saver == Prefs.SAVER_DAY;
        if (!daily) Prefs.setSaverVerse(this, saver, surah, ayah);
        basmala.setText(quran(v.basmala, basmala));
        basmala.setVisibility(v.basmala == null ? View.GONE : View.VISIBLE);
        arabic.setText(quran(v.arabic, arabic));
        translation.setText(v.translation);
        translation.setVisibility(v.translation == null ? View.GONE : View.VISIBLE);
        reference.setText(t.verseRef(surah, ayah));

        int w = View.MeasureSpec.makeMeasureSpec(Ui.ipx(VERSE_W), View.MeasureSpec.AT_MOST);
        int any = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
        for (int i = 0; i < Tokens.VERSE_ARABIC_SIZES.length; i++) {
            quranSize(arabic, Tokens.VERSE_ARABIC_SIZES[i]);
            quranSize(basmala, Tokens.VERSE_ARABIC_SIZES[i] * 0.55f);
            translation.setTextSize(TypedValue.COMPLEX_UNIT_PX, Ui.px(Tokens.VERSE_ENGLISH_SIZES[i]));
            group.measure(w, any);
            if (group.getMeasuredHeight() <= Ui.ipx(daily ? VERSE_H - DAILY_ROOM : VERSE_H)) break;
        }
        // Anywhere inside the safe area (96 inline, 56 block), as far as the verse's size leaves room.
        float vw = group.getMeasuredWidth() / Ui.scale, vh = group.getMeasuredHeight() / Ui.scale;
        place(96 + random.nextFloat() * Math.max(0, 1920 - 2 * 96 - vw), 56 + random.nextFloat() * Math.max(0, 1080 - 2 * 56 - vh));

        // A verse stays for a reading time: this long to begin with, and this much for each word, within these ends
        // (tokens.json, verse).
        long read = Tokens.VERSE_READ_START_MS + Tokens.VERSE_READ_ARABIC_WORD_MS * words(v.arabic)
            + Tokens.VERSE_READ_ENGLISH_WORD_MS * words(v.translation);
        // The verse of the day comes up again at another spot, as often as the prayer's arch moves.
        verseFor = daily ? DRIFT_MS : Math.max(Tokens.VERSE_READ_MIN_MS, Math.min(Tokens.VERSE_READ_MAX_MS, read));
        verseAt = SystemClock.elapsedRealtime();
    }

    /**
     * Quranic text as it is set in v, never changed: Tanzil writes each pause mark after a space, where Amiri hangs
     * it far above the line, into the words over it. Lowered to the letters' height, a little smaller, and never at
     * the start of a line (nor the sajdah sign), with every line as tall as Amiri's own.
     */
    private static CharSequence quran(String s, TextView v) {
        if (s == null) return null;
        SpannableString out = new SpannableString(s.replaceAll(" (?=[\\u06D6-\\u06DC\\u06E9])", "\u00A0"));
        for (int i = 1; i < out.length(); i++) {
            char c = out.charAt(i);
            if (c >= '\u06D6' && c <= '\u06DC') out.setSpan(new PauseMark(), i - 1, i + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        LineHeightSpan even = (text, start, end, top, height, fm) -> {
            Paint.FontMetricsInt own = v.getPaint().getFontMetricsInt();
            fm.top = fm.ascent = own.ascent;
            fm.bottom = fm.descent = own.descent;
        };
        out.setSpan(even, 0, out.length(), Spanned.SPAN_INCLUSIVE_INCLUSIVE);
        return out;
    }

    /** The size, and room over the first line for stacked marks, which reach past Amiri's ascent and would be cut. */
    private static void quranSize(TextView v, float px) {
        v.setTextSize(TypedValue.COMPLEX_UNIT_PX, Ui.px(px));
        v.setPadding(0, Ui.ipx(px * 0.25f), 0, Ui.ipx(px * 0.1f));
    }

    private static final class PauseMark extends MetricAffectingSpan {
        @Override
        public void updateDrawState(TextPaint p) { set(p); }

        @Override
        public void updateMeasureState(TextPaint p) { set(p); }

        private static void set(TextPaint p) {
            p.setTextSize(p.getTextSize() * 0.85f);
            p.baselineShift += Math.round(p.getTextSize() * 0.62f);
        }
    }

    private static int words(String s) {
        return s == null ? 0 : s.trim().split("\\s+").length;
    }

    /** Fades the verse out, and the next one in at another spot (the verse of the day: the same one, until tomorrow). */
    private void nextVerse() {
        verseAt = 0;
        int mine = session;
        group.animate().alpha(0f).setDuration(FADE_MS).withEndAction(() -> {
            if (mine != session) return;
            if (saver == Prefs.SAVER_DAY) {
                verseOfTheDay();
            } else {
                int[] next = mushaf.next(surah, ayah, saver == Prefs.SAVER_REVELATION);
                surah = next[0];
                ayah = next[1];
            }
            showVerse();
            group.animate().alpha(1f).setDuration(FADE_MS).start();
        }).start();
    }

    /** The clock's digits: Marcellus also in Arabic with Western digits, its ص/م then in Amiri (Screen.marcellusDigits). */
    private Typeface numbers() {
        Typeface display = getResources().getFont(t.ar ? R.font.amiri_regular : R.font.marcellus_regular);
        Typeface numbers = Screen.marcellusDigits(t) ? getResources().getFont(R.font.marcellus_regular) : display;
        marker = numbers != display ? display : null;
        return numbers;
    }

    @Override
    public void onDreamingStarted() {
        super.onDreamingStarted();
        running = true;
        day = null;
        dreamStart = System.currentTimeMillis();
        tick.removeCallbacks(everySecond);
        everySecond.run();
    }

    @Override
    public void onDreamingStopped() {
        running = false;
        setDark(false);
        tick.removeCallbacks(everySecond);
        super.onDreamingStopped();
    }

    @Override
    public void onDetachedFromWindow() {
        running = false;
        session++;
        mushaf = null;
        verseAt = 0;
        setDark(false);
        tick.removeCallbacks(everySecond);
        super.onDetachedFromWindow();
    }

    private void render() {
        Date now = new Date();
        // The call to prayer: wake the TV out of the screensaver so the call screen can open over what was on.
        long sinceTest = now.getTime() - testCallAt;
        boolean test = sinceTest >= 0 && sinceTest < Reminders.CALL_WINDOW_MS;
        if (test) {
            testCallAt = 0;
            if (RemoteKeys.watch != null) RemoteKeys.watch.test("call", 8000);
        }
        if (test || day != null && Reminders.dueCall(this, day, now) >= 0) {
            running = false;
            // A screensaver that ends by itself doesn't count as use: past the TV's idle time, Android would go straight
            // to sleep (and turn the TV off over HDMI-CEC) instead of back to what was on.
            PrayerWatch.wakeScreen(this);
            wakeUp();
            return;
        }
        long minute = now.getTime() / 60000;
        if (day == null || Screen.secondsUntil(day.nextTime, now) == 0 || minute != lastMinute) {
            lastMinute = minute;
            boolean arrived = day != null && Screen.secondsUntil(day.nextTime, now) == 0;
            day = new PrayerDay(this, arrived ? new Date(now.getTime() + 1000) : now);
            boolean h24 = Prefs.clock24(this);
            String[] names = t.prayerNames();
            if (day.friday) names[PrayerDay.DHUHR] = t.jumuah();
            CharSequence prayer = TextUtils.concat(names[day.nextIndex], " ", Screen.clock(t, day.nextTime, h24, 1f));
            if (verses) {
                long mins = (Screen.secondsUntil(day.nextTime, now) + 59) / 60;
                footer.setText(TextUtils.concat(Screen.clock(t, now, h24, 1f), t.sep(), prayer, t.ar ? " " : ", ",
                    t.inMinutes(mins, Screen.duration(mins * 60, false))));
            } else {
                clock.setText(Screen.clock(t, now, h24, 0.35f, marker));
                // The widest times (10:00 م, 10:00 PM) are wider than the arch at full size: on two lines, they pushed the
                // last line out of it.
                Screen.fit(clock, 128, 96, Ui.px(W - 2 * 20));
                Screen.lineHeight(clock, 1f);
                date.setText(t.d(Screen.weekday(t, day) + t.sep() + day.hijriDay + " " + t.hijriMonths()[day.hijriMonth]));
                next.setText(prayer.toString());
            }
        }
        if (!verses) {
            long secs = Screen.secondsUntil(day.nextTime, now);
            left.setText(t.inMinutes((secs + 59) / 60, Screen.duration(secs, false)));
        }
        renderRadio(now.getTime());
    }

    /** On air: a quiet line with the bars; after the chosen minutes the screen goes dark and the radio plays on. */
    private void renderRadio(long now) {
        boolean on = Radio.on();
        radioRow.setVisibility(on ? View.VISIBLE : View.GONE);
        if (on) {
            radioText.setText(t.station(Radio.station(this)) + t.sep() + t.radioStatus(Radio.state()));
            radioBars.setLive(Radio.state() == Radio.PLAYING);
        }
        int minutes = Prefs.radioScreenOff(this);
        boolean due = on && minutes >= 0 && now - dreamStart >= minutes * 60_000L;
        if (due != dark) setDark(due);
    }

    /**
     * Dark: TCL's Audio Only (its countdown, then the panel off and the TV asleep with the radio playing). Where
     * there is none, the screensaver blanks itself at its lowest brightness instead.
     */
    private void setDark(boolean on) {
        if (dark == on) return;
        dark = on;
        // The verse keeps the reading time it had left: the dark doesn't count.
        long now = SystemClock.elapsedRealtime();
        if (on) darkAt = now;
        else if (verseAt > 0) verseAt += now - Math.max(darkAt, verseAt);
        if (on && ScreenOffActivity.audioOnly(this)) return;
        if (group != null) group.setVisibility(on ? View.INVISIBLE : View.VISIBLE);
        if (getWindow() != null) {
            android.view.WindowManager.LayoutParams lp = getWindow().getAttributes();
            lp.screenBrightness = on ? android.view.WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_OFF
                                     : android.view.WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_NONE;
            getWindow().setAttributes(lp);
        }
    }

    /** Fades the group out, moves it to a random spot inside the safe area (96 inline, 56 block), fades it in. */
    private void drift(boolean animate) {
        lastDrift = System.currentTimeMillis();
        float x = 96 + random.nextFloat() * (1920 - 2 * 96 - W);
        float y = 56 + random.nextFloat() * (1080 - 2 * 56 - H);
        if (!animate) {
            place(x, y);
            return;
        }
        group.animate().alpha(0f).setDuration(FADE_MS).withEndAction(() -> {
            place(x, y);
            group.animate().alpha(1f).setDuration(FADE_MS).start();
        }).start();
    }

    private void place(float x, float y) {
        group.setTranslationX(Ui.px(x));
        group.setTranslationY(Ui.px(y));
    }

    private TextView text(Typeface tf, float size, int color) {
        TextView v = new TextView(this);
        v.setTypeface(tf);
        v.setTextSize(TypedValue.COMPLEX_UNIT_PX, Ui.px(size));
        v.setTextColor(color);
        v.setGravity(Gravity.CENTER_HORIZONTAL);
        return v;
    }

    private LinearLayout.LayoutParams wrap(float top) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
        lp.topMargin = Ui.ipx(top);
        return lp;
    }

    /** The arch's open outline: M2 580 L2 230 C2 120 100 52 220 2 C340 52 438 120 438 230 L438 580. */
    private static final class Outline extends View {
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path path = new Path();

        Outline(Context c) {
            super(c);
            p.setStyle(Paint.Style.STROKE);
            p.setColor(Tokens.SCREENSAVER_ARCH_LINE);
        }

        @Override
        protected void onDraw(Canvas c) {
            float k = getWidth() / W;
            p.setStrokeWidth(2 * k);
            path.reset();
            path.moveTo(2 * k, 580 * k);
            path.lineTo(2 * k, 230 * k);
            path.cubicTo(2 * k, 120 * k, 100 * k, 52 * k, 220 * k, 2 * k);
            path.cubicTo(340 * k, 52 * k, 438 * k, 120 * k, 438 * k, 230 * k);
            path.lineTo(438 * k, 580 * k);
            c.drawPath(path, p);
        }
    }
}
