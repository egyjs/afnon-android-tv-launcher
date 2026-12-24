#!/usr/bin/env bash
# Downloads Saheeh International's English translation of the Quran into app/src/main/assets/quran/, for the
# screensaver's verses in English. It comes from https://tanzil.net/trans/, whose terms allow it "for non-commercial
# purposes only", so it is not committed to this repo. Without it the verses show in Arabic only.
set -e
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
DEST="$ROOT/app/src/main/assets/quran/en.sahih.txt"
[ -s "$DEST" ] && { echo "The translation is in $DEST"; exit 0; }
mkdir -p "$(dirname "$DEST")"
TMP="$DEST.part"
# A download cut short must not stay in assets, where the build would pack it.
trap 'rm -f "$TMP"' EXIT
curl -fsSL -o "$TMP" "https://tanzil.net/trans/en.sahih"
# Every ayah on its own line (surah|ayah|text), as quran-simple.txt has them, or it would show beside the wrong verse.
if [ "$(grep -c '^[0-9]*|[0-9]*|' "$TMP")" != 6236 ] \
  || ! diff -q <(cut -d'|' -f1,2 "$TMP" | grep '^[0-9]*|[0-9]*$') \
               <(cut -d'|' -f1,2 "$ROOT/app/src/main/assets/quran/quran-simple.txt" | grep '^[0-9]*|[0-9]*$') >/dev/null; then
  rm -f "$TMP"
  echo "tanzil.net sent something other than the 6236 verses; nothing saved." >&2
  exit 1
fi
mv "$TMP" "$DEST"
echo "The translation is in $DEST"
