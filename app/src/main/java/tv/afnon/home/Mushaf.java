package tv.afnon.home;

import android.content.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * The Quran for the screensaver's verses: the whole Arabic text exactly as Tanzil publishes it (assets/quran/
 * quran-simple.txt, the "simple" edition, CC BY 3.0: never edited, its notice kept) and, in English, Saheeh
 * International's translation, which tools/fetch-translation.sh downloads at build time (Tanzil allows it for
 * non-commercial use only, so it isn't in the repo; without it the verses show in Arabic only).
 */
final class Mushaf {

    /** One ayah: basmala is the line Tanzil puts before a surah's first ayah, shown above it, or null. */
    static final class Verse {
        final int surah, ayah;
        final String basmala, arabic, translation;

        Verse(int surah, int ayah, String basmala, String arabic, String translation) {
            this.surah = surah;
            this.ayah = ayah;
            this.basmala = basmala;
            this.arabic = arabic;
            this.translation = translation;
        }
    }

    // Surah names and the order of revelation: Tanzil's metadata (quran-data.js, CC BY 3.0). The order is the
    // traditional one, by each surah's first verses; the Arabic names are in their standard spelling.
    static final String[] SURAH_AR = {
        "الفاتحة", "البقرة", "آل عمران", "النساء", "المائدة", "الأنعام", "الأعراف", "الأنفال", "التوبة", "يونس",
        "هود", "يوسف", "الرعد", "إبراهيم", "الحجر", "النحل", "الإسراء", "الكهف", "مريم", "طه", "الأنبياء",
        "الحج", "المؤمنون", "النور", "الفرقان", "الشعراء", "النمل", "القصص", "العنكبوت", "الروم", "لقمان",
        "السجدة", "الأحزاب", "سبأ", "فاطر", "يس", "الصافات", "ص", "الزمر", "غافر", "فصلت", "الشورى", "الزخرف",
        "الدخان", "الجاثية", "الأحقاف", "محمد", "الفتح", "الحجرات", "ق", "الذاريات", "الطور", "النجم", "القمر",
        "الرحمن", "الواقعة", "الحديد", "المجادلة", "الحشر", "الممتحنة", "الصف", "الجمعة", "المنافقون",
        "التغابن", "الطلاق", "التحريم", "الملك", "القلم", "الحاقة", "المعارج", "نوح", "الجن", "المزمل",
        "المدثر", "القيامة", "الإنسان", "المرسلات", "النبأ", "النازعات", "عبس", "التكوير", "الانفطار",
        "المطففين", "الانشقاق", "البروج", "الطارق", "الأعلى", "الغاشية", "الفجر", "البلد", "الشمس", "الليل",
        "الضحى", "الشرح", "التين", "العلق", "القدر", "البينة", "الزلزلة", "العاديات", "القارعة", "التكاثر",
        "العصر", "الهمزة", "الفيل", "قريش", "الماعون", "الكوثر", "الكافرون", "النصر", "المسد", "الإخلاص",
        "الفلق", "الناس"};
    static final String[] SURAH_EN = {
        "Al-Fatihah", "Al-Baqarah", "Ali 'Imran", "An-Nisa", "Al-Ma'idah", "Al-An'am", "Al-A'raf", "Al-Anfal",
        "At-Tawbah", "Yunus", "Hud", "Yusuf", "Ar-Ra'd", "Ibrahim", "Al-Hijr", "An-Nahl", "Al-Isra", "Al-Kahf",
        "Maryam", "Ta-Ha", "Al-Anbiya", "Al-Hajj", "Al-Mu'minun", "An-Nur", "Al-Furqan", "Ash-Shu'ara",
        "An-Naml", "Al-Qasas", "Al-'Ankabut", "Ar-Rum", "Luqman", "As-Sajdah", "Al-Ahzab", "Saba", "Fatir",
        "Ya-Sin", "As-Saffat", "Sad", "Az-Zumar", "Ghafir", "Fussilat", "Ash-Shura", "Az-Zukhruf", "Ad-Dukhan",
        "Al-Jathiyah", "Al-Ahqaf", "Muhammad", "Al-Fath", "Al-Hujurat", "Qaf", "Adh-Dhariyat", "At-Tur",
        "An-Najm", "Al-Qamar", "Ar-Rahman", "Al-Waqi'ah", "Al-Hadid", "Al-Mujadilah", "Al-Hashr",
        "Al-Mumtahanah", "As-Saff", "Al-Jumu'ah", "Al-Munafiqun", "At-Taghabun", "At-Talaq", "At-Tahrim",
        "Al-Mulk", "Al-Qalam", "Al-Haqqah", "Al-Ma'arij", "Nuh", "Al-Jinn", "Al-Muzzammil", "Al-Muddaththir",
        "Al-Qiyamah", "Al-Insan", "Al-Mursalat", "An-Naba", "An-Nazi'at", "'Abasa", "At-Takwir", "Al-Infitar",
        "Al-Mutaffifin", "Al-Inshiqaq", "Al-Buruj", "At-Tariq", "Al-A'la", "Al-Ghashiyah", "Al-Fajr",
        "Al-Balad", "Ash-Shams", "Al-Layl", "Ad-Duha", "Ash-Sharh", "At-Tin", "Al-'Alaq", "Al-Qadr",
        "Al-Bayyinah", "Az-Zalzalah", "Al-'Adiyat", "Al-Qari'ah", "At-Takathur", "Al-'Asr", "Al-Humazah",
        "Al-Fil", "Quraysh", "Al-Ma'un", "Al-Kawthar", "Al-Kafirun", "An-Nasr", "Al-Masad", "Al-Ikhlas",
        "Al-Falaq", "An-Nas"};
    /** Surah numbers in the order they were revealed. */
    static final int[] REVELATION = {
        96, 68, 73, 74, 1, 111, 81, 87, 92, 89, 93, 94, 103, 100, 108, 102, 107, 109, 105, 113, 114, 112, 53,
        80, 97, 91, 85, 95, 106, 101, 75, 104, 77, 50, 90, 86, 54, 38, 7, 72, 36, 25, 35, 19, 20, 56, 26, 27,
        28, 17, 10, 11, 12, 15, 6, 37, 31, 34, 39, 40, 41, 42, 43, 44, 45, 46, 51, 88, 18, 16, 71, 14, 21, 23,
        32, 52, 67, 69, 70, 78, 79, 82, 84, 30, 29, 83, 2, 8, 3, 33, 60, 4, 99, 57, 47, 13, 55, 76, 65, 98, 59,
        24, 22, 63, 58, 49, 66, 64, 61, 62, 48, 5, 9, 110};

    /** The ayahs in the whole Quran, as Tanzil counts them. */
    static final int AYAHS = 6236;

    /** Each surah's ayahs, and their translation or null. */
    private final String[][] arabic = new String[SURAH_AR.length][];
    private final String[][] translation;

    private Mushaf(boolean translated) {
        translation = translated ? new String[SURAH_AR.length][] : null;
    }

    /** Reads the text off the main thread (about 1.3 MB); null if it can't be read or isn't all there. */
    static Mushaf load(Context c, boolean english) {
        try {
            String[][] en = english ? read(c, "quran/en.sahih.txt", true) : null;
            Mushaf m = new Mushaf(en != null);
            String[][] ar = read(c, "quran/quran-simple.txt", false);
            int ayahs = 0;
            for (int s = 0; s < ar.length; s++) {
                if (ar[s].length == 0) return null;
                // get() cuts the basmala's four words off a surah's first ayah.
                if (basmalaBefore(s + 1) && ar[s][0].split(" ").length < 5) return null;
                ayahs += ar[s].length;
                m.arabic[s] = ar[s];
                // The translation has every ayah in the same place; a surah that doesn't isn't shown beside the wrong verse.
                if (en != null && en[s] != null && en[s].length == ar[s].length) m.translation[s] = en[s];
            }
            return ayahs == AYAHS ? m : null;
        } catch (IOException | RuntimeException e) {
            // Missing or malformed (a number that isn't one, a surah past the last): the next prayer shows instead.
            return null;
        }
    }

    /** "surah|ayah|text" lines into each surah's ayahs; null if the file is missing or malformed and may be. */
    private static String[][] read(Context c, String path, boolean optional) throws IOException {
        List<List<String>> out = new ArrayList<>();
        for (int i = 0; i < SURAH_AR.length; i++) out.add(new ArrayList<>());
        try (BufferedReader in = new BufferedReader(new InputStreamReader(c.getAssets().open(path), StandardCharsets.UTF_8))) {
            for (String line; (line = in.readLine()) != null; ) {
                int a = line.indexOf('|'), b = a < 0 ? -1 : line.indexOf('|', a + 1);
                if (b < 0 || line.isEmpty() || line.charAt(0) == '#') continue;   // Tanzil's notice at the end
                int s = Integer.parseInt(line.substring(0, a)), n = Integer.parseInt(line.substring(a + 1, b));
                List<String> surah = out.get(s - 1);
                if (surah.size() != n - 1) throw new IOException(path + ": " + s + ":" + n + " out of order");
                surah.add(line.substring(b + 1));
            }
        } catch (IOException | RuntimeException e) {
            if (optional) return null;
            throw e;
        }
        String[][] result = new String[SURAH_AR.length][];
        for (int i = 0; i < result.length; i++) result[i] = out.get(i).toArray(new String[0]);
        return result;
    }

    int ayahs(int surah) {
        return arabic[surah - 1].length;
    }

    /** Tanzil writes the basmala before each surah's first ayah (it is ayah 1 of Al-Fatihah; At-Tawbah has none). */
    private static boolean basmalaBefore(int surah) {
        return surah != 1 && surah != 9;
    }

    Verse get(int surah, int ayah) {
        if (surah < 1 || surah > arabic.length || ayah < 1 || ayah > ayahs(surah)) { surah = 1; ayah = 1; }
        String text = arabic[surah - 1][ayah - 1], basmala = null;
        if (ayah == 1 && basmalaBefore(surah)) {
            int cut = 0;
            for (int word = 0; word < 4; word++) cut = text.indexOf(' ', cut) + 1;
            basmala = text.substring(0, cut - 1);
            text = text.substring(cut);
        }
        String en = translation == null || translation[surah - 1] == null ? null : translation[surah - 1][ayah - 1];
        return new Verse(surah, ayah, basmala, text, en);
    }

    /** The verse of a day (LocalDate.toEpochDay): one ayah on each day, first surah to last, round to the start. */
    int[] ofDay(long epochDay) {
        int n = (int) Math.floorMod(epochDay, (long) AYAHS), s = 1;
        while (n >= ayahs(s)) n -= ayahs(s++);
        return new int[] {s, n + 1};
    }

    /** The ayah after this one: the next in the surah, else the next surah's first, round to the start at the end. */
    int[] next(int surah, int ayah, boolean byRevelation) {
        if (ayah < ayahs(surah)) return new int[] {surah, ayah + 1};
        if (!byRevelation) return new int[] {surah % SURAH_AR.length + 1, 1};
        int at = 0;
        while (at < REVELATION.length && REVELATION[at] != surah) at++;
        return new int[] {REVELATION[(at + 1) % REVELATION.length], 1};
    }
}
