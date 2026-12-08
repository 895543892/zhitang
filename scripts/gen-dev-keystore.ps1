# Generate Common/everyone.keystore for local release-shaped builds.
$ErrorActionPreference = 'Stop'
$out = Join-Path $PSScriptRoot '..\Common\everyone.keystore'
if (Test-Path $out) {
    Write-Host "Already exists: $out"
    exit 0
}
keytool -genkeypair -v -keystore $out -alias thealias -keyalg RSA -keysize 2048 -validity 10000 `
  -storepass IDontKnow -keypass IDontKnow `
  -dname 'CN=Zhitang Dev, OU=Dev, O=zkcarl, L=Local, ST=Local, C=CN'
Write-Host "Created $out"
