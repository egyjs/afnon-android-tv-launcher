package tv.afnon.home;

import com.batoulapps.adhan.CalculationParameters;
import com.batoulapps.adhan.Madhab;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Bahasa Indonesia. Every interface string of {@link Text}, overridden; layout, fonts and letter-spacing are
 * English's (left to right, Latin script). Prayer and Hijri month names follow Kemenag/KBBI spelling (Subuh, Zuhur,
 * Asar, Magrib, Isya; Muharam … Zulhijah). Settings → What's new stays in English ({@link Text#news()}), and so do
 * radio stations, reciters and adhan voices, which carry their own names, and the screensaver's verse translation.
 */
final class TextId extends Text {

    TextId(boolean eastern) {
        super(false, eastern, false, "id");
    }

    @Override
    Locale locale() {
        return new Locale("in", "ID");
    }

    /** Countries by their English name; the rest keep it. */
    private static final Map<String, String> COUNTRIES = new HashMap<>();
    /** Cities whose Indonesian name differs from the English one. */
    private static final Map<String, String> CITIES = new HashMap<>();

    /** Surah names as the Kemenag mushaf spells them, in {@link Mushaf#SURAH_EN} order. */
    private static final String[] SURAH = {
        "Al-Fatihah", "Al-Baqarah", "Ali 'Imran", "An-Nisa'", "Al-Ma'idah", "Al-An'am", "Al-A'raf",
        "Al-Anfal", "At-Taubah", "Yunus", "Hud", "Yusuf", "Ar-Ra'd", "Ibrahim", "Al-Hijr", "An-Nahl",
        "Al-Isra'", "Al-Kahf", "Maryam", "Taha", "Al-Anbiya'", "Al-Hajj", "Al-Mu'minun", "An-Nur",
        "Al-Furqan", "Asy-Syu'ara'", "An-Naml", "Al-Qasas", "Al-'Ankabut", "Ar-Rum", "Luqman",
        "As-Sajdah", "Al-Ahzab", "Saba'", "Fatir", "Yasin", "As-Saffat", "Sad", "Az-Zumar", "Gafir",
        "Fussilat", "Asy-Syura", "Az-Zukhruf", "Ad-Dukhan", "Al-Jasiyah", "Al-Ahqaf", "Muhammad",
        "Al-Fath", "Al-Hujurat", "Qaf", "Az-Zariyat", "At-Tur", "An-Najm", "Al-Qamar", "Ar-Rahman",
        "Al-Waqi'ah", "Al-Hadid", "Al-Mujadalah", "Al-Hasyr", "Al-Mumtahanah", "As-Saff", "Al-Jumu'ah",
        "Al-Munafiqun", "At-Tagabun", "At-Talaq", "At-Tahrim", "Al-Mulk", "Al-Qalam", "Al-Haqqah",
        "Al-Ma'arij", "Nuh", "Al-Jinn", "Al-Muzzammil", "Al-Muddassir", "Al-Qiyamah", "Al-Insan",
        "Al-Mursalat", "An-Naba'", "An-Nazi'at", "'Abasa", "At-Takwir", "Al-Infitar", "Al-Mutaffifin",
        "Al-Insyiqaq", "Al-Buruj", "At-Tariq", "Al-A'la", "Al-Gasyiyah", "Al-Fajr", "Al-Balad",
        "Asy-Syams", "Al-Lail", "Ad-Duha", "Asy-Syarh", "At-Tin", "Al-'Alaq", "Al-Qadr", "Al-Bayyinah",
        "Az-Zalzalah", "Al-'Adiyat", "Al-Qari'ah", "At-Takasur", "Al-'Asr", "Al-Humazah", "Al-Fil",
        "Quraisy", "Al-Ma'un", "Al-Kausar", "Al-Kafirun", "An-Nasr", "Al-Lahab", "Al-Ikhlas",
        "Al-Falaq", "An-Nas"};

    static {
        String[][] countries = {
            {"Egypt", "Mesir"}, {"Saudi Arabia", "Arab Saudi"}, {"UAE", "Uni Emirat Arab"}, {"Jordan", "Yordania"},
            {"Palestine", "Palestina"}, {"Syria", "Suriah"}, {"Iraq", "Irak"}, {"Yemen", "Yaman"},
            {"Morocco", "Maroko"}, {"Canada", "Kanada"}, {"United States", "Amerika Serikat"},
            {"United Kingdom", "Inggris"}, {"Turkey", "Turki"}, {"Germany", "Jerman"}, {"Switzerland", "Swiss"},
            {"Spain", "Spanyol"}, {"South Korea", "Korea Selatan"}, {"South Africa", "Afrika Selatan"},
            {"Singapore", "Singapura"}, {"New Zealand", "Selandia Baru"}, {"Netherlands", "Belanda"},
            {"Maldives", "Maladewa"}, {"Japan", "Jepang"}, {"Italy", "Italia"}, {"France", "Prancis"},
            {"Bosnia and Herzegovina", "Bosnia dan Herzegovina"}, {"Belgium", "Belgia"},
        };
        for (String[] c : countries) COUNTRIES.put(c[0], c[1]);
        String[][] cities = {
            {"Cairo", "Kairo"}, {"Alexandria", "Iskandariah"}, {"Jerusalem", "Yerusalem"}, {"Damascus", "Damaskus"},
            {"Baghdad", "Bagdad"}, {"Kuwait City", "Kota Kuwait"}, {"Singapore", "Singapura"},
        };
        for (String[] c : cities) CITIES.put(c[0], c[1]);
    }

    @Override String cityOf(Prefs.City c) { String n = CITIES.get(c.en); return n != null ? n : c.en; }
    @Override String countryOf(Prefs.City c) { String n = COUNTRIES.get(c.countryEn); return n != null ? n : c.countryEn; }

    @Override String ref() { return d("QS An-Nisa 4:103"); }
    @Override String nextPrayer() { return "SALAT BERIKUTNYA"; }
    @Override String today() { return "Hari ini & Kiblat"; }
    @Override String settings() { return "Pengaturan"; }
    @Override String fav() { return "FAVORIT"; }
    @Override String more() { return "LAINNYA"; }
    /** Home's tile is narrow: "Semua aplikasi" took three lines with the count. */
    @Override String all(int n) { return d("Aplikasi\n" + n); }
    @Override String adhanAt() { return "Azan pukul"; }
    /** The prayer cells' tags fit about seven letter-spaced capitals ("SEKARANG" broke onto two lines). */
    @Override String nowTag() { return "KINI"; }
    @Override String nextTag() { return "BERIKUT"; }
    @Override String jumuahLabel() { return "SALAT JUMAT"; }
    @Override String jumuah() { return "Jumat"; }
    @Override String kahf() { return "Surah Al-Kahfi hari ini"; }
    @Override String kahfShort() { return "Al-Kahfi"; }
    @Override String ramadanIn(int days) { return days == 1 ? "Ramadan besok" : d("Ramadan " + days + " hari lagi"); }
    @Override String iftarIn() { return "BERBUKA DALAM"; }
    @Override String iftar() { return "Berbuka"; }
    @Override String iftarTag() { return "BERBUKA"; }
    @Override String suhoorTag() { return "IMSAK"; }
    @Override String suhoorTomorrow(String time) { return d("Sahur besok hingga " + time); }
    @Override String suhoorEnds(String time) { return d("Sahur hingga " + time); }
    @Override String comingSoon() { return "Layar ini hadir di pembaruan berikutnya"; }

    @Override String hintApps() { return "▶  Aplikasi"; }
    @Override String hintMore() { return "▼  Lainnya"; }
    @Override String hintFavs() { return "▲  Favorit"; }
    @Override String open(String app) { return "Buka " + app; }
    @Override String network() { return "Pengaturan jaringan"; }

    // Inputs panel
    @Override String inputs() { return "Sumber input"; }
    @Override String inputSwitch() { return "Ganti"; }
    @Override String inputChannels() { return "Saluran TV"; }
    @Override String inputOn() { return "Tersambung"; }
    @Override String inputOff() { return "Tidak tersambung"; }

    // Screensaver
    @Override String inMinutes(long minutes, String hoursAndMinutes) {
        if (minutes >= 60) return in(hoursAndMinutes);
        return d("dalam " + minutes + " mnt");
    }

    // Reminder and call to prayer
    @Override String apLabel() { return "SALAT SEGERA TIBA"; }
    @Override String apTitle(String prayer, long minutes, String hoursAndMinutes) {
        if (minutes < 60) return d(prayer + " dalam " + minutes + " menit");
        return prayer + " " + inMinutes(minutes, hoursAndMinutes);
    }
    @Override String apSub(CharSequence time) { return d("Azan " + time + " · Kembali untuk menutup"); }
    @Override String apOk() { return "Oke"; }
    @Override String bannerSub(CharSequence time, int seconds) { return d("Azan " + time + " · hilang dalam " + seconds + " dtk"); }
    @Override String nowLabel() { return "TELAH MASUK WAKTU"; }
    @Override String play() { return "Putar azan"; }
    @Override String stop() { return "Hentikan azan"; }
    @Override String dismiss() { return "Tutup"; }

    // Radio
    @Override String radio() { return "Radio"; }
    @Override String stationWhere(Radio.Station s) {
        if (s.reciter) return d("Tilawah 24 jam");
        switch (s.id) {
            case "cairo": return d("Kairo · 98.2 FM");
            case "jordan": return "Yordania";
            case "ksa_quran":
            case "ksa_nida": return "Arab Saudi";
            default: return super.stationWhere(s);
        }
    }
    @Override String stationRow() { return "Stasiun"; }
    @Override String[] stationGroups() { return new String[] {"Radio Al-Qur'an", "Qari"}; }
    @Override String radioStatus(int s) {
        switch (s) {
            case Radio.PLAYING: return "Mengudara";
            case Radio.CONNECTING: return "Menghubungkan…";
            case Radio.RETRYING: return "Siaran terputus · mencoba lagi";
            case Radio.PAUSED: return "Dijeda untuk azan";
            default: return "Mati";
        }
    }
    @Override String radioPlay() { return "Putar"; }
    @Override String radioStop() { return "Hentikan"; }
    @Override String screenOff() { return "Matikan layar"; }
    @Override String radioNote() { return d("Tetap diputar di Beranda dan screensaver · berhenti saat aplikasi lain memutar suara"); }
    @Override String screenOffNote() { return d("Layar mati, radio tetap diputar · tekan tombol apa saja untuk kembali"); }
    @Override String hintClose() { return "Kembali  Tutup"; }
    @Override String sectionRadio() { return "Radio"; }
    @Override String radioRowHelp(Radio.Station s) { return stationWhere(s) + " · perlu internet"; }
    @Override String afterAdhanRow() { return "Setelah azan"; }
    @Override String afterAdhanHelp() { return "Radio dijeda selama azan, lalu…"; }
    @Override String[] afterAdhanChoices() { return new String[] {"Lanjut", "Tetap mati"}; }
    @Override String radioDarkRow() { return "Matikan layar saat mendengarkan"; }
    @Override String radioDarkHelp() {
        return d("Hemat listrik: layar gelap, radio tetap diputar · tombol apa saja menyalakannya lagi");
    }
    @Override String[] radioDarkChoices() { return new String[] {"Bersama screensaver", "15 mnt kemudian", "Tidak pernah"}; }

    @Override String nowHint(int minutes) {
        if (minutes == 0) return d("Kembali untuk menutup · tertutup sendiri setelah azan");
        return d("Kembali untuk menutup · tertutup sendiri setelah " + minutes + " mnt");
    }
    @Override String callCloseRow() { return "Tutup layar azan"; }
    @Override String callCloseHelp() { return "Lalu kembali ke tontonan Anda"; }
    @Override String[] callCloseChoices() { return new String[] {"Setelah azan", "1 mnt", "5 mnt", "10 mnt"}; }
    @Override String voiceRow() { return "Suara azan"; }
    @Override String voiceHelp() { return "Semua salat kecuali Subuh · diputar saat Anda bergerak di daftar"; }
    @Override String fajrVoiceRow() { return "Azan Subuh"; }
    @Override String fajrVoiceHelp() { return "Sebaiknya yang memuat “salat lebih baik daripada tidur”"; }

    // All apps
    @Override String allTitle() { return "Semua aplikasi"; }
    @Override String back() { return "Kembali"; }
    @Override String chip(String prayer) { return prayer + " dalam"; }
    @Override String favNote(int position) { return d("Di favorit · posisi " + position); }
    @Override String notFav() { return "Tahan OK untuk menjadikannya favorit"; }
    @Override String hintOpen() { return "OK  Buka"; }
    @Override String hintHold() { return "Tahan OK  Atur atau copot"; }
    @Override String moveEarlier() { return "Majukan di favorit"; }
    @Override String moveLater() { return "Mundurkan di favorit"; }
    @Override String putInPlaceOf(String app) { return "Jadikan favorit menggantikan " + app; }
    @Override String addFav() { return "Tambahkan ke favorit"; }
    @Override String removeFav() { return "Hapus dari favorit"; }
    @Override String uninstall() { return "Copot pemasangan"; }
    @Override String cancel() { return "Batal"; }
    @Override String favourite() { return "Favorit"; }

    // Prayer day
    @Override String dayTitle() { return "Jadwal salat hari ini"; }
    @Override String home() { return "Beranda"; }
    @Override String school(Madhab m) { return m == Madhab.HANAFI ? "Asar: Hanafi" : "Asar: jumhur (Syafi'i)"; }

    @Override String methodName(Method m) {
        switch (m.id) {
            case "UMM_AL_QURA": return "Umm al-Qura, Makkah";
            case "MUSLIM_WORLD_LEAGUE": return "Liga Muslim Dunia";
            case "KARACHI": return "Universitas Ilmu-Ilmu Islam, Karachi";
            case "DUBAI": return "Dubai";
            case "KUWAIT": return "Kuwait";
            case "QATAR": return "Qatar";
            case "NORTH_AMERICA": return "ISNA, Amerika Utara";
            case "MOON_SIGHTING_COMMITTEE": return "Moonsighting Committee";
            case "SINGAPORE": return "Singapura (MUIS)";
            case "OMAN_AWQAF": return "Kementerian Wakaf dan Urusan Agama, Oman";
            case "MOROCCO_HABOUS": return "Kementerian Habous dan Urusan Islam, Maroko";
            default: return "Otoritas Survei Umum Mesir";
        }
    }

    @Override String methodAngles(Method m) {
        CalculationParameters p = m.parameters();
        String fajr = "Sudut Subuh " + trim(p.fajrAngle) + "°";
        String isha = p.ishaInterval > 0
            ? "Isya " + p.ishaInterval + " mnt setelah Magrib" + (m == Method.UMM_AL_QURA ? " (120 saat Ramadan)" : "")
            : "Isya " + trim(p.ishaAngle) + "°";
        int[] add = m.dayAdjustments();
        int plus = add[0];
        String some = "";
        for (int i = 0; i < 3; i++) if (add[i] != 0) some += " · " + prayerNames()[PrayerDay.DHUHR + i] + " +" + add[i] + " mnt";
        String extra = m == Method.MOROCCO_HABOUS
            ? " · Zuhur +5 mnt · ufuk tiap kota"
            : plus != add[1] || plus != add[2] || plus == 0 ? some : " · Zuhur, Asar dan Magrib +" + plus + " mnt";
        return d(fajr + " · " + isha + extra);
    }

    private static String trim(double v) {
        return v == Math.rint(v) ? String.valueOf((int) v) : String.valueOf(v);
    }

    // Settings
    @Override String sectionPrayer() { return "Jadwal salat"; }
    @Override String sectionAdjust() { return "Sesuaikan waktu"; }
    @Override String adjustTimeHelp(String time, boolean tomorrow) {
        return d((tomorrow ? "Besok " : "Hari ini ") + time + " · dalam menit, hingga 30 lebih awal atau lebih lambat");
    }
    @Override String sectionReminders() { return "Pengingat & azan"; }
    @Override String sectionDisplay() { return "Tampilan & bahasa"; }
    @Override String sectionNetwork(String ssid) { return ssid == null ? "Jaringan" : "Jaringan · " + ssid; }
    @Override String sectionDevice() { return "Pengaturan perangkat"; }
    @Override String sectionNews() { return "Yang baru"; }
    @Override String newsVersion(String version) { return "Afnon " + version(version); }
    @Override String preview() { return "Asar hari ini dengan pengaturan ini"; }
    @Override String location() { return "Lokasi"; }
    @Override String country() { return "Negara"; }
    @Override String region() { return "Wilayah"; }
    @Override String[] regions() { return new String[] {"Dunia Arab", "Asia", "Eropa", "Amerika", "Afrika", "Oseania"}; }
    @Override String locationHelp(double lat, double lng) {
        String ns = lat >= 0 ? "LU" : "LS";
        String ew = lng >= 0 ? "BT" : "BB";
        return d(String.format(Locale.US, "%.2f° %s · %.2f° %s", Math.abs(lat), ns, Math.abs(lng), ew)
            + " · dipilih dari daftar");
    }
    @Override String place(String city, String country) { return city + ", " + country; }
    @Override String method() { return "Metode perhitungan"; }
    @Override String asrSchool() { return "Mazhab Asar"; }
    @Override String asrSchoolHelp() { return "Hanya mengubah waktu Asar"; }
    @Override String[] asrSchools() { return new String[] {"Jumhur", "Hanafi"}; }
    @Override String hijriAdjust() { return "Penyesuaian tanggal Hijriah"; }
    @Override String hijriToday(String date) { return "Hari ini: " + date; }
    @Override String days(int n) { return d((n > 0 ? "+" : "") + n + " hari"); }
    @Override String roomHelp() { return "Agar arah Kiblat dihitung dari tempat Anda duduk"; }
    @Override String notSet() { return "Belum diatur"; }
    @Override String remind() { return "Ingatkan sebelum salat"; }
    @Override String remindHelp() { return "Di Beranda dan di atas video"; }
    @Override String[] remindChoices() { return new String[] {"5 mnt", "10 mnt", "15 mnt", "20 mnt", "30 mnt", "Mati"}; }
    @Override String remindVoiceRow() { return "Pengingat suara"; }
    @Override String remindVoiceHelp() { return "Mengucapkan «اقترب موعد صلاة …» bersama pengingat"; }
    @Override String announceRow() { return "Umumkan masuk waktu"; }
    @Override String announceHelp() { return "Mengucapkan «حان الآن موعد صلاة …» saat azan salat itu dimatikan"; }
    @Override String adhanRow() { return "Azan"; }
    @Override String adhanHelp() { return "Diputar saat masuk waktu · bisa dimatikan per salat"; }
    @Override String language() { return "Bahasa"; }
    @Override String languageHelp() { return "“TV” mengikuti bahasa TV"; }
    @Override String[] languages() { return new String[] {"TV", "العربية", "English", "Indonesia"}; }
    @Override String digits() { return "Angka"; }
    @Override String clockRow() { return "Jam"; }
    @Override String clockHelp() { return "“TV” mengikuti pengaturan waktu TV"; }
    @Override String[] clocks() { return new String[] {"TV", "12 j", "24 j"}; }
    @Override String themeRow() { return "Warna"; }
    @Override String themeHelp() { return "Mode malam punya warnanya sendiri"; }
    @Override String[] themes() {
        return new String[] {"Lazuardi", "Zamrud", "Zamrud tua", "Pirus", "Merah anggur", "Ungu plum", "Hitam kiswah"};
    }
    @Override String nightRow() { return "Mode malam"; }
    @Override String nightHelp() { return "Warna lebih tenang dan redup untuk menonton di malam hari"; }
    @Override String nightOn() { return "Nyalakan mode malam"; }
    @Override String nightOff() { return "Matikan mode malam"; }
    @Override String saverRow() { return "Screensaver"; }
    @Override String[] savers() {
        return new String[] {"Salat berikutnya", "Al-Qur'an, urutan mushaf", "Al-Qur'an, urutan turunnya", "Ayat hari ini"};
    }
    @Override String saverPrayerHelp() { return "Waktu, tanggal, dan salat berikutnya"; }
    @Override String saverVerseHelp(int surah, int ayah) { return "Berlanjut dari " + verseRef(surah, ayah); }
    @Override String saverDayHelp() { return "Satu ayat sepanjang hari, ayat berikutnya besok"; }
    @Override String saverStart() { return "Mulai dari"; }
    @Override String saverResume(int surah, int ayah) { return "Lanjutkan dari " + verseRef(surah, ayah); }
    @Override String surahChoice(int surah) { return d(surah + ". " + SURAH[surah - 1]); }
    @Override String saverTimeRow() { return "Waktu dan salat berikutnya di bawah ayat"; }
    @Override String saverTimeHelp() { return "Jika mati, hanya ayat yang tampil"; }
    @Override String verseRef(int surah, int ayah) { return d(SURAH[surah - 1] + " " + surah + ":" + ayah); }
    @Override String favIconsRow() { return "Favorit hanya ikon"; }
    @Override String favIconsHelp() { return "Nama aplikasi tampil di petunjuk bawah layar"; }
    @Override String networkRow() { return "Pengaturan jaringan TV"; }
    @Override String networkHelp() { return "Wi-Fi dan Ethernet"; }
    @Override String deviceRow() { return "Pengaturan TV"; }
    @Override String deviceHelp() { return "Gambar, suara, aplikasi, dan sistem"; }
    @Override String updateRow() { return "Pembaruan Afnon"; }
    @Override String updateHelp(int state, int failure, String current, String latest) {
        String now = version(current);
        switch (state) {
            case Updates.LATEST: return "Versi " + now + " adalah yang terbaru";
            case Updates.AVAILABLE: return "Versi " + now + sep() + "versi " + version(latest) + " tersedia";
            case Updates.DOWNLOADING:
            case Updates.INSTALLING: return "Afnon kembali sendiri setelah terpasang";
            case Updates.NOT_ALLOWED: return "Jalankan penyiapan Afnon lagi untuk mengizinkan pembaruan";
            case Updates.FAILED:
                if (failure == Updates.OFFLINE) return "Tidak bisa menghubungi GitHub; periksa internet";
                if (failure == Updates.DOWNLOAD) return "Unduhan terhenti";
                return "TV menolak memasang pembaruan";
            default: return "Versi " + now + sep() + "menghubungi GitHub hanya saat Anda menekan OK";
        }
    }
    @Override String updateValue(int state, int percent, String latest) {
        switch (state) {
            case Updates.CHECKING: return "Memeriksa…";
            case Updates.LATEST: return "Terbaru";
            case Updates.AVAILABLE: return "Perbarui ke " + version(latest);
            case Updates.DOWNLOADING: return d("Mengunduh " + percent) + (eastern ? "٪" : "%");
            case Updates.INSTALLING: return "Memasang…";
            case Updates.FAILED:
            case Updates.NOT_ALLOWED: return "Coba lagi";
            default: return "Periksa";
        }
    }
    @Override String hintMove() { return "▲▼  Pindah"; }
    @Override String hintChange() { return "◀▶  Ubah nilai"; }
    @Override String hintChoose() { return "OK  Pilih"; }
    @Override String hintBackMenu() { return "Kembali  Menu"; }
    @Override String hintEdit() { return "OK  Ubah"; }
    @Override String hintSwitch() { return "OK  Nyala/Mati"; }
    @Override String hintSave() { return "OK  Simpan"; }
    @Override String hintBackCancel() { return "Kembali  Batal"; }
    @Override String saved() { return "✓  Tersimpan"; }
    @Override String qibla() { return "KIBLAT"; }
    @Override String north() { return "▲ Utara"; }
    @Override String qiblaHint() { return "Samakan utara pada kompas dengan utara sejati"; }
    @Override String bellToggle() { return "Azan nyala/mati untuk salat ini"; }
    @Override String hintBackHome() { return "Kembali  Beranda"; }
    @Override String bell(boolean on) { return on ? "Azan nyala" : "Azan mati"; }
    @Override String rowNow() { return "sekarang"; }
    @Override String passed(boolean sunrise) { return "lewat"; }
    @Override String in(String duration) { return d("dalam " + duration); }

    @Override String qiblaDirection(double bearing) { return octant(bearing) + " · dari " + city(); }

    @Override String octant(double bearing) {
        String[] names = {"Utara", "Timur laut", "Timur", "Tenggara", "Selatan", "Barat daya", "Barat", "Barat laut"};
        return names[sector(bearing)];
    }

    @Override String qiblaRelative(double clockwise) {
        String[] where = {"di depan Anda", "di depan, ke kanan", "di sebelah kanan Anda", "di belakang, ke kanan",
                          "di belakang Anda", "di belakang, ke kiri", "di sebelah kiri Anda", "di depan, ke kiri"};
        return "Kiblat " + where[sector(clockwise)];
    }

    @Override String facingLine(int facing) { return "Anda menghadap: " + bearingLabel(facing); }
    @Override String tvMarker() { return "▲ TV"; }
    @Override String roomButton(boolean set) { return set ? "Ubah arah ruangan" : "Atur arah ruangan"; }
    @Override String roomTitle() { return "Arah ruangan"; }
    @Override String roomTip() {
        return "Berdirilah menghadap TV, buka aplikasi kompas di ponsel dan pegang mendatar di depan Anda, lalu atur "
            + "angka di sini sesuai yang terbaca. Cukup sekali selama posisi TV tidak berubah.";
    }
    @Override String roomKeys() { return "◀ ▶  5°     ▲ ▼  45°     OK  Simpan     Kembali  Batal"; }
    @Override String hintQibla() { return "▶  Kiblat"; }
    @Override String hintTimes() { return "◀  Jadwal"; }

    private static int sector(double degrees) {
        return (int) Math.round(((degrees % 360) + 360) % 360 / 45) % 8;
    }

    @Override String[] prayerNames() { return new String[] {"Subuh", "Terbit", "Zuhur", "Asar", "Magrib", "Isya"}; }

    @Override String[] hijriMonths() {
        return new String[] {"Muharam", "Safar", "Rabiulawal", "Rabiulakhir", "Jumadilawal", "Jumadilakhir",
                             "Rajab", "Syakban", "Ramadan", "Syawal", "Zulkaidah", "Zulhijah"};
    }

    @Override String hijriSuffix() { return " H"; }
}
