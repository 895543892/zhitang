#!/usr/bin/env bash
# Generate Common/everyone.keystore for local release-shaped builds (CI / Linux).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="$ROOT/Common/everyone.keystore"
if [[ -f "$OUT" ]]; then
  echo "Already exists: $OUT"
  exit 0
fi
keytool -genkeypair -v -keystore "$OUT" -alias thealias -keyalg RSA -keysize 2048 -validity 10000 \
  -storepass IDontKnow -keypass IDontKnow \
  -dname 'CN=Zhitang Dev, OU=Dev, O=zkcarl, L=Local, ST=Local, C=CN'
echo "Created $OUT"
