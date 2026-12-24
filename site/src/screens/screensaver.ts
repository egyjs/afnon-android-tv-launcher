// Screensaver (AfnonDream): clock, Hijri date, next prayer and the time left; or the Quran's verses, with one line
// of the same under them (Settings → Display → Screensaver).
import tokens from '../../../afnon-mihrab/tokens.json';
import type { Ctx, Model } from '../lib/ctx';
import { clock, duration, secondsUntil, weekday } from '../lib/prayer';
import { prayerNames } from './home';

const UNIT = { ms: 1, s: 1000, min: 60000 } as const;
const ms = (v: string) => { const m = /^([\d.]+)(ms|s|min)$/.exec(v)!; return Number(m[1]) * UNIT[m[2] as keyof typeof UNIT]; };
/** motion.screensaver-drift-interval: the group moves this often. */
export const DRIFT_MS = ms(tokens.motion['screensaver-drift-interval'].$value);

/** tokens.json's verse: the sizes a verse steps down through, and its reading time (AfnonDream). */
const v = tokens.verse;
export const VERSE = {
  arabic: v['arabic-sizes'].$value, english: v['english-sizes'].$value,
  start: ms(v['read-start'].$value), arabicWord: ms(v['read-arabic-word'].$value),
  englishWord: ms(v['read-english-word'].$value), min: ms(v['read-min'].$value), max: ms(v['read-max'].$value),
};

export function screensaverModel(c: Ctx): Model {
  const { t, day, now, h24 } = c;
  const secs = secondsUntil(day.nextTime, now);
  const prayer = prayerNames(c)[day.nextIndex] + ' ' + clock(t, day.nextTime, h24);
  const inTime = t.inMinutes(Math.ceil(secs / 60), t.d(duration(Math.ceil(secs / 60) * 60, false)));
  return {
    html: {
      // AfnonDream's footer under a verse: "7:24 PM · Fajr 5:57 AM, in 10:33".
      footer: `${clock(t, now, h24)}${t.sep()}${prayer}${t.ar ? ' ' : ', '}${inTime}`,
      clock: clock(t, now, h24, 0.35),
      // The Hijri day's weekday, which turns at Maghrib with its date (Screen.weekday).
      date: t.d(`${weekday(t, day)}${t.sep()}${day.hijri.day} ${t.list('hijriMonths')[day.hijri.month]}`),
      next: prayer,
      left: t.inMinutes(Math.ceil(secs / 60), t.d(duration(secs, false))),
    },
  };
}
