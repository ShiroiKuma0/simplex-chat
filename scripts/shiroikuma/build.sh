#!/usr/bin/env bash
# Build, sign and stage the 白い熊 SimpleX APK (flavor foss, arm64-v8a only).
#
#   scripts/shiroikuma/build.sh
#
# Version name : <android.version_name>+<BUILD_NUMBER padded to 3>
# Version code : FORK_VERSION_CODE
# Both come from apps/multiplatform/shiroikuma.properties (the values of THIS build)
# and are raised by one after a successful build; commit them with the next commit.
# The signing password is read from the gitignored keystore.properties at the
# repository root (storeFile, keyAlias, storePassword). Output:
#   ~/tmp/shiroikuma-simplex_<version>_arm64-v8a.apk   (never overwritten)
set -euo pipefail

ROOT=$(git -C "$(dirname "$0")" rev-parse --show-toplevel)
MP=$ROOT/apps/multiplatform
NUMBERS=$MP/shiroikuma.properties
KEYS=$ROOT/keystore.properties
GP=$MP/gradle.properties

prop() { sed -n "s/^$2=//p" "$1" | head -n1; }

[ -f "$KEYS" ] || { echo "missing $KEYS (storeFile, keyAlias, storePassword)" >&2; exit 1; }
STORE_FILE=$(prop "$KEYS" storeFile)
KEY_ALIAS=$(prop "$KEYS" keyAlias)
[ -f "$STORE_FILE" ] && [ -n "$KEY_ALIAS" ] || { echo "keystore.properties incomplete" >&2; exit 1; }

BUILD_NUMBER=$(prop "$NUMBERS" BUILD_NUMBER)
CODE=$(prop "$NUMBERS" FORK_VERSION_CODE)
UPSTREAM_NAME=$(prop "$GP" android.version_name)
VERSION=$(printf '%s+%03d' "$UPSTREAM_NAME" "$((10#$BUILD_NUMBER))")
OUT=$HOME/tmp/shiroikuma-simplex_${VERSION}_arm64-v8a.apk
[ ! -e "$OUT" ] || { echo "refusing: $OUT already exists" >&2; exit 1; }

BASE_TAG=$(git -C "$ROOT" describe --tags --abbrev=0 --match 'v[0-9]*' --exclude '*armv7a*' HEAD)
echo ">>> building $VERSION (code $CODE) on $BASE_TAG"

WORK=$(mktemp -d)
cleanup() { git -C "$ROOT" checkout -q -- apps/multiplatform/gradle.properties; rm -rf "$WORK"; }
trap cleanup EXIT

# JDK 21, and no daemon born under another JDK.
pkill -f '[G]radleDaemon' || true; sleep 1
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH
export ANDROID_HOME=$HOME/android-sdk ANDROID_SDK_ROOT=$HOME/android-sdk
BT=$ANDROID_HOME/build-tools/35.0.0

# Heap 6g before the first gradlew; version injected — both reverted by the trap.
sed -i -E 's/-Xmx[0-9]+[mg]/-Xmx6g/' "$GP"
sed -i "s/^android.version_name=.*/android.version_name=$VERSION/" "$GP"
sed -i "s/^android.version_code=.*/android.version_code=$CODE/" "$GP"

# Haskell core lifted from upstream's release APK (cached per tag).
CACHE=${XDG_CACHE_HOME:-$HOME/.cache}/shiroikuma-simplex/$BASE_TAG
mkdir -p "$CACHE"
if [ ! -s "$CACHE/simplex.apk" ]; then
  curl -fL -o "$CACHE/simplex.apk.part" \
    "https://github.com/simplex-chat/simplex-chat/releases/download/$BASE_TAG/simplex.apk"
  mv "$CACHE/simplex.apk.part" "$CACHE/simplex.apk"
fi
unzip -q -o "$CACHE/simplex.apk" 'lib/arm64-v8a/*' -d "$WORK"
LIBS=$MP/common/src/commonMain/cpp/android/libs/arm64-v8a
mkdir -p "$LIBS"
cp "$WORK"/lib/arm64-v8a/lib{simplex,support}.so "$LIBS"/

printf 'abi_filter=arm64-v8a\ncompression.level=9\nenable_debuggable=false\n' > "$MP/local.properties"

(cd "$MP" && ./gradlew clean)
rm -rf "$MP/android/build" "$MP/common/build" "$MP/android/.cxx"
(cd "$MP" && ./gradlew --stacktrace :android:assembleFossRelease)

REL=$MP/android/build/outputs/apk/foss/release
grep -q "\"versionName\": \"$VERSION\"" "$REL/output-metadata.json" \
  && grep -q "\"versionCode\": $CODE" "$REL/output-metadata.json" \
  || { echo "baked version is not $VERSION / $CODE" >&2; cat "$REL/output-metadata.json" >&2; exit 1; }

"$BT/zipalign" -p -f 4 "$REL/android-foss-arm64-v8a-release-unsigned.apk" "$WORK/aligned.apk"
SK_KS_PASS=$(prop "$KEYS" storePassword) "$BT/apksigner" sign --ks "$STORE_FILE" \
  --ks-key-alias "$KEY_ALIAS" --ks-pass env:SK_KS_PASS --out "$WORK/signed.apk" "$WORK/aligned.apk"
"$BT/apksigner" verify "$WORK/signed.apk"

mkdir -p "$HOME/tmp"
[ ! -e "$OUT" ] || { echo "refusing: $OUT appeared meanwhile" >&2; exit 1; }
cp "$WORK/signed.apk" "$OUT"

sed -i "s/^BUILD_NUMBER=.*/BUILD_NUMBER=$((10#$BUILD_NUMBER + 1))/" "$NUMBERS"
sed -i "s/^FORK_VERSION_CODE=.*/FORK_VERSION_CODE=$((CODE + 1))/" "$NUMBERS"
echo ">>> $OUT"
