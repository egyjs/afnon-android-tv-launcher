// Home's live content, from MainActivity.renderMinute and Screen.renderCountdown.
import tokens from '../../../afnon-mihrab/tokens.json';
import type { Ctx, Model } from '../lib/ctx';
import { DHUHR, FAJR, MAGHRIB, clock, duration, gregorian, hijri, secondsUntil } from '../lib/prayer';

const MIN = { ms: 1 / 60000, s: 1 / 60, min: 1 } as const;
const parseMin = (v: string) => { const m = /^([\d.]+)(ms|s|min)$/.exec(v)!; return Number(m[1]) * MIN[m[2] as keyof typeof MIN]; };
/** timing.approach: the arch turns gold-200 inside these last minutes. */
export const APPROACH_MIN = parseMin(tokens.timing.approach.$value);

export function prayerNames(c: Ctx) {
  const names = [...c.t.list('prayerNames')];
  if (c.day.friday) names[DHUHR] = c.t.s('jumuah');
  return names;
}

/** Text.ramadanIn: one and two in words, 3-10 أيام, 11 and up يومًا. */
function ramadanIn(t: Ctx['t'], days: number) {
  if (!t.ar) return days === 1 ? 'Ramadan tomorrow' : t.d(`Ramadan in ${days} days`);
  if (days === 1) return 'رمضان غدًا';
  if (days === 2) return 'رمضان بعد يومين';
  return t.d(`رمضان بعد ${days}${days <= 10 ? ' أيام' : ' يومًا'}`);
}

/** The arch's second line, all that the day brings side by side (MainActivity.dayNote). */
function dayNote(c: Ctx) {
  const { t, day, now, h24 } = c;
  const notes: string[] = [];
  if (day.daysToRamadan > 0) notes.push(ramadanIn(t, day.daysToRamadan));
  if (day.ramadan) {
    // At night, tonight's suhoor; by day tomorrow's, and none on the last day.
    const fasting = now >= day.times[FAJR] && now < day.times[MAGHRIB];
    const until = clock(t, day.suhoorEnd, h24);
    if (!fasting) notes.push(t.d((t.ar ? 'السحور حتى ' : 'Suhoor ends ') + until));
    else if (day.ramadanTomorrow) notes.push(t.d((t.ar ? 'سحور الغد حتى ' : "Tomorrow's suhoor ends ") + until));
  }
  if (day.kahf) notes.unshift(t.s(notes.length ? 'kahfShort' : 'kahf'));
  return notes.join(t.sep());
}

/** Arch label, name, countdown and sub lines (Home), with the approaching state. */
export function archModel(c: Ctx) {
  const { t, day, now, h24 } = c;
  const names = prayerNames(c);
  const nextTime = clock(t, day.nextTime, h24);
  let label = t.s('nextPrayer'), name = names[day.nextIndex];
  let sub = t.s('adhanAt') + ' ' + nextTime + t.sep() + day.city[t.lang];
  const sub2 = dayNote(c);
  if (day.friday && day.nextIndex === DHUHR) label = t.s('jumuahLabel');
  if (day.ramadan && day.nextIndex === MAGHRIB) {
    label = t.s('iftarIn');
    name = t.s('iftar');
    sub = t.list('prayerNames')[MAGHRIB] + ' ' + nextTime + t.sep() + day.city[t.lang];
  }
  const left = secondsUntil(day.nextTime, now);
  return {
    left,
    html: { archLabel: label, archName: name, archCount: t.d(duration(left, true)), archSub: t.d(sub), archSub2: t.d(sub2) },
    attr: { arch: { 'data-state': left <= APPROACH_MIN * 60 ? 'approaching' : 'rest' }, archCount: { 'data-long': String(left >= 3600) } },
  };
}

/** The six prayer cells: now (plaster), next (gold ring), past (dim), coming. */
export function cellsHtml(c: Ctx) {
  const { t, day, now, h24 } = c;
  const names = prayerNames(c);
  return day.times.map((time, i) => {
    let tag = i === day.nowIndex ? t.s('nowTag') : i === day.nextIndex ? t.s('nextTag') : '';
    // After Isha the Fajr shown is tomorrow's.
    if (i === FAJR && (time > day.times[MAGHRIB] ? day.ramadanTomorrow : day.ramadanDay)) tag = t.s('suhoorTag');
    if (day.ramadanDay && i === MAGHRIB) tag = t.s('iftarTag');
    const state = i === day.nowIndex ? 'now' : i === day.nextIndex ? 'next' : time <= now ? 'past' : 'up';
    return `<div class="cell" data-state="${state}"><span class="tag caps">${tag}</span><span class="name">${names[i]}</span><span class="time num">${clock(t, time, h24, 0.55)}</span></div>`;
  }).join('');
}

export function homeModel(c: Ctx): Model {
  const { t, day, now, h24 } = c;
  const arch = archModel(c);
  const minutes = Math.ceil(arch.left / 60);
  const names = prayerNames(c);
  return {
    html: {
      clock: clock(t, now, h24, 0.4),
      gdate: gregorian(t, now),
      hdate: hijri(t, day) + t.sep() + day.city[t.lang],
      ...arch.html,
      cells: cellsHtml(c),
      cardTitle: t.apTitle(names[day.nextIndex], minutes, duration(arch.left, false)),
      cardSub: t.apSub(clock(t, day.nextTime, h24)),
    },
    attr: { ...arch.attr, card: { 'data-for': String(day.nextTime.getTime()), 'data-left': String(arch.left) } },
  };
}
