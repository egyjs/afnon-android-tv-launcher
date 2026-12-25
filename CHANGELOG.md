# Changelog

All notable changes to Afnon. Versions match `versionName` in `app/build.gradle` and the `vX.Y` git tags.

## [Unreleased]

## [0.12] - 2026-12-25

### Fixed
- The adhan voices: the list opens in silence, and a voice plays when you move to it. It used to play the current adhan
  aloud as it opened, at any hour.
- Arabic: the titles of lists keep the marks above their letters (the hamza of «أذان الفجر», the shadda of «القرّاء»), and
  «الحقيقي» under the Qibla the dots of its ي. On a 720p TV three labels in Settings lost those dots too.
- Settings → Radio, in English and Indonesian: the help under Screen off while listening fits its line. It stopped in the
  middle of a word, before saying that any key brings the screen back. In Indonesian the row's long choices also wrapped
  its name and pushed the help out of the row; two of them are shorter.
- Screensaver: the widest times stay on one line, a little smaller. 10:00 م or 10:00 PM broke into two (13 minutes a day in
  Arabic with Western digits, 32 in English and Indonesian) and pushed the last line out of the arch.
- The adhan while Afnon's screensaver shows: closing it could put the TV to sleep instead of opening the call, on TVs
  that sleep once their idle time is over. Afnon now wakes the TV first.
- The call to prayer and Home's reminder: as either comes up, OK and Back do nothing for two and a half seconds and no
  button is lit. They were meant for what was on: an OK pressed just then stopped the adhan as it began, a Back closed
  its screen, and on Home the reminder closed unread.
- Today & Qibla: OK on a prayer opens its adhan's two choices, on the one it has now, so an extra OK changes nothing. One
  OK used to turn it off, and the screen opens on the next prayer: a double press on Home's button silenced that adhan
  until someone turned it on again. Sunrise, which has no adhan, no longer shows a bell.
- The Home key closes what is open over Home: the radio's card, its station list and the inputs. It did nothing while one
  of them was open.
- Settings: a list, or a choice being changed, closes when you leave with the Home key. It was still there when you came
  back, even hours later, and the next OK saved it: another calculation method, for one.
- TCL remote buttons: when a button was let go and taken again within a second, two delayed writes ran in turn: the
  first put the saved TCL entry back and deleted its copy, the second wrote Afnon's over it, and the saved entry was
  lost. A newer write now replaces the one still waiting. Found in the review of #41.

### Added
- Home: from 1 Rajab the second line of the arch counts the days to Ramadan («رمضان بعد 45 يومًا»), by the Hijri date above
  it with its adjustment. On a Friday it stands beside «سورة الكهف اليوم», and so does the suhoor on a Ramadan Friday, which
  Al-Kahf used to hide by day.
- Website pages for mosques, Ramadan 1448, and TCL / Xiaomi / Sony / Hisense TVs (Arabic and English).
- The phone installer now speaks Indonesian, like the launcher (it was Arabic and English only).

### Changed
- Favourites as icons only: larger icons with rounded corners. With six, an icon that fills its square needs no tile.
- Website and listings now lead with installing from your phone (the phone installer), with the APK as the
  developers' link, and say the current numbers: 245 cities in 45 countries, 16 adhan voices, 19 Quran radio
  stations and reciters, Arabic, English and Indonesian.

## [0.11.2] - 2026-12-24

### Fixed
- TCL remote buttons: Afnon emptied every entry in TCL's key remapping that it didn't map itself, including
  TCL's own and other apps', so those buttons stopped working. It now changes only its own entries, saves a TCL
  entry it takes over, and puts it back when it lets that button go. `tools/restore.sh` does the same instead of
  deleting the whole list. Reported by the Awan TV project (discussion #36).

## [0.11.1] - 2026-12-24

### Fixed
- Android 8: Home and Today & Qibla crashed as they opened. They called `TextView.setLineHeight`, which is Android 9's; now
  older versions get the same line spacing another way.
- Settings → Calculation method names only the prayers a method adds minutes to. Most add one to Dhuhr alone, but the
  line said Dhuhr, Asr and Maghrib. The times themselves were right.
- Inputs in night mode: the focused row's words and dot take the focus colour (`focus.text`), not lapis, which is nearly
  black on night mode's focus fill (1.5:1, now 6.5:1). By day nothing changes.
- Ramadan on Home: by day the arch says the suhoor it shows is tomorrow's, and shows none on the last day (it named a
  suhoor for Eid's morning). A Ramadan Friday keeps «سورة الكهف اليوم» until Maghrib. The Maghrib that begins the first
  night is no longer tagged «الإفطار», and the last day's keeps its tag in the evening.
- Arabic key hints put «OK» before what it does, as «رجوع» already was: a hint starting with Latin letters was laid out
  left to right. All apps' hold hint names OK, as in English. In Arabic lines the ° follows its number, and the room
  direction's keys use the chosen digits.
- Today & Qibla: with the room direction set, the big number is how far to turn from the TV, as the needle and the words
  under it already were. It stayed the bearing from north, so 157° could stand beside «القبلة أمامك».
- Arabic: the dots of a final «ي» and marks above a letter are no longer cut («الوضع الليلي» read «الليلى»). A single line's box
  stopped at the font's own height, and Arabic draws past it. Nothing moves.

## [0.11] - 2026-12-24

### Added
- Settings → Display → **Colours**: lapis (as before, the default), emerald, deep emerald, turquoise, burgundy,
  plum or kiswa black on every screen, each with a sample of its colours in the list. Only the ground, surfaces
  and grey-blue text change; gold, plaster text and the calligraphy stay. Each keeps the lightness of the lapis
  colour it replaces, so text keeps its contrast, and the star lattice is a little stronger where gold shows less
  on the ground, so it stands out as on lapis. Night mode keeps its own palette over any of them. The web preview
  has the same row.
- `afnon-mihrab/tokens.themes.json`: the schemes, as overrides of `tokens.json` like `tokens.night.json`.
  `npm run tokens` puts each into `Tokens.java` (`Tokens.use(theme, night)`, `Tokens.THEMES`) and the site's
  CSS (`.tv[data-theme]`).
- American English when the city in Location is in the United States: favorites and colors, and dates as
  "December 21, 2026". Elsewhere English stays British, as before. Settings switches as soon as the city changes.
- Settings → Display → **Screensaver**: the Quran's verses instead of the next prayer (which stays the default),
  one after another from the first surah to the last or in the order of revelation, round to the start at the end.
  Each order carries on from the last verse it showed, or starts from a surah picked from a list. Each verse is in
  Amiri as large as fits, with its reference and, in English, the Saheeh International translation, stays as long as
  it takes to read (20 s to 2 min) and has a spot of its own, so nothing burns in. **Time and next prayer under the
  verse** can be turned off.
- **Verse of the day** in the same list: one verse all day, the next one tomorrow, by the TV's date alone. It moves to
  a new spot every minute.
- The Quran text is Tanzil's (`assets/quran/quran-simple.txt`, CC BY 3.0, never edited), with its surah names and
  order of revelation in `Mushaf`. The translation isn't in the source (Tanzil: non-commercial use only):
  `tools/fetch-translation.sh` downloads it, from `install.sh` and the release steps in `gh.md`. Without it the
  verses show in Arabic only.
- Up to six favourites, all on Home at once. All apps' hold-OK menu has **Add to favourites** (while there are
  fewer than six) and, on a favourite when there are more than four, **Remove from favourites**. Home's row fits
  the number chosen: four look exactly as before, five or six share the same width with narrower tiles, and the
  header's buttons go down to (and come back up from) the row's second, next-to-last and last tile.
- Settings → Display: **Favourites as icons only**. Each favourite shows its icon alone, larger; the focused app's
  name is in the key hints, and every favourite tile has the app's name for TalkBack.
- Phone installer: **Your favourites** offers up to six on a TV with this release (four on older ones), and keeps
  the five or six already chosen on the TV.
- **Bahasa Indonesia.** Settings → Display & language → Language now offers Indonesia, and "TV" picks it when the
  TV's language is Indonesian. Every screen is translated (`TextId`), with Kemenag/KBBI spelling for the prayers
  (Subuh, Zuhur, Asar, Magrib, Isya) and the Hijri months, Indonesian dates and weekdays, and Indonesian country
  names in Location. Surah names follow Kemenag too. What's new, radio stations, adhan voices and the screensaver's
  verse translation stay in English. The phone installer's `SetupProvider` accepts `locale=id` (API 2).

### Fixed
- Today & Qibla: the next-prayer name and countdown in the arch, and the key hints, sit exactly where Home has
  them, so they no longer jump when you open the screen and go back.
- Home no longer crashes on D-pad Down when nothing has focus.
- Arranging favourites (All apps or the phone installer) keeps the saved apps that aren't installed just now, so a
  reinstall brings them back.
- Phone installer: Indonesian can be chosen, on a TV whose Afnon has it.
- The cleanup list no longer offers Android's VPN, certificate and hotel Wi-Fi sign-in packages.
- `tools/fetch-translation.sh` leaves no half download in assets; `tools/install.sh` is executable again.

### Changed
- `SetupProvider.API` 2: `apps` rows' `fav` is 0–5 and `favourites` takes up to six packages.

## [0.10] - 2026-12-11

### Added
- All apps: hold OK on an app you installed and choose **Uninstall**; Android asks to confirm. System apps
  are not offered (for an updated one it removes the updates), nor is Afnon itself.

## [0.9] - 2026-11-15

### Added
- Settings → Device → **Afnon updates**: OK checks GitHub for the latest release, and OK again downloads and
  installs it, with the progress on the row. Android 12+ installs it without a dialog; Android 10/11 show
  Android's confirm. Afnon contacts GitHub only when that row is pressed, never on its own (README, Privacy).
- Setup step "Afnon can install its updates" (`appops set tv.afnon.home REQUEST_INSTALL_PACKAGES allow`), in
  `tools/setup-steps.txt` and the phone installer's fallback. Until it has run, the row says to run setup again.
- `docs/tested-tvs.md`: the TVs Afnon has run on (TCL, Super General, Xiaomi, a Toptech/HiSilicon set from #35,
  and the ones a fork reported), and what works on each. README's Xiaomi note on the Input button is brought up to date.

### Changed
- Settings → Device: OK on the section now goes into its rows (TV settings, Afnon updates) instead of opening the
  TV's settings at once.

### Fixed
- No blue screen before Settings, Prayer day and All apps. Android showed a starting window in Theme.Afnon's ground
  (day lapis, also in night mode) while the screen drew: on the TCL 55P7K a `Splash Screen tv.afnon.home` layer
  appears each time Settings opens. Theme.Afnon sets `windowDisablePreview` and Afnon's own screens open and close
  with no transition, so the screen in front stays until the next one has drawn.

## [0.8.2] - 2026-11-03

### Fixed
- Inputs panel (Home's Inputs button, and the remote's Input button on the Xiaomi MiTV): it listed only HDMI and
  AV, so someone looking for the channels picked AV, and Live TV, which reopens on the last input, then showed
  "No signal" with no way back from the panel. It now starts with **TV channels**, the built-in receiver (opened
  on its channel list), and leaves AV out. HDMI ports with a device plugged in come first.

## [0.8.1] - 2026-11-03

### Changed
- Arabic with Western digits: the big numbers are in Marcellus, English's display font, instead of Amiri. That
  is Home's clock, the arch countdown (Home and Prayer day), the call screen's time, the screensaver clock,
  Prayer day's prayer times and the Qibla degrees. Their ص/م and every Arabic word stay in Amiri. With Eastern
  digits, which Marcellus doesn't have, they stay in Amiri, and so they do before Android 9 (the mixed fonts
  need its `TypefaceSpan`).
- The arch countdown holds still. Marcellus's digits differ in width (a 0 is nearly three 1s) and it has no
  tabular figures, so the centred countdown slid sideways every second, in English too. It now starts at a
  fixed point, centred for average seconds and set again only when the minutes change, so a digit that isn't
  changing never moves. The view also no longer asks for a new layout every second.

### Fixed
- The arch countdown stays on one line: a wide count (10:00:00 in Marcellus) was wider than the arch and wrapped.
  It gets a little smaller until it fits, measured as if every digit were a 0 (the widest), so its size changes
  only with the count's shape (h:mm:ss to hh:mm:ss), never from one second to the next.
- Xiaomi MiTV: the remote's Input button did nothing. It sends Source (178), and the firmware opens the stock
  launcher's inputs panel, which setup disables. Where the TV has no inputs screen of its own, Source and TV now
  open Afnon's Inputs panel (Home's), as the Inputs button on Home does. TCL and CVTE are unchanged.

## [0.8] - 2026-10-31

### Added
- Night mode: a dimmer, warmer palette for watching at night on every screen (Home, Prayer day, Settings, All
  apps, the call, the reminder banner, the screensaver and screen-off), from the LG version's night colours.
  Near-black and a little warm; text, gold and lines at about half brightness; the reminder card and the current
  prayer dark instead of plaster; focus a dim amber fill with light text and a clear ring. A round button beside
  Home's Settings gear switches it at once (a full moon with a star while off, a sun while on; focus stays on
  it), and so does Settings → Display → Night mode. Off by default.
  - The colours are tokens: `afnon-mihrab/tokens.night.json` overrides `tokens.json` by the same paths, and
    `npm run tokens` generates both palettes into `Tokens.java` (colour fields that `Tokens.use(night)` switches)
    and `colors.xml` (`night_*`). Nothing is overlaid, filtered or layered; screens are built in the palette.
  - New tokens `color.current.*` (the current prayer, a chosen segment) and `color.card.*` (the reminder card),
    and the focused-text colour is now `focus.text` everywhere. By day every colour is unchanged.
- Night mode dims other apps' icons too, on Home's favourites and in All apps: a little warm and about 60% as
  bright, so a red YouTube logo doesn't glare. Each icon takes one colour filter that multiplies it by the new
  token `color.app-icon-tint` (no extra view or layer); by day there is no filter.
- Home's radio card has a Station button («المحطة», with the radio-waves icon) between Play and Screen off, as in
  the LG version. It opens the same list as Settings → Radio → Station, over Home: the Quran radio stations or
  the reciters, then one of them. Playing radio moves to the pick at once and the card shows it; Back steps back
  through the list, and focus returns to Station. ◀▶ move along the three buttons (mirrored in Arabic).
- Two Quran radio stations from the Saudi Broadcasting Authority, its own audio streams as Saudi Radio+ plays
  them (`live.kwikmotion.com`, HLS, AAC): إذاعة القرآن الكريم · السعودية and إذاعة نداء الإسلام, with the
  Quran radios in both Station lists (Settings and the radio card).
- Settings → What's new («ما الجديد», the last section): the latest releases, newest first, each a few short
  lines in Arabic (or English) under its version, read-only and built only while it is open. OK or toward the
  end goes into it, ▲▼ scroll it, Back or toward the start returns to the sections. It goes back to 0.5; the
  lines are `Text.news()`, and each release adds its own on top.
- Settings → Adjust the times («تعديل المواقيت», its own section), as in meypod/al-azan and the LG launcher:
  Fajr, Sunrise, Dhuhr, Asr, Maghrib and Isha each a stepper of minutes («+2», «0», «-3»), up to 30 earlier or
  later, with today's adjusted time under the name. Home, Prayer day, the reminders and the adhan all
  use the adjusted times.
- Two more adhan voices: «المسجد النبوي» and «راغب مصطفى غلوش», the recordings meypod/al-azan uses
  (`tools/fetch-adhans.sh` downloads them from meypod/audio_files).
- Inputs on Home (#20): a round button between Wi-Fi and the night button, for remotes without a Source button. It opens
  what Source opens, the TV's own inputs screen (TCL's input bar on the 55P7K). Where the firmware has none, it
  opens Afnon's Inputs panel (design/Inputs.dc.html): the TV's passthrough sources from the TV Input Framework,
  HDMI first, and OK switches to one through the TV's own player. Whether something is plugged in shows only
  where the TV reports it. A TV with neither gets no button. `--es test inputs` presses the button and
  `--es test inputs-panel` opens Afnon's panel.
- Oman's Holy Quran Radio (إذاعة القرآن الكريم، سلطنة عُمان, ayn.om/live/164) in Settings → Radio: its public HLS
  stream on the Mangomolo CDN, which plays without a token. It adds the host `partwota.cdn.mgmlcdn.com` to the
  README's Privacy list.
- Canada: Montreal, Calgary, Ottawa, Edmonton, Winnipeg, Mississauga, Vancouver and Halifax (#25), on ISNA like
  Toronto. Denmark: Copenhagen (#23), on MWL. Now 245 cities in 45 countries.
- Morocco: calculation method «وزارة الأوقاف والشؤون الإسلامية، المملكة المغربية» (Ministry of Habous) and 44 cities,
  capital first then by size (Rabat, Casablanca, Fes, Tangier, Marrakech … Ifrane, Zagora). The
  ministry publishes times, not its method, so the rules were recovered from its tables (habous.gov.ma, October 2026
  for 44 cities, and Tetouan's whole 2019 year from the Internet Archive): Fajr 19° with seconds dropped, Isha 17°,
  Dhuhr transit + 5 min, Asr with the sun's declination at Asr itself, sunrise and Maghrib at each city's own
  horizon (lower in the Atlas than on the coast), the rest rounded. `Habous.java` computes them on adhan-java's
  solar positions, since its parameters can't round, take seconds or set a horizon. Against the October 2026 table
  98.8% of the 8184 times are on the minute and the rest a minute off; Tetouan's 2019 year, not fitted to, is 90.8%
  on the minute and within one throughout. Each city sits at the point the table matches, within 7 km of its centre.
  Morocco keeps legal time on GMT since 20 September 2026 (decree 2.26.530): TVs whose time-zone data predates it
  show Africa/Casablanca an hour ahead, so set such a TV to a GMT+0 zone until its firmware updates.

### Changed
- Web preview (`site/`): night mode (Home's button and Settings → Display), the radio card's Station button, Settings →
  Adjust the times and What's new, and the prayer rules above (adjusted times, the Hijri day from Maghrib,
  Jumu'ah until Maghrib, Umm al-Qura's Ramadan Isha, above 48°).
- The Hijri date turns at Maghrib, as the Islamic day does: from Maghrib to midnight it shows the next day's date,
  and its weekday with it (Friday evening reads السبت). The weekday moved from the Gregorian line to the Hijri one
  (Home, Prayer day, the screensaver). Ramadan follows the Hijri day, so its first night shows the suhoor and the
  night of Eid doesn't; «سورة الكهف اليوم» shows from Thursday's Maghrib to Friday's. Jumu'ah replaces Dhuhr on
  Friday until its Maghrib, then the strip says الظهر again.
- Umm al-Qura (the Saudi cities): Isha is 2 hours after Maghrib in Ramadan instead of 1½, from the first night of
  Ramadan to the last (moved by the Hijri offset with the date shown), as Saudi Arabia's calendar and
  meypod/al-azan have it. Settings shows it under the method.
- Cities beyond 48°, north or south (London, Paris, Berlin, Amsterdam, Copenhagen, Edmonton…): Fajr is no earlier
  than a seventh of the night before sunrise and Isha no later than a seventh after Maghrib, as al-azan has it.
  On summer nights, when the sun never reaches their angles, both were near 1 a.m.; the limit also moves them by
  some minutes from about spring to autumn.

### Fixed
- Afnon remote buttons (and the call to prayer) now also come back after a force-stop when Android marked the
  service crashed: it stays listed as on but is never started again until it leaves the list. `ensureOn` takes it
  out and puts it back a second later when it is listed but nothing runs, and looks again 3 s after listing a
  missing one. On the TCL 55P7K, a force-stop and one press of Home left it off two times in three; now none.
- Lists over the screen (Settings' lists and the radio card's Station) no longer cut off the last item: its focus
  ring and the bottom of its tile were clipped, plainly with only two groups. The list is now as tall as its
  whole tiles, rings included, and moves a whole item at a time when it scrolls.
- Home's More row no longer repeats the favourites. It left out only the saved favourites, so when one of them
  wasn't installed and another app filled its slot, that app showed in both rows. It now leaves out what the
  favourites row shows.
- TCL's remote pairing service (`com.tcl.tcl_bt_rcu_service`, "TCL_BT_RCU_Service") is no longer listed as an app:
  its launcher entry is only a test screen.
- TCL: the remote's Source button opened the input bar and closed it again at once, so nothing seemed to happen.
  TCL's window manager opens that bar (com.tcl.suspension) on Source itself, and a second start from Afnon's
  remapping toggled it shut; Source and TV are left to the firmware there now.

## [0.7] - 2026-10-28

### Added
- Calculation method «وزارة الأوقاف والشؤون الدينية، سلطنة عُمان» (Oman Ministry of Awqaf): Fajr and Isha at 18°, Asr
  by the standard shadow, +5 minutes on Dhuhr, Asr and Maghrib. The ministry publishes no parameters, so they were
  fitted to its own timetable (mara.gov.om/arabic/calendar_page1.asp): across 15 Omani cities and 2026 every prayer
  is within 1 minute of it (2 in one case), offline as before.
- Eleven Omani cities (Barka, Rustaq, Sur, Ibri, Al Buraimi, Khasab, Duqm, Bahla, Ibra, Samail, Adam); all Omani
  cities start on the Awqaf method. Muscat is placed at the point the ministry's Muscat timetable matches (58.28°E).
- Albany, NY in the location list (ISNA method), now 137 cities. New York's times are up to 15 minutes off in
  Albany, NY over the year (Maghrib and Isha early in summer).
- Indonesia: 44 more cities, 48 in all, largest first: the province capitals (for South and North Kalimantan and
  North Maluku, their largest city: Banjarmasin, Tarakan, Ternate) and the other big cities, Bekasi, Depok and
  Tangerang among them. Now 181 cities.

### Fixed
- The call to prayer no longer stays off after Afnon is force-stopped. Android drops a force-stopped app's
  accessibility service from the enabled list, and TV cleaners force-stop apps (Xiaomi's TV Manager), so the
  remote buttons service and the adhan were found off on a Xiaomi MiTV-MOOQ0 and on the TCL 55P7K. Home now turns
  it back on (with setup's WRITE_SECURE_SETTINGS grant), unless it was turned off in Settings.
- The app list no longer shows a TV's built-in phone-only entries: on a Xiaomi MiTV-MOOQ0, Clock, MediaTek's
  Netflix watcher ("com.mediatek.tv.serv…") and a vendor disclaimer screen were on Home's More row. A preinstalled,
  never-updated system app with no TV entry is left out unless Afnon names it or it is a favourite; sideloaded
  phone apps still show. Nothing changes on the TCL, where every app has a TV entry.

### Changed
- Calculation methods are `Method` objects (`Method.java`) instead of adhan-java's enum, so Afnon can define its own;
  the saved ids are unchanged. The web preview mirrors the new method.

## [0.6.1] - 2026-10-25

### Fixed
- Home no longer crashes on start on a TV with fewer than four apps besides Afnon (found on a stock Android TV
  9 emulator); the missing favourites show as empty tiles.
- The installer (and `tools/install.sh`) can make Afnon Home on stock Android TV and Google TV. There
  `set-home-activity` says "Success" but Home keeps opening the stock launcher, whose filter outranks any app,
  so the step showed "Afnon is not set". The home step now turns the stock launcher off (plus Google's setup app
  on Google TV) behind a safety switch on the TV that turns it back on after 5 minutes unless Afnon came up and
  stayed up, puts it back at once if Afnon didn't, and notes it for the cleanup's undo. Installers already out
  get this from the release's `tools/setup-steps.txt`.
- When a required setup step fails, the installer stays on the step list with Try again and Continue, instead of
  moving on to the city after a second and showing the red step only at the very end.

## [0.6] - 2026-10-25

### Added
- Afnon Installer (`installer/`): an Android phone app that installs Afnon on a TV with no computer. It guides
  the user through Developer options, finds the TV on the Wi-Fi (mDNS for classic network debugging, Wireless
  debugging's random port and the pairing port, plus a sweep for port 5555, or an address typed by hand with a
  port scan), connects with "Allow debugging?" or a pairing code, downloads the latest release and runs the
  same setup as `tools/install.sh`. Arabic (for Arabic phones) and English. Built by `.github/workflows/installer.yml`.
  After the install it sets Afnon up: the city, language, adhan and spoken reminder; the four favourites; and a
  cleanup that turns off ads, tracking and preloaded apps, with an undo. TV menu names on the screens that send
  the user into the TV are shown in Arabic and English, since the TV's language isn't known yet.
- `SetupProvider`: what the phone installer reads and sets over ADB (cities, regions, apps and their icons, the
  button table, the settings above), guarded by the DUMP permission so only the shell reaches it.
- Remote buttons are a setting now (pref `keys`, `KEY=package` pairs), defaulting to the old table; a new table
  applies at once, through TCL's remapping as before.
- `tools/setup-steps.txt`: the setup after `adb install`, in one file that `tools/install.sh` runs and the phone
  installer reads from the release's tag. Each step has a check (`?|` line) that both run before and after it.
- The installer tracks what can be undone after setup in three states: not set, set, and checked on the TV.
  Setup steps already in place are left alone; cleaned apps are confirmed off, and ones a firmware update turned
  back on are offered again.
- `tools/clean-catalog.tsv`, from cleanyourtv's per-TV debloat lists (MIT) by `tools/gen-clean-catalog.py`, and
  refreshed weekly by `.github/workflows/clean-catalog.yml`.

### Changed
- `tools/install.sh` and the release steps build `:app` only, now that the repo has a second module.

### Fixed
- Installer: no longer hangs on "Installing Afnon". libadb 3.1.1 loses the TV's close of a stream that still
  has data queued, so a quick command (the first one, `getprop`) waited for ever; the installer now notices
  the close itself.
- Installer: Continue on prayer times took about 10 s with nothing on screen. Its settings now go to the TV in
  one ADB shell instead of one each, and the button says it is saving and takes no second tap.
- Home rebuilds when the language, city or another setting changed while it was away and the Home key brings it
  back. It used to reload the words but keep the old layout: half English, half Arabic, after the phone
  installer or Afnon Settings changed the language.

## [0.5] - 2026-10-22

### Added
- Settings → Reminders → Close the call screen: when the adhan ends, or 1, 5 or 10 minutes after it appears (10,
  as before, by default). Then it's back to what was playing. With no adhan playing (turned off, or stopped with
  the button), "when the adhan ends" closes it after a minute. The call screen's hint says which.
- Spoken reminder: «اقترب موعد صلاة …» with the reminder card or banner (Settings → Reminders, on by default).
- Announce the time: «حان الآن موعد صلاة …» when a prayer's time begins with its adhan off, either for all prayers
  or by that prayer's bell (on by default). Friday says الجمعة. Both lower whatever is playing for a moment
  instead of pausing it, and each is said once per prayer, also across a restart of the remote buttons service.
  The 12 clips are not in the repo: `tools/fetch-announce.sh` (run by `install.sh` the first time) records
  them with a Microsoft neural Arabic voice through edge-tts into `app/src/main/assets/announce/`; without them
  both stay silent. Release APKs include them. `--es test announce` tries it; `--es test banner` and
  `--es test reminder` now say the reminder too.

### Changed
- The reminder can come 5, 10, 15, 20 or 30 minutes before each prayer (or not at all). Settings → Reminders →
  Remind me before prayer is now a list, like the adhan voices; 15 is still the default.
- The Hijri date comes first: on Home it is the line under the clock (with the city) and the Gregorian date is
  the smaller line below it; on Prayer day the date line starts with it.
- The verse reference under the arch («النساء 103») follows the digits setting like every other number; it was
  always Eastern Arabic (١٠٣), even with Western digits chosen. It is the only surah:ayah reference on screen:
  Friday, Ramadan, the call screen and the screensaver show none.

## [0.4] - 2026-10-22

### Added
- 59 more cities, now 136 in 43 countries: India, Pakistan, Bangladesh, Sri Lanka, Maldives, Indonesia, Malaysia,
  Singapore, Brunei, Thailand, Japan, South Korea, Turkey, the United Kingdom, France, Germany, the Netherlands,
  Belgium, Austria, Switzerland, Italy, Spain, Bosnia and Herzegovina, Canada, Kenya, Nigeria, South Africa,
  Australia and New Zealand, plus Houston and Los Angeles. Each starts on its mosques' calculation method. Thanks,
  @mohammed-althaf-h (#4).

### Changed
- Location is picked by region first (Arab world, Asia, Europe, Americas, Africa, Oceania), then country (A to Z),
  then city, so no list is longer than 16.
- Picking a city also sets its usual Asr school: Hanafi for Pakistan, Bangladesh and most Indian cities (Kerala and
  Chennai stay Shafi'i). The Asr row can still change it.

### Fixed
- In Settings, list chooser items no longer draw over the chooser's title when scrolled (#8, thanks
  @mohammed-althaf-h in #9).

## [0.3.1] - 2026-10-22

### Changed
- Settings keys are the same on every row: the arrows only move (toward the start side goes back to the
  sections), and OK is the only key that changes anything. OK on a choice or the Hijri offset starts editing it
  (a ring shows round the control): ◀▶ move the choice, OK saves, Back cancels. OK flips a switch and opens a
  list as before. Every save shows "✓ Saved" at the end of the hint line for 2 s. Reported in #5 (thanks,
  @mohammed-althaf-h).

## [0.3] - 2026-10-22

### Added
- United States in the location list, with New York, Chicago and Dallas (ISNA method).
  The Hijri date and Ramadan mode still use Umm al-Qura, so US users who follow local moon sighting set the Hijri
  offset.
- A web preview of the launcher in `site/` (Astro, deployed to GitHub Pages by `.github/workflows/site.yml`): every
  screen in Arabic and English, driven by the arrow keys like the remote, with live prayer times for the visitor's
  chosen city. It reads the app's own strings (`Text.java`), cities, methods, stations and fonts at build time, so
  it never keeps a second copy. One page per screen and mode, with titles, descriptions, `hreflang`, a sitemap and
  structured data for search engines.
- `CODE_OF_CONDUCT.md`, `SECURITY.md`, issue templates (bug, prayer times or city, TV report, idea) and a pull
  request template. `THIRD_PARTY.md` now lists every radio station and the reciter channels.

### Changed
- `afnon-mihrab/tokens.json` is the single source of the design tokens. `Tokens.java` and `colors.xml` are now
  generated from it (`npm run tokens` in `site/`, Style Dictionary), as is the site's CSS; CI fails if they drift.
  The 15 colours that were hard-coded in the app (screensaver, menus, the reminder card, Qibla rings, the banner
  track, the Settings sidebar) are tokens now. Every value is unchanged.

## [0.2.1] - 2026-10-22

### Fixed
- A prayer's reminder and the call to prayer no longer come back after you close them. Each check computed the
  prayer's time with a few different milliseconds, so it never matched the one already shown; the reminder
  returned within 15 s and the call screen during its first two minutes. What was shown is also saved, so a
  restart of the remote buttons service (low memory, TCL's background manager) doesn't show it again.

## [0.2] - 2026-10-21

### Added
- Radio stations: Settings → Radio → Station picks broadcast Quran radios (Cairo, Nablus, Shabab FM Quran, Qatar 1
  and 2, Jordan) or one of 10 reciters' 24/7 channels from mp3quran.net. Each URL is the station's own stream;
  the same single player plays them. Home's card, the screensaver and the screen-off view show the station.
  `--es station <id>` picks one from adb.
- 57 cities, for 74 in 13 countries. Coordinates and Arabic names from Wikipedia/Wikidata.
  - Palestine, the seat of every governorate: Jerusalem, Ramallah, Nablus, Hebron, Bethlehem, Jenin, Tulkarm,
    Qalqilya, Salfit, Tubas, Jericho, Gaza, Jabalia, Deir al-Balah, Khan Yunis and Rafah.
  - Lebanon (Beirut, Tripoli, Sidon, Tyre, Baalbek), Syria (Damascus, Aleppo, Homs, Hama, Latakia, Deir ez-Zor),
    Iraq (Baghdad, Basra, Mosul, Erbil, Najaf, Karbala, Kirkuk, Sulaymaniyah), Bahrain (Manama, Muharraq),
    Oman (Muscat, Salalah, Sohar, Nizwa) and Yemen (Sanaa, Aden, Taiz, Hodeidah, Mukalla).
  - More cities where there was one: Saudi Arabia (Jeddah, Dammam, Taif, Tabuk, Abha) with Umm al-Qura,
    UAE (Abu Dhabi, Sharjah, Al Ain) with the Dubai method, Jordan (Irbid, Zarqa, Aqaba).
  - The new countries use the Muslim World League method, like Amman; the method row can still change it.
- A `redirects` preference (`from=to` package pairs) that opens another app whenever one app's screen comes up,
  for remote buttons the firmware hard-wires to an app that can't be replaced (`Redirects.java`). Empty by default.
- A `key_filter` preference (`auto`, `on`, `off`) to force key filtering on or off on a TV the guess gets wrong.

### Changed
- Location picks a country first, then one of its cities, so the remote never scrolls through all 74. A country
  with a single city is picked at once.

### Fixed
- On TVs whose firmware answers the remote's buttons itself (CVTE boards, e.g. Super General), holding Volume
  works continuously and the Source button opens the TV's own source menu again. The remote buttons service no
  longer filters keys there (`FirmwareKeys.java`, detected by CVTE's `android.intent.action.HOTKEYSERVICE`).
  CVTE's firmware leaves Source to the app in front, so Home now opens the TV's source menu itself.
- `tools/install.sh` grants location, so Home shows the Wi-Fi name on a fresh install (Android 9+ hides it otherwise).
- Where the service still filters keys, a button whose target is missing (an app that isn't installed, or no
  Android TV inputs screen) now passes through to the TV instead of doing nothing.
- Settings no longer stops answering OK after you leave it with a list open (city, method, adhan) and change
  something elsewhere, such as the room direction: coming back rebuilt the screen without the list but kept it
  marked as open.
- In the settings lists (cities, methods, adhan voices), items scrolled up no longer draw over the list's title.
- Settings → Room direction stays open. Settings acts on OK's press and the picker on its release, so the same
  press closed the picker at once and saved 0°.
- Screen off while listening uses TCL's Audio Only on Android TV 11 TCL sets too (tested on a C06_2K_GB set),
  where TCL Settings hosts it in `com.tcl.settings` instead of `com.android.tv.settings`.

## [0.1.1] - 2026-10-21

### Fixed
- Holding Volume Up or Down on the remote changes the volume continuously again, instead of one step per hold.
  The remote buttons service no longer filters keys on TCL TVs, which had stopped held keys from repeating.

### Changed
- On TCL TVs, the remote's app, Settings, Input and All apps buttons are now handed to TCL's own button
  remapping (`TclKeys.java`). Other TVs keep the previous behaviour.
- `tools/install.sh` and the other tools find adb by themselves (PATH, the Android SDK in `local.properties`,
  `ANDROID_HOME`, or the default SDK folder). `ADB_BIN` still overrides.
- `tools/restore.sh` also removes the TCL button mappings.

## [0.1] - 2026-10-21

First public release.

### Added
- Home with the next prayer and a live countdown in a mihrab arch, the day's six times, favourites and more apps.
- Today's prayers with an adhan on/off bell per prayer, the Qibla dial and room direction.
- Reminders before each prayer, and the call screen with the adhan at prayer time.
- 14 adhan voices plus a separate Fajr adhan.
- Friday (Jumu'ah, Surat al-Kahf) and Ramadan (iftar and suhoor) modes.
- Quran Radio Cairo 98.2 FM with live level bars; pauses for the adhan; screen off while listening (TCL Audio Only).
- Screensaver, on-TV settings and remote button mapping.
- Arabic (RTL) first, with English.

[Unreleased]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.12...HEAD
[0.12]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.11.2...v0.12
[0.11.2]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.11.1...v0.11.2
[0.11.1]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.11...v0.11.1
[0.11]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.10...v0.11
[0.10]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.9...v0.10
[0.9]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.8.2...v0.9
[0.8.2]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.8.1...v0.8.2
[0.8.1]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.8...v0.8.1
[0.8]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.7...v0.8
[0.7]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.6.1...v0.7
[0.6.1]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.6...v0.6.1
[0.6]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.5...v0.6
[0.5]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.4...v0.5
[0.4]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.3.1...v0.4
[0.3.1]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.3...v0.3.1
[0.3]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.2.1...v0.3
[0.2.1]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.2...v0.2.1
[0.2]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.1.1...v0.2
[0.1.1]: https://github.com/egyjs/afnon-android-tv-launcher/compare/v0.1...v0.1.1
[0.1]: https://github.com/egyjs/afnon-android-tv-launcher/releases/tag/v0.1
