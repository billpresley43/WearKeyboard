# Building WearKeyboard

Requirements: Linux, Bash, JDK 17, Android SDK platforms 28 and 35, Android SDK Build Tools 35.0.0, and zip. The release uses Build Tools 36.0.0 for signing.

From the extracted release directory, set SDK to your own Android SDK path and run:

```bash
set -euo pipefail
SDK="${ANDROID_HOME:-$HOME/Android/Sdk}"
TOOLS="$SDK/build-tools/35.0.0"
API28="$SDK/platforms/android-28/android.jar"
API35="$SDK/platforms/android-35/android.jar"
SRC="$PWD/source"
OUT=$(mktemp -d "$PWD/build-XXXXXX")
mkdir -p "$OUT"/{classes,dex,gen}
"$TOOLS/aapt2" compile --dir "$SRC/res" -o "$OUT/resources.zip"
"$TOOLS/aapt2" link -I "$API35" --manifest "$SRC/AndroidManifest.xml" --java "$OUT/gen" -o "$OUT/base.apk" "$OUT/resources.zip"
mapfile -d '' SOURCES < <(find "$SRC/src" "$OUT/gen" -type f -name '*.java' -print0)
javac -encoding UTF-8 -source 8 -target 8 -bootclasspath "$API28" -classpath "$API28" -d "$OUT/classes" "${SOURCES[@]}"
jar cf "$OUT/classes.jar" -C "$OUT/classes" .
"$TOOLS/d8" --min-api 28 --lib "$API28" --output "$OUT/dex" "$OUT/classes.jar"
cp "$OUT/base.apk" "$OUT/unaligned.apk"
zip -q -j "$OUT/unaligned.apk" "$OUT/dex/classes.dex"
"$TOOLS/zipalign" 4 "$OUT/unaligned.apk" "$OUT/WearKeyboard-unsigned.apk"
"$TOOLS/zipalign" -c 4 "$OUT/WearKeyboard-unsigned.apk"
echo "Unsigned APK: $OUT/WearKeyboard-unsigned.apk"
```

The Java source is compiled against API 28, resources linked against API 35, with target API 33.

Sign independent builds using your own Android signing key and `apksigner`. The supplied release APK is the signed artifact used in validation. Independent builds are not guaranteed to be byte-identical, and an APK signed with a different key cannot normally update the existing installation. The maintainer's private signing key is not distributed.
