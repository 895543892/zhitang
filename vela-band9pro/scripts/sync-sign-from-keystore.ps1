# Export PEM cert/key for aiot-toolkit from the same Android keystore used to sign the APK.
# Interconnect requires APK + RPK package name AND signing fingerprint to match.
#
# Usage (from repo root or this folder):
#   powershell -File vela-band9pro/scripts/sync-sign-from-keystore.ps1
#
# Reads Common/../local.properties (thekeyfile / thepassword / thekeyalias / thekeypassword).
# Falls back to Common/everyone.keystore with prompts if props are missing.

$ErrorActionPreference = "Stop"
$root = Resolve-Path (Join-Path $PSScriptRoot "..\..")
$localProps = Join-Path $root "local.properties"
$outDir = Join-Path $root "vela-band9pro\sign\debug"
New-Item -ItemType Directory -Force -Path $outDir | Out-Null

function Read-Prop([string]$name) {
    if (-not (Test-Path $localProps)) { return "" }
    $line = Get-Content $localProps | Where-Object { $_ -match "^$name=" } | Select-Object -First 1
    if (-not $line) { return "" }
    return ($line -replace "^$name=", "").Trim()
}

$keyfile = Read-Prop "thekeyfile"
$password = Read-Prop "thepassword"
$alias = Read-Prop "thekeyalias"
$keypassword = Read-Prop "thekeypassword"

if ([string]::IsNullOrWhiteSpace($keyfile)) { $keyfile = "everyone.keystore" }
$store = Join-Path $root "Common\$keyfile"
if (-not (Test-Path $store)) { $store = Join-Path $root $keyfile }
if (-not (Test-Path $store)) { throw "Keystore not found: $keyfile" }
if ([string]::IsNullOrWhiteSpace($alias)) { $alias = "thealias" }
if ([string]::IsNullOrWhiteSpace($password) -or [string]::IsNullOrWhiteSpace($keypassword)) {
    throw "Set thepassword / thekeypassword in local.properties"
}

$openssl = @(
    "openssl",
    "C:\Program Files\Git\usr\bin\openssl.exe",
    "C:\Program Files (x86)\Git\usr\bin\openssl.exe"
) | Where-Object { Get-Command $_ -ErrorAction SilentlyContinue } | Select-Object -First 1
if (-not $openssl) { $openssl = "C:\Program Files\Git\usr\bin\openssl.exe" }
if (-not (Get-Command $openssl -ErrorAction SilentlyContinue) -and -not (Test-Path $openssl)) {
    throw "openssl not found (install Git for Windows)"
}

$p12 = Join-Path $env:TEMP "zhitang-rpk-sign.p12"
Remove-Item $p12 -Force -ErrorAction SilentlyContinue
& keytool -importkeystore `
    -srckeystore $store -srcstorepass $password -srcalias $alias -srckeypass $keypassword `
    -destkeystore $p12 -deststoretype PKCS12 -deststorepass exportpass -destkeypass exportpass `
    -noprompt 2>&1 | Out-Null

$privRaw = Join-Path $outDir "private.raw.pem"
$certRaw = Join-Path $outDir "certificate.raw.pem"
& $openssl pkcs12 -in $p12 -passin pass:exportpass -nodes -nocerts -out $privRaw
& $openssl pkcs12 -in $p12 -passin pass:exportpass -nokeys -clcerts -out $certRaw
& $openssl pkey -in $privRaw -out (Join-Path $outDir "private.pem")
& $openssl x509 -in $certRaw -out (Join-Path $outDir "certificate.pem")
Remove-Item $privRaw, $certRaw, $p12 -Force -ErrorAction SilentlyContinue

Write-Host "Wrote PEM to $outDir"
& $openssl x509 -in (Join-Path $outDir "certificate.pem") -noout -subject -fingerprint -sha256
Write-Host "Rebuild RPK: cd vela-band9pro; npm run build"
