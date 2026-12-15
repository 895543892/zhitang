#!/usr/bin/env bash
# Install the NDK / CMake / platform packages that match Common/build.gradle.
# TARGETSDK may live in the root build.gradle (rootProject.ext.TARGETSDK).
set -euo pipefail
cd "${1:-$(dirname "$0")/../..}"
ndk=$(sed -n "s/^ *ndkver *= *'\(.*\)'.*/\1/p" Common/build.gradle | head -n1)
cmake=$(sed -n "s/^ *CMAKEVERSION *= *'\(.*\)'.*/\1/p" Common/build.gradle | head -n1)
sdk=$(sed -n 's/^ *TARGETSDK *= *\([0-9][0-9]*\).*/\1/p' Common/build.gradle | head -n1)
if test -z "$sdk"; then
  sdk=$(sed -n 's/^ *TARGETSDK *= *\([0-9][0-9]*\).*/\1/p' build.gradle | head -n1)
fi
if test -z "$ndk" || test -z "$cmake" || test -z "$sdk"; then
  echo "install-sdk: failed to parse ndk='$ndk' cmake='$cmake' sdk='$sdk'" >&2
  exit 1
fi
if test -z "${ANDROID_HOME:-}${ANDROID_SDK_ROOT:-}"; then
  echo "install-sdk: ANDROID_HOME / ANDROID_SDK_ROOT is unset" >&2
  exit 1
fi
ANDROID_HOME="${ANDROID_HOME:-$ANDROID_SDK_ROOT}"
sdkmanager="$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager"
if test ! -x "$sdkmanager"; then
  echo "install-sdk: sdkmanager not found at $sdkmanager" >&2
  exit 1
fi
echo "install-sdk: ndk=$ndk cmake=$cmake platforms;android-$sdk"
"$sdkmanager" --licenses <<< "$(printf 'y\n%.0s' {1..100})" > /dev/null
"$sdkmanager" "ndk;$ndk" "cmake;$cmake" "platforms;android-$sdk" 'build-tools;36.0.0'
