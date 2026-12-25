#!/usr/bin/env bash
# Usage: tools/test-saver-call.sh  — the call to prayer while Afnon's screensaver shows, on a real TV, in a minute.
# The TV must stay on as the screensaver closes, past its idle time, and the call screen must open. Leave the remote alone.
. "$(dirname "$0")/env.sh"
awake() { adb shell dumpsys power | tr -d '\r' | sed -n 's/^ *mWakefulness=//p' | head -1; }
front() { adb shell dumpsys window | tr -d '\r' | grep -m1 mCurrentFocus; }
fail() { echo "FAIL: $1"; exit 1; }

idle=$(adb shell settings get system screen_off_timeout | tr -d '\r')
restore() {
  [ "$idle" = null ] && adb shell settings delete system screen_off_timeout >/dev/null \
    || adb shell settings put system screen_off_timeout "$idle"
  adb shell "input keyevent WAKEUP; input keyevent HOME"
}
[ "$(adb shell settings get secure screensaver_components | tr -d '\r')" = tv.afnon.home/.AfnonDream ] \
  || fail "Afnon isn't the screensaver (README, Install)"
trap restore EXIT

adb shell "input keyevent WAKEUP; input keyevent HOME; settings put system screen_off_timeout 15000"
adb shell am start -n tv.afnon.home/.MainActivity --es test saver >/dev/null 2>&1   # the "prayer" is 40 s from now
sleep 32
[ "$(awake)" = Dreaming ] || fail "the screensaver didn't start ($(awake))"
sleep 11
[ "$(awake)" = Awake ] || fail "the TV went to sleep as the screensaver closed ($(awake))"
sleep 8
case "$(front)" in *NowActivity*) ;; *) fail "the call screen didn't open: $(front)" ;; esac
echo "PASS: the TV stayed on and the call opened"
