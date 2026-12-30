// Every page of the preview: one per TV screen or mode, in Arabic (default, at the root) and English (/en/).
import type { Lang } from './text';

export const REPO = 'https://github.com/egyjs/afnon-android-tv-launcher';
export const APK = `${REPO}/releases/latest/download/afnon.apk`;
export const INSTALLER = `${REPO}/releases/latest/download/afnon-installer.apk`;

type L = Record<Lang, string>;
export type Page = {
  slug: string; // '' is Home
  screen: 'home' | 'prayer-day' | 'apps' | 'settings' | 'call' | 'screensaver';
  mode?: 'friday' | 'ramadan' | 'reminder' | 'call';
  nav: L;
  inNav?: boolean; // false for landing/SEO pages: reachable and in the sitemap, not in the Screens nav
  title: L;
  description: L;
  body: Record<Lang, string[]>;
};

export const PAGES: Page[] = [
  {
    slug: '', screen: 'home',
    nav: { ar: 'الرئيسية', en: 'Home' },
    title: { ar: 'أفنون · شاشة رئيسية لتلفاز أندرويد حول يوم الصلاة', en: 'Afnon · An Android TV home screen built around the prayer day' },
    description: {
      ar: 'أفنون شاشة رئيسية مجانية ومفتوحة المصدر لتلفاز أندرويد، تدور حول يوم الصلاة: مواقيت دون إنترنت لـ 245 مدينة في 45 دولة، القبلة، الأذان بـ 16 صوتا، وضعا رمضان والجمعة، و19 محطة إذاعة قرآن. بالعربية والإنجليزية والإندونيسية، والتثبيت من هاتفك دون كمبيوتر.',
      en: 'Afnon is a free, open-source Android TV launcher built around the prayer day: offline prayer times for 245 cities in 45 countries, Qibla, adhan (16 voices), Ramadan and Friday modes, 19 Quran radio stations. Arabic, English and Indonesian. Install from your phone — no computer needed.',
    },
    body: {
      ar: [
        'أفنون يستبدل الشاشة الرئيسية لتلفاز أندرويد بشاشة واحدة هادئة. الصلاة القادمة وعدها التنازلي داخل محراب، ومواقيت اليوم الستة في الأعلى، وتطبيقاتك المفضلة تحتها، والأذان يأتي إلى التلفاز وحده في وقته.',
        'المواقيت تتحسب على التلفاز نفسه دون إنترنت، لـ 245 مدينة في 45 دولة، مع اختيار طريقة الحساب ومذهب العصر وتعديل التاريخ الهجري.',
        'هذه معاينة تفاعلية للشاشة: استخدم الأسهم ومفتاح Enter كأنها أزرار جهاز التحكم، أو اضغط بالفأرة. المواقيت محسوبة لمدينتك المختارة الآن.',
      ],
      en: [
        'Afnon replaces the stock launcher on an Android TV with one quiet screen. The next prayer and a live countdown sit inside a mihrab arch, the day’s six times run across the top, your favourite apps sit below, and the call to prayer comes to the TV by itself.',
        'Times are calculated on the TV, fully offline, for 245 cities in 45 countries, with your choice of calculation method, Asr school and Hijri date offset.',
        'This is a live preview of the screen: use the arrow keys and Enter like the remote, or click. The times are calculated for your chosen city right now.',
      ],
    },
  },
  {
    slug: 'prayer-day', screen: 'prayer-day',
    nav: { ar: 'مواقيت اليوم والقبلة', en: 'Today & Qibla' },
    title: { ar: 'مواقيت الصلاة اليوم والقبلة على التلفاز · أفنون', en: 'Today’s prayer times and Qibla on your TV · Afnon' },
    description: {
      ar: 'كل مواقيت اليوم مع الوقت المتبقي لكل صلاة، وجرس أذان لكل صلاة، واتجاه القبلة من مدينتك ومن مكان جلوسك أمام التلفاز.',
      en: 'Every prayer time today with its countdown, an adhan bell per prayer, and the Qibla from your city and from where you sit facing the TV.',
    },
    body: {
      ar: [
        'شاشة «مواقيت اليوم» تعرض الصلوات الست مع الوقت المتبقي لكل منها، وجرسًا يشغّل الأذان أو يوقفه لكل صلاة على حدة.',
        'البوصلة تعرض اتجاه القبلة من مدينتك. وبعد ضبط اتجاه الغرفة مرة واحدة، تقول لك الشاشة أين القبلة منك: أمامك أو خلفك أو عن يمينك.',
      ],
      en: [
        'Today’s prayers shows all six times with the time left to each, and a bell that turns the adhan on or off for each prayer.',
        'The compass shows the Qibla bearing from your city. Set which way the TV faces once, and the screen tells you where the Qibla is from your seat: ahead, behind or to one side.',
      ],
    },
  },
  {
    slug: 'reminder', screen: 'home', mode: 'reminder',
    nav: { ar: 'تذكير قبل الصلاة', en: 'Reminder' },
    title: { ar: 'تذكير قبل الصلاة على التلفاز · أفنون', en: 'A reminder before each prayer on your TV · Afnon' },
    description: {
      ar: 'قبل كل صلاة بدقائق تظهر بطاقة على الشاشة الرئيسية، أو شريط فوق أي تطبيق مفتوح، فلا تفوتك الصلاة وأنت تشاهد.',
      en: 'Minutes before each prayer a card appears on Home, or a banner over whatever app is open, so you never miss a prayer while watching.',
    },
    body: {
      ar: ['تختار في الإعدادات متى يظهر التذكير: قبل الصلاة بعشر دقائق أو بخمس عشرة، أو إيقافه. ويتحوّل إطار المحراب إلى الذهبي الفاتح في آخر ربع ساعة.'],
      en: ['Settings picks when the reminder comes: 10 or 15 minutes before the prayer, or off. The arch outline turns light gold in the last quarter hour.'],
    },
  },
  {
    slug: 'call', screen: 'call', mode: 'call',
    nav: { ar: 'الأذان', en: 'The call' },
    title: { ar: 'الأذان على التلفاز في وقته · أفنون', en: 'The adhan on your TV, on time · Afnon' },
    description: {
      ar: 'في وقت الصلاة تظهر شاشة الأذان فوق أي شيء يُعرض ويُرفع الأذان وحده، بـ 16 صوتًا وأذان خاص للفجر.',
      en: 'At prayer time the call comes up over whatever is playing and the adhan plays by itself, with 16 voices and a separate Fajr adhan.',
    },
    body: {
      ar: ['إذا كان التلفاز صامتًا أو صوته صفرًا يرتفع الصوت للأذان ثم يعود كما كان. وتُغلق الشاشة بزر الرجوع أو وحدها بعد عشر دقائق. (المعاينة على الويب لا تشغّل صوت الأذان.)'],
      en: ['If the TV is muted or at zero, the volume comes up for the adhan and goes back afterwards. Back dismisses it, or it closes by itself after ten minutes. (The web preview does not play the adhan audio.)'],
    },
  },
  {
    slug: 'friday', screen: 'home', mode: 'friday',
    nav: { ar: 'الجمعة', en: 'Friday' },
    title: { ar: 'وضع الجمعة: صلاة الجمعة وسورة الكهف · أفنون', en: 'Friday mode: Jumu’ah and Surat Al-Kahf · Afnon' },
    description: {
      ar: 'يوم الجمعة تحلّ صلاة الجمعة محل الظهر في المحراب وفي المواقيت، مع تذكير بقراءة سورة الكهف.',
      en: 'On Fridays Jumu’ah replaces Dhuhr in the arch and the times, with a reminder to read Surat Al-Kahf.',
    },
    body: {
      ar: ['يعمل وضع الجمعة وحده من التاريخ، دون أي إعداد.'],
      en: ['Friday mode switches itself on from the date, with nothing to set.'],
    },
  },
  {
    slug: 'ramadan', screen: 'home', mode: 'ramadan',
    nav: { ar: 'رمضان', en: 'Ramadan' },
    title: { ar: 'وضع رمضان: العد التنازلي للإفطار والسحور · أفنون', en: 'Ramadan mode: countdown to iftar and suhoor · Afnon' },
    description: {
      ar: 'في رمضان يعدّ المحراب تنازليًا إلى الإفطار، ويعرض موعد انتهاء السحور.',
      en: 'In Ramadan the arch counts down to iftar and shows when suhoor ends.',
    },
    body: {
      ar: ['يبدأ وضع رمضان وحده من التاريخ الهجري (أم القرى)، ويمكن تعديل التاريخ يومًا أو يومين في الإعدادات حسب رؤية الهلال في بلدك.'],
      en: ['Ramadan mode starts by itself from the Hijri date (Umm al-Qura), which Settings can shift a day or two to match the moon sighting where you live.'],
    },
  },
  {
    slug: 'apps', screen: 'apps',
    nav: { ar: 'كل التطبيقات', en: 'All apps' },
    title: { ar: 'كل التطبيقات · أفنون', en: 'All apps · Afnon' },
    description: {
      ar: 'كل التطبيقات المثبتة على التلفاز في شبكة واحدة، مع الصلاة القادمة في الأعلى. اضغط OK مطولًا لوضع تطبيق في المفضلة.',
      en: 'Every app on the TV in one grid, with the next prayer at the top. Hold OK to put an app in favourites.',
    },
    body: {
      ar: ['المعاينة تعرض أسماء تطبيقات للتوضيح؛ على التلفاز تظهر تطبيقاتك أنت.'],
      en: ['The preview shows example apps; on the TV you see your own.'],
    },
  },
  {
    slug: 'settings', screen: 'settings',
    nav: { ar: 'الإعدادات', en: 'Settings' },
    title: { ar: 'إعدادات أفنون: المدينة وطريقة الحساب والأذان والإذاعة', en: 'Afnon settings: city, method, adhan and radio' },
    description: {
      ar: 'اختر مدينتك وطريقة حساب المواقيت ومذهب العصر والتذكير وصوت الأذان ومحطة إذاعة القرآن الكريم واللغة والأرقام.',
      en: 'Choose your city, calculation method, Asr school, reminders, adhan voice, Quran radio station, language and digits.',
    },
    body: {
      ar: ['الإعدادات في المعاينة تعمل فعلًا: غيّر المدينة أو طريقة الحساب وارجع إلى الرئيسية لترى مواقيتك. تُحفظ في هذا المتصفح فقط.'],
      en: ['The settings in this preview work: change the city or method and go back Home to see your own times. They are saved in this browser only.'],
    },
  },
  {
    slug: 'screensaver', screen: 'screensaver',
    nav: { ar: 'شاشة التوقف', en: 'Screensaver' },
    title: { ar: 'شاشة التوقف: محراب خافت والصلاة القادمة · أفنون', en: 'Screensaver: a dim arch and the next prayer · Afnon' },
    description: {
      ar: 'شاشة توقف خافتة: محراب ينتقل ببطء مع الساعة والصلاة القادمة، والإذاعة إن كانت تعمل.',
      en: 'A dim screensaver: a slowly drifting arch with the clock and the next prayer, plus the radio when it plays.',
    },
    body: {
      ar: ['تتحرك كل دقيقة لتحمي الشاشة، وتبقى خافتة لتناسب الغرفة ليلًا.'],
      en: ['It moves every minute to protect the panel and stays dim for a dark room.'],
    },
  },
  {
    slug: 'mosques', screen: 'home', inNav: false,
    nav: { ar: 'للمساجد', en: 'For mosques' },
    title: { ar: 'شاشة مواقيت صلاة مجانية للمساجد على تلفزيون أندرويد · أفنون', en: 'Afnon for mosques · A free prayer display on an Android TV' },
    description: {
      ar: 'شاشة مواقيت صلاة مجانية للمساجد على تلفزيون أندرويد عادي: الصلاة القادمة وعدها التنازلي، مواقيت اليوم، وضعا رمضان والجمعة، بدون اشتراك أو حسابات أو إعلانات.',
      en: 'A free prayer display for mosques on an ordinary Android TV: next prayer and countdown, the day’s times, Ramadan and Friday modes. No subscription, no accounts, no ads.',
    },
    body: {
      ar: [
        'شاشة صلاة مجانية على تلفزيون أندرويد عادي. بدون اشتراك، بدون حسابات، وبدون إعلانات.',
        'تعرض الشاشة الصلاة القادمة والعد التنازلي لها بحروف كبيرة واضحة، ومواقيت اليوم الستة في الأعلى. في رمضان: العد التنازلي للإفطار والسحور. وفي يوم الجمعة: صلاة الجمعة وتذكير بسورة الكهف، بالإضافة إلى إذاعة القرآن الكريم إذا أردتم تشغيلها بين الصلوات.',
        'تتحسب المواقيت على التلفزيون نفسه دون إنترنت. اختاروا المدينة وطريقة الحساب ومذهب العصر مرة واحدة، كما يتوفر خيار تعديل التاريخ الهجري إذا اختلفت رؤية الهلال عندكم.',
        'تحتاجون إلى تلفزيون أندرويد (Android TV أو Google TV) وهاتف أندرويد للتثبيت مرة واحدة دون كمبيوتر: نزلوا المثبت من الرابط في الأعلى، مع اتصال الهاتف والتلفزيون بشبكة الواي فاي نفسها، واتبعوا الخطوات على الشاشة: جهز، وصل، ثبت. وبعد الانتهاء أغلقوا خيار التصحيح من إعدادات التلفزيون، وسيواصل أفنون العمل بشكل طبيعي.',
        'التنظيف من الإعلانات والتطبيقات المثبتة مسبقا اختياري وقابل للتراجع. وأفنون مفتوح المصدر ومجاني، ويمكن لأي شخص مراجعة الكود. هل لديكم أسئلة؟ افتحوا بلاغا على GitHub من رابط الكود المصدري في الأسفل.',
      ],
      en: [
        'A free prayer display on an ordinary Android TV. No subscription, no accounts, no ads.',
        'It shows the next prayer with a large countdown, the day’s six times, iftar and suhoor countdowns in Ramadan, Friday mode, and optional Quran radio between prayers.',
        'Prayer times are calculated on the TV itself, offline. Set the city, calculation method and Asr school once, with a Hijri date offset if your moon sighting differs.',
        'You need an Android TV (Android TV or Google TV) and an Android phone to install once, no computer: get the installer from the link above, keep phone and TV on the same Wi-Fi, and follow the screens. Afterwards switch debugging off on the TV; Afnon keeps working.',
        'Cleaning off ads and preloaded apps is optional and reversible. Afnon is free and open source (MIT). Questions: open an issue on GitHub from the source link below.',
      ],
    },
  },
  {
    slug: 'ramadan-1448', screen: 'home', mode: 'ramadan', inNav: false,
    nav: { ar: 'رمضان ١٤٤٨', en: 'Ramadan 1448' },
    title: { ar: 'جهز تلفازك لرمضان · أفنون', en: 'Get your TV ready for Ramadan · Afnon' },
    description: {
      ar: 'رمضان متوقع في 8 فبراير 2027 حسب رؤية الهلال. اجعل شاشة التلفاز تخبر العائلة كلها بالوقت المتبقي على الإفطار: عد تنازلي للإفطار والسحور، أذان، وإذاعة قرآن بدون إعلانات.',
      en: 'Ramadan is expected on 8 February 2027, subject to moon sighting. Let the TV tell the whole family how long is left to iftar: iftar and suhoor countdowns, adhan and Quran radio, with no ads.',
    },
    body: {
      ar: [
        'رمضان متوقع في 8 فبراير 2027 حسب رؤية الهلال. اجعل شاشة التلفاز تخبر العائلة كلها بالوقت المتبقي على الإفطار.',
        'في رمضان يعد المحراب تنازليا للإفطار والسحور في منتصف الشاشة بخط واضح يرى من آخر الغرفة، مع مواقيت اليوم الستة في الأعلى، والصلاة القادمة دائما أمامك. يرتفع الأذان على التلفاز وحده في وقته بـ 16 صوتا تختار منها وأذان خاص للفجر، مع تنبيه قبل كل صلاة، وإذاعة القرآن الكريم بـ 19 محطة وقارئا.',
        'تعمل المواقيت دون إنترنت لـ 245 مدينة في 45 دولة؛ اختر مدينتك وطريقة الحساب مرة واحدة. بدون إعلانات، بدون حسابات، وبدون تتبع. بدلا من أن ينظر كل فرد في هاتفه، تجيب الشاشة في غرفة المعيشة الجميع.',
        'التثبيت من هاتفك دون كمبيوتر: نزل المثبت على هاتف أندرويد من الرابط في الأعلى، مع اتصال الهاتف والتلفاز بشبكة Wi-Fi نفسها، واتبع الشاشات: جهز التلفاز، وصل، ثبت، ثم اختر مدينتك وتطبيقاتك المفضلة. التنظيف من الإعلانات اختياري وقابل للتراجع، وأغلق خيار التصحيح بعد الانتهاء.',
        'هل يجب أن يكون التلفاز بنظام أندرويد؟ نعم، Android TV أو Google TV. هل لديك آيفون فقط؟ المثبت يحتاج هاتف أندرويد مرة واحدة للتثبيت، وبعدها يعمل التلفاز وحده. هل المواقيت دقيقة لمدينتك؟ اختر طريقة الحساب المعتمدة في مساجد مدينتك، ويتوفر تعديل للتاريخ الهجري عند اختلاف رؤية الهلال.',
      ],
      en: [
        'Ramadan is expected on 8 February 2027, subject to moon sighting. Let the TV tell the whole family how long is left to iftar.',
        'In Ramadan the arch counts down to iftar and suhoor in the middle of the screen, readable from across the room, with the day’s six times on top and the next prayer always in view. The adhan comes to the TV by itself, with 16 voices and a separate Fajr adhan, a reminder before each prayer, and Quran radio with 19 stations and reciters.',
        'Times work offline: 245 cities in 45 countries. Pick your city and calculation method once. No ads, no accounts, no tracking. Instead of everyone checking a phone, the living-room screen answers everyone.',
        'Install from your phone, no computer: get the installer from the link above on an Android phone, keep phone and TV on the same Wi-Fi, and follow the screens — prepare, connect, install, then pick your city and favourites. Cleaning off ads is optional and reversible; switch debugging off when you are done.',
        'Does the TV have to be Android? Yes, Android TV or Google TV. Only an iPhone? The installer needs an Android phone — borrow one once for the install, then the TV runs on its own. Are the times right for your city? Choose the calculation method your city’s mosques follow, with a Hijri offset if the moon sighting differs.',
      ],
    },
  },

  {
    slug: 'tcl', screen: 'home', inNav: false,
    nav: { ar: 'على تلفاز TCL', en: 'On TCL TVs' },
    title: { ar: 'أفنون على تلفاز TCL · مواقيت الصلاة والأذان على الشاشة الرئيسية', en: 'Afnon on TCL TVs · Prayer times and adhan on the home screen' },
    description: {
      ar: 'أفنون شاشة رئيسية لتلفاز TCL حول يوم الصلاة: مواقيت دون إنترنت لـ 245 مدينة، القبلة، الأذان بـ 16 صوتا، وضعا رمضان والجمعة، وإذاعة قرآن، بدلا من إعلانات الشاشة الأصلية. التثبيت من هاتفك دون كمبيوتر.',
      en: 'Afnon is a home screen for TCL TVs built around the prayer day: offline prayer times for 245 cities, Qibla, adhan in 16 voices, Ramadan and Friday modes and Quran radio, instead of stock home-screen ads. Install from your phone, no computer.',
    },
    body: {
      ar: [
        'أفنون على تلفاز TCL يقدم شاشة رئيسية تدور حول الصلاة: مواقيت دون إنترنت، القبلة، الأذان، وضعا رمضان والجمعة، وإذاعة قرآن، بدلا من إعلانات الشاشة الأصلية، بدون حسابات أو تتبع.',
        'التثبيت من هاتف أندرويد على شبكة Wi-Fi نفسها دون كمبيوتر: جهز، وصل، ثبت، واختر مدينتك. يضبط المثبت تطبيق أفنون كشاشة رئيسية، ويمكنه تنظيف الإعلانات والتطبيقات المثبتة مسبقا مع التلفاز بتنظيف قابل للتراجع.',
        'ملاحظة لأجهزة TCL: تضبط أزرار جهاز التحكم من إعدادات TCL نفسها، وتتيح ميزة Audio Only إطفاء الشاشة أثناء الاستماع إلى الإذاعة. أغلق خيار التصحيح بعد التثبيت.',
      ],
      en: [
        'Afnon on TCL TVs: a home screen built around prayer: offline times, Qibla, adhan, Ramadan and Friday modes and Quran radio, instead of the stock screen’s ads, with no accounts and no tracking.',
        'Install from an Android phone on the same Wi-Fi, no computer: prepare, connect, install, pick your city. The installer sets Afnon as home and can reversibly turn off ads and preloaded apps.',
        'Switch debugging off after installing.',
      ],
    },
  },

  {
    slug: 'xiaomi', screen: 'home', inNav: false,
    nav: { ar: 'على تلفاز Xiaomi', en: 'On Xiaomi TVs' },
    title: { ar: 'أفنون على تلفاز Xiaomi · مواقيت الصلاة والأذان على الشاشة الرئيسية', en: 'Afnon on Xiaomi TVs · Prayer times and adhan on the home screen' },
    description: {
      ar: 'أفنون شاشة رئيسية لتلفاز Xiaomi حول يوم الصلاة: مواقيت دون إنترنت لـ 245 مدينة، القبلة، الأذان بـ 16 صوتا، وضعا رمضان والجمعة، وإذاعة قرآن، بدلا من إعلانات الشاشة الأصلية. التثبيت من هاتفك دون كمبيوتر.',
      en: 'Afnon is a home screen for Xiaomi TVs built around the prayer day: offline prayer times for 245 cities, Qibla, adhan in 16 voices, Ramadan and Friday modes and Quran radio, instead of stock home-screen ads. Install from your phone, no computer.',
    },
    body: {
      ar: [
        'أفنون على تلفاز Xiaomi يقدم شاشة رئيسية تدور حول الصلاة: مواقيت دون إنترنت، القبلة، الأذان، وضعا رمضان والجمعة، وإذاعة قرآن، بدلا من إعلانات الشاشة الأصلية، بدون حسابات أو تتبع.',
        'التثبيت من هاتف أندرويد على شبكة Wi-Fi نفسها دون كمبيوتر: جهز، وصل، ثبت، واختر مدينتك. يضبط المثبت تطبيق أفنون كشاشة رئيسية، ويمكنه تنظيف الإعلانات والتطبيقات المثبتة مسبقا مع التلفاز بتنظيف قابل للتراجع.',
        'ملاحظة لأجهزة Xiaomi: إذا أوقف تطبيق TV Manager عمل أفنون، افتح الشاشة الرئيسية مرة واحدة وستعود خدمة أزرار جهاز التحكم تلقائيا. أغلق خيار التصحيح بعد التثبيت.',
      ],
      en: [
        'Afnon on Xiaomi TVs: a home screen built around prayer: offline times, Qibla, adhan, Ramadan and Friday modes and Quran radio, instead of the stock screen’s ads, with no accounts and no tracking.',
        'Install from an Android phone on the same Wi-Fi, no computer: prepare, connect, install, pick your city. The installer sets Afnon as home and can reversibly turn off ads and preloaded apps.',
        'Switch debugging off after installing.',
      ],
    },
  },

  {
    slug: 'sony', screen: 'home', inNav: false,
    nav: { ar: 'على تلفاز Sony', en: 'On Sony TVs' },
    title: { ar: 'أفنون على تلفاز Sony · مواقيت الصلاة والأذان على الشاشة الرئيسية', en: 'Afnon on Sony TVs · Prayer times and adhan on the home screen' },
    description: {
      ar: 'أفنون شاشة رئيسية لتلفاز Sony بنظام Android TV أو Google TV حول يوم الصلاة: مواقيت دون إنترنت لـ 245 مدينة، القبلة، الأذان، وضع رمضان، وإذاعة قرآن بدون إعلانات. التثبيت من هاتفك دون كمبيوتر.',
      en: 'Afnon is a home screen for Sony TVs running Android TV or Google TV, built around the prayer day: offline prayer times for 245 cities, Qibla, adhan, Ramadan mode and Quran radio, with no ads. Install from your phone, no computer.',
    },
    body: {
      ar: [
        'أفنون شاشة رئيسية تدور حول الصلاة: مواقيت دون إنترنت لـ 245 مدينة، القبلة، الأذان، وضعا رمضان والجمعة، وإذاعة قرآن، بدلا من الإعلانات.',
        'صمم أفنون لأي تلفاز يعمل بنظام Android TV أو Google TV، والتثبيت من هاتف أندرويد على شبكة Wi-Fi نفسها دون كمبيوتر، والتنظيف اختياري وقابل للتراجع إذا أردت العودة إلى الوضع السابق. أغلق خيار التصحيح بعد التثبيت.',
        'إذا جربته على Sony، شاركنا طراز الجهاز وما عمل معك في قسم البلاغات على GitHub لمساعدة عائلات أخرى.',
      ],
      en: [
        'Afnon is a home screen built around prayer: offline times for 245 cities, Qibla, adhan, Ramadan and Friday modes and Quran radio, instead of ads.',
        'Afnon is built for any Android TV / Google TV, installs from an Android phone on the same Wi-Fi with no computer, and the cleanup is optional and reversible. Switch debugging off after installing.',
        'If you try it on a Sony, tell us the model and what worked in GitHub issues — it helps other families.',
      ],
    },
  },

  {
    slug: 'hisense', screen: 'home', inNav: false,
    nav: { ar: 'على تلفاز Hisense', en: 'On Hisense TVs' },
    title: { ar: 'أفنون على تلفاز Hisense · مواقيت الصلاة والأذان على الشاشة الرئيسية', en: 'Afnon on Hisense TVs · Prayer times and adhan on the home screen' },
    description: {
      ar: 'أفنون شاشة رئيسية لتلفاز Hisense بنظام Android TV أو Google TV حول يوم الصلاة: مواقيت دون إنترنت لـ 245 مدينة، القبلة، الأذان، وضع رمضان، وإذاعة قرآن بدون إعلانات. التثبيت من هاتفك دون كمبيوتر.',
      en: 'Afnon is a home screen for Hisense TVs running Android TV or Google TV, built around the prayer day: offline prayer times for 245 cities, Qibla, adhan, Ramadan mode and Quran radio, with no ads. Install from your phone, no computer.',
    },
    body: {
      ar: [
        'تأكد أولا أن تلفازك يعمل بنظام Android TV أو Google TV، لأن بعض أجهزة تلفاز Hisense تعمل بنظام VIDAA ولا يعمل أفنون عليها. أفنون شاشة رئيسية تدور حول الصلاة: مواقيت دون إنترنت لـ 245 مدينة، القبلة، الأذان، وضعا رمضان والجمعة، وإذاعة قرآن، بدلا من الإعلانات.',
        'صمم أفنون لأي تلفاز يعمل بنظام Android TV أو Google TV، والتثبيت من هاتف أندرويد على شبكة Wi-Fi نفسها دون كمبيوتر، والتنظيف اختياري وقابل للتراجع إذا أردت العودة إلى الوضع السابق. أغلق خيار التصحيح بعد التثبيت.',
        'إذا جربته على Hisense، شاركنا طراز الجهاز وما عمل معك في قسم البلاغات على GitHub لمساعدة عائلات أخرى.',
      ],
      en: [
        'First check your TV runs Android TV or Google TV: some Hisense TVs run VIDAA, and Afnon does not work on those. Afnon is a home screen built around prayer: offline times for 245 cities, Qibla, adhan, Ramadan and Friday modes and Quran radio, instead of ads.',
        'Afnon is built for any Android TV / Google TV, installs from an Android phone on the same Wi-Fi with no computer, and the cleanup is optional and reversible. Switch debugging off after installing.',
        'If you try it on a Hisense, tell us the model and what worked in GitHub issues — it helps other families.',
      ],
    },
  },

  {
    slug: 'android-tv-launcher', screen: 'home', inNav: false,
    nav: { ar: 'لانشر أندرويد تي في', en: 'Android TV launcher' },
    title: { ar: 'لانشر أندرويد تي في مجاني بدون إعلانات · أفنون', en: 'Free Android TV launcher with no ads · Afnon' },
    description: {
      ar: 'احصل على شاشة رئيسية نظيفة لتلفزيون أندرويد مع لانشر أفنون المجاني ومفتوح المصدر. بدون إعلانات، بدون تسجيل حساب، ومواقيت الصلاة أمامك دائما.',
      en: 'Looking for an Android TV or Google TV launcher with no ads? Afnon is a free, open-source home screen: your favourite apps, prayer times and adhan, Quran radio, no accounts and no tracking. Install from your phone.',
    },
    body: {
      ar: [
        'إذا كنت تبحث عن واجهة سريعة ومرتبة لشاشة التلفزيون، فإن أفنون يقدم لك لانشر أندرويد تي في مجاني بالكامل وخاليا تماما من الإعلانات. صمم التطبيق ليكون بديلا عمليا للواجهة الافتراضية المزدحمة، حيث يضع تطبيقاتك المفضلة في متناول يدك بتصميم هادئ وواضح يسهل التنقل فيه باستخدام جهاز التحكم.',
        'يتميز أفنون بأنه مشروع مفتوح المصدر يحترم خصوصيتك من اللحظة الأولى. لن يطلب منك إنشاء حساب أو تسجيل الدخول أو مشاركة أي بيانات شخصية، ولا توجد أي اشتراكات مدفوعة أو نوافذ منبثقة مزعجة. ومواقيت الصلاة تتحسب على التلفزيون نفسه بدون إنترنت، 245 مدينة في 45 دولة.',
        'إلى جانب التنظيم والبساطة، يضع أفنون مواقيت الصلاة والأذان في قلب الشاشة الرئيسية، لتبقى على اطلاع دائم بأوقات الصلاة في غرفة المعيشة. يمكنك تثبيت التطبيق بسهولة مباشرة من هاتفك خلال دقائق، والبدء فورا في استخدام شاشة تلفزيون أكثر هدوءا وترتيبا.',
      ],
      en: [
        'The stock Android TV home screen is full of ads and recommendations you never asked for. Afnon replaces it with one quiet screen: the next prayer with its countdown, the day times, and your favourite apps right below.',
        'No ads, no accounts, no tracking. Prayer times are calculated on the TV itself, offline, for 245 cities in 45 countries. The adhan plays on time in 16 voices, and Quran radio has 19 stations and reciters.',
        'Install from an Android phone on the same Wi-Fi, no computer and no commands. The installer sets Afnon as home, and cleaning off ads and preloaded apps is optional and reversible.',
        'Works on Android TV and Google TV. Free and open source in Arabic, English and Indonesian.',
      ],
    },
  },
  {
    slug: 'remove-ads-android-tv', screen: 'home', inNav: false,
    nav: { ar: 'إزالة إعلانات التلفزيون', en: 'Remove TV ads' },
    title: { ar: 'إزالة إعلانات تلفزيون أندرويد والشاشة الرئيسية نهائيا · أفنون', en: 'Remove ads from your Android TV home screen · Afnon' },
    description: {
      ar: 'تخلص من الإعلانات والاقتراحات المزعجة على شاشة Android TV وGoogle TV بخطوة واحدة. استبدل الواجهة الافتراضية بلانشر أفنون المجاني ومفتوح المصدر.',
      en: 'Fed up with ads on your Android TV home screen? Afnon replaces it with a quiet screen with no ads, and its installer can turn off ads and preloaded apps. The cleanup is optional and reversible.',
    },
    body: {
      ar: [
        'تعاني معظم شاشات تلفزيون أندرويد من امتلاء الشاشة الرئيسية بإعلانات الأفلام والمسلسلات والاقتراحات التلقائية التي قد لا تناسب جميع أفراد الأسرة. وبسبب قيود النظام، لا توفر الإعدادات الافتراضية طريقة كاملة لإخفاء هذه الإعلانات بشكل نهائي.',
        'الحل الأسهل والأكثر فعالية هو استبدال الشاشة الرئيسية الافتراضية بلانشر نظيف مثل أفنون. بمجرد تثبيته وتفعيله، تختفي تماما اللافتات الترويجية والمحتوى المقترح، وتتحول شاشتك إلى مساحة مرتبة تعرض تطبيقاتك فقط إلى جانب مواقيت الصلاة. ووقت التثبيت يعرض المثبت تنظيفا اختياريا يقفل الإعلانات والتتبع والتطبيقات المثبتة مسبقا، والتنظيف قابل للتراجع ولا يحذف شيئا نهائيا.',
        'تطبيق أفنون مجاني ومفتوح المصدر، ولا يحتوي على أي إعلانات بديلة أو تتبع لبياناتك، كما لا يحتاج إلى تسجيل حساب. يمكنك تثبيته مباشرة من هاتفك دون خطوات معقدة، لتستمتع بشاشة تلفزيون هادئة ومناسبة للبيت والأسرة.',
      ],
      en: [
        'Android TV home-screen ads exist because the stock launcher itself is built for advertising. The real fix is not blocking ad by ad, it is replacing the home screen.',
        'Afnon is a home screen with no ads at all: the next prayer, the day times, and your favourite apps. No accounts, no tracking, and prayer times work offline.',
        'During install, the installer offers an optional cleanup that turns off ads, tracking and preloaded apps. It is reversible at any time and never uninstalls anything.',
        'Install from your phone on the same Wi-Fi, no computer. Free and open source.',
      ],
    },
  },
  {
    slug: 'prayer-times-tv', screen: 'prayer-day', inNav: false,
    nav: { ar: 'مواقيت الصلاة على التلفزيون', en: 'Prayer times on TV' },
    title: { ar: 'تطبيق مواقيت الصلاة والأذان لتلفزيون أندرويد · أفنون', en: 'Prayer times and adhan app for Android TV · Afnon' },
    description: {
      ar: 'حول شاشة التلفزيون إلى ساعة مواقيت صلاة وأذان يومية مع تطبيق أفنون. مجاني، مفتوح المصدر، بدون إعلانات أو حسابات، ويعمل كشاشة رئيسية أنيقة.',
      en: 'Want prayer times and adhan on your Android TV? Afnon builds the home screen around prayer: next prayer countdown, adhan in 16 voices, Qibla, reminders, Ramadan and Friday modes, offline with no ads.',
    },
    body: {
      ar: [
        'مع تطبيق أفنون، تتحول شاشة تلفزيون أندرويد إلى لوحة واضحة وأنيقة تعرض مواقيت الصلاة والأذان طوال اليوم. بدلا من البحث عن تطبيق منفصل وفتحه في كل مرة، يدمج أفنون أوقات الصلاة مباشرة في الشاشة الرئيسية للتلفزيون لتكون واضحة لجميع أفراد الأسرة في كل وقت.',
        'صمم التطبيق ليوفر تجربة هادئة وخالية من المشتتات. فهو خال تماما من الإعلانات والاقتراحات المزعجة، ويعرض الوقت المتبقي للصلاة القادمة بخط واضح وتصميم مريح للعين، مع إمكانية الوصول السريع إلى بقية تطبيقات التلفزيون بضغطة زر. المواقيت تتحسب على التلفزيون نفسه بدون إنترنت، 245 مدينة في 45 دولة، والأذان بـ 16 صوتا مع أذان خاص للفجر، واتجاه القبلة، وتنبيه قبل كل صلاة.',
        'أفنون تطبيق مجاني بالكامل ومفتوح المصدر، ولا يطلب منك إنشاء أي حساب أو إدخال بيانات شخصية. يمكنك تثبيته بسهولة من خلال هاتفك وضبط مدينتك في ثوان، ليعمل مباشرة كشاشة رئيسية منظمة تذكرك بمواقيت الصلاة يوميا. وفي رمضان يعرض العد التنازلي للإفطار والسحور، ويوم الجمعة صلاة الجمعة وتذكير سورة الكهف.',
      ],
      en: [
        'Instead of everyone checking a phone, let the TV screen say when the next prayer is and how long is left, in large type readable across the room.',
        'Times are calculated on the TV itself, offline, for 245 cities in 45 countries, with calculation method, Asr school and Hijri offset. The adhan plays by itself in 16 voices with a separate Fajr adhan, plus reminders and Qibla from your seat.',
        'In Ramadan: iftar and suhoor countdowns. On Fridays: Jumuah and a Surat Al-Kahf reminder. Between prayers: Quran radio with 19 stations and reciters.',
        'Install from an Android phone on the same Wi-Fi, no computer. Free and open source, no accounts, no ads.',
      ],
    },
  },
  {
    slug: 'install-from-phone', screen: 'home', inNav: false,
    nav: { ar: 'التثبيت من الهاتف', en: 'Install from phone' },
    title: { ar: 'تثبيت تطبيق على تلفزيون أندرويد من الهاتف بدون كمبيوتر · أفنون', en: 'Install an app on Android TV from your phone, no computer · Afnon' },
    description: {
      ar: 'تعلم أسهل طريقة لتثبيت تطبيقات APK على تلفزيون أندرويد مباشرة من هاتفك دون الحاجة لكمبيوتر أو فلاشة. خطوات بسيطة لتثبيت لانشر أفنون في دقائق.',
      en: 'How to install Afnon on Android TV or Google TV from your phone, no computer and no USB stick: get the installer, same Wi-Fi, prepare the TV, connect, install. Simple steps, cleanup optional.',
    },
    body: {
      ar: [
        'لم تعد بحاجة إلى جهاز كمبيوتر أو ذاكرة خارجية لتثبيت التطبيقات غير الموجودة في متجر التلفزيون. يمكنك إرسال وتثبيت ملفات التطبيقات على تلفزيون أندرويد مباشرة من هاتفك عبر شبكة الواي فاي نفسها خلال دقائق معدودة.',
        'تعتمد هذه الطريقة على ربط الهاتف والتلفزيون بشبكة واحدة، ثم إرسال ملف التطبيق وتثبيته بخطوات واضحة ومباشرة. وقد صممنا طريقة تثبيت تطبيق أفنون لتكون سهلة وسريعة من الهاتف: نزل المثبت على هاتف أندرويد، وفعل وضع المطور والتصحيح على التلفزيون، وسيجد المثبت التلفزيون على الشبكة أو تكتب كود الربط الظاهر على الشاشة، ثم يثبت أحدث نسخة ويضبط أفنون شاشة رئيسية.',
        'بعد إتمام التثبيت، اختر مدينتك وتطبيقاتك المفضلة، وأغلق التصحيح من إعدادات التلفزيون. التنظيف من الإعلانات اختياري وقابل للتراجع. وإذا كان عندك آيفون فقط، فالمثبت يحتاج هاتف أندرويد مرة واحدة للتثبيت، وبعدها يعمل التلفزيون وحده.',
      ],
      en: [
        'No computer, no USB stick, no commands. You need an Android TV or Google TV, an Android phone, and both on the same Wi-Fi.',
        'Steps: get the Afnon installer on your phone from the link above. Open it and follow the screens. Prepare the TV by enabling developer options and debugging, then the installer finds the TV on your network or you type the pairing code shown on screen.',
        'Once connected, the installer downloads the latest version, installs it and sets Afnon as home. Pick your city and favourite apps. Ad cleanup is optional and reversible, and switch debugging off when done.',
        'Only an iPhone? The installer needs an Android phone once for setup, then the TV runs on its own. Free and open source.',
      ],
    },
  },

  {
    slug: 'privacy', screen: 'home', inNav: false,
    nav: { ar: 'الخصوصية', en: 'Privacy' },
    title: { ar: 'سياسة الخصوصية · أفنون', en: 'Privacy policy · Afnon' },
    description: {
      ar: 'أفنون لا يجمع بياناتك ولا يتتبعك: لا حسابات، لا إعلانات، لا تحليلات. تتحسب مواقيت الصلاة على التلفزيون نفسه، وتبقى إعداداتك على جهازك.',
      en: 'Afnon collects no data and does not track you: no accounts, no ads, no analytics. Prayer times are calculated on the TV itself and your settings stay on your device.',
    },
    body: {
      ar: [
        'أفنون لا يجمع أي بيانات شخصية؛ لا حسابات، لا إعلانات، لا تحليلات، ولا تتبع.',
        'تتحسب مواقيت الصلاة والقبلة على التلفزيون نفسه دون إنترنت، وتبقى إعداداتك مثل المدينة والتطبيقات المفضلة على جهازك.',
        'يستخدم الإنترنت في أمرين فقط وأنت من يشغلهما: إذاعة القرآن الكريم إذا قمت بتشغيلها، وفحص التحديثات إذا طلبته بنفسك. كما يحمل المثبت أحدث نسخة من GitHub وقت التثبيت.',
        'هذا الموقع عبارة عن معاينة ثابتة، وتحفظ إعدادات المعاينة في متصفحك فقط. أفنون مجاني ومفتوح المصدر، ويمكن لأي شخص مراجعة الكود على GitHub.',
      ],
      en: [
        'Afnon collects no personal data. No accounts, no ads, no analytics, no tracking.',
        'Prayer times and Qibla are calculated on the TV itself, offline. Your settings, such as city and favourite apps, stay on your device.',
        'The internet is used only for things you start: Quran radio if you play it, and an update check if you ask for one. The installer downloads the latest release from GitHub during setup.',
        'This site is a static preview, and preview settings stay in your browser only. Afnon is free and open source, and anyone can review the code on GitHub.',
      ],
    },
  },

];

export const BASE = import.meta.env.BASE_URL.replace(/\/?$/, '/');
/** Site-relative URL of a page in a language: Arabic at the root, English under /en/. */
export const href = (slug: string, lang: Lang) => BASE + (lang === 'en' ? 'en/' : '') + (slug ? slug + '/' : '');
export const pageOf = (slug: string) => PAGES.find((p) => p.slug === slug)!;
