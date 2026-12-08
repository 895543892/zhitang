#requires -Version 5.1
<#
.SYNOPSIS
  在电脑上启动知糖可视化预览：模拟器 + 调试包 + 本机授权 + 打开主界面。

.EXAMPLE
  powershell -File tools\desktop-preview\Start-ZhitangPreview.ps1
  powershell -File tools\desktop-preview\Start-ZhitangPreview.ps1 -Capture
#>
param(
    [switch]$Capture,
    [switch]$Rebuild,
    [switch]$NoLaunch
)

$ErrorActionPreference = 'Stop'
$Repo = (Resolve-Path (Join-Path $PSScriptRoot '..\..')).Path
$Sdk = if ($env:ANDROID_HOME) { $env:ANDROID_HOME } elseif ($env:ANDROID_SDK_ROOT) { $env:ANDROID_SDK_ROOT } else { 'C:\Android\Sdk' }
$Adb = Join-Path $Sdk 'platform-tools\adb.exe'
$Emulator = Join-Path $Sdk 'emulator\emulator.exe'
$Avd = 'zhitang_phone'
$Package = 'com.zkcarl.zhitang.debug'
$Activity = 'com.zkcarl.zhitang.MainActivity'
$OutDir = Join-Path $Repo '.local\desktop-preview'
$Secret = [Text.Encoding]::UTF8.GetBytes('zhitang-prod-hmac-v1-8KeEIw9-hrmmRVV-ebyw5m44KFQCGlv1ERDEM708bXs')

function Invoke-Adb {
    param([Parameter(ValueFromRemainingArguments = $true)][string[]]$AdbArgs)
    & $Adb @AdbArgs
    if ($LASTEXITCODE -ne 0) { throw "adb $($AdbArgs -join ' ') failed: $LASTEXITCODE" }
}

function Get-EmulatorSerial {
    $lines = & $Adb devices | Select-Object -Skip 1
    foreach ($line in $lines) {
        if ($line -match '^(emulator-\d+)\s+device') { return $Matches[1] }
    }
    return $null
}

function Wait-Boot([string]$Serial) {
    Invoke-Adb -s $Serial wait-for-device | Out-Null
    $deadline = (Get-Date).AddMinutes(4)
    do {
        $booted = (& $Adb -s $Serial shell getprop sys.boot_completed).Trim()
        if ($booted -eq '1') { return }
        Start-Sleep -Seconds 2
    } while ((Get-Date) -lt $deadline)
    throw '模拟器启动超时'
}

function ConvertTo-Base64Url([byte[]]$Bytes) {
    [Convert]::ToBase64String($Bytes).TrimEnd('=').Replace('+', '-').Replace('/', '_')
}

function New-LicenseKey([string]$DeviceId) {
    $now = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()
    $payload = '{"d":"' + $DeviceId + '","p":"pro","e":0,"i":' + $now + '}'
    $payloadBytes = [Text.Encoding]::UTF8.GetBytes($payload)
    $hmac = [System.Security.Cryptography.HMACSHA256]::new($Secret)
    $sig = $hmac.ComputeHash($payloadBytes)
    return 'ZT1.' + (ConvertTo-Base64Url $payloadBytes) + '.' + (ConvertTo-Base64Url $sig)
}

function Find-DebugApk {
    $dir = Join-Path $Repo 'Common\build\outputs\apk\mobile\debug'
    if (-not (Test-Path $dir)) { return $null }
    Get-ChildItem $dir -Filter '*.apk' | Sort-Object LastWriteTime -Descending | Select-Object -First 1
}

function Set-ChineseLocale([string]$Device) {
    & $Adb -s $Device shell settings put system system_locales zh-CN | Out-Null
    & $Adb -s $Device shell settings put global window_animation_scale 0 | Out-Null
    & $Adb -s $Device shell settings put global transition_animation_scale 0 | Out-Null
    & $Adb -s $Device shell settings put global animator_duration_scale 0 | Out-Null
}

function Get-UiDump([string]$Device) {
    $local = Join-Path $OutDir 'ui.xml'
    $deadline = (Get-Date).AddSeconds(12)
    do {
        if (Test-Path $local) { Remove-Item $local -Force }
        $prev = $ErrorActionPreference
        $ErrorActionPreference = 'Continue'
        $dump = & $Adb -s $Device shell uiautomator dump /sdcard/zhitang-ui.xml 2>&1 | Out-String
        $ErrorActionPreference = $prev
        if ($dump -match 'dumped') {
            & $Adb -s $Device pull /sdcard/zhitang-ui.xml $local | Out-Null
            if ((Test-Path $local) -and (Get-Item $local).Length -gt 80) {
                return [xml](Get-Content -Raw -Encoding UTF8 $local)
            }
        }
        Start-Sleep -Milliseconds 700
    } while ((Get-Date) -lt $deadline)
    throw '读不到模拟器界面'
}

function Get-UiTexts($Ui) {
    @($Ui.SelectNodes('//node') | ForEach-Object { @($_.text, $_.'content-desc') } | Where-Object { $_ })
}

function Test-UiText($Ui, [string[]]$Labels) {
    $texts = Get-UiTexts $Ui
    foreach ($label in $Labels) {
        if ($texts -contains $label) { return $true }
    }
    return $false
}

function Dismiss-PreviewDialogs([string]$Device) {
    $ui = Get-UiDump $Device
    if (Test-UiText $ui @('Let app always run in background?', '要允许应用始终在后台运行吗？')) {
        $node = $ui.SelectNodes('//node') | Where-Object { $_.text -eq 'Allow' -or $_.text -eq '允许' } | Select-Object -First 1
        if ($node -and $node.bounds -match '\[(\d+),(\d+)\]\[(\d+),(\d+)\]') {
            $x = [int](([int]$Matches[1] + [int]$Matches[3]) / 2)
            $y = [int](([int]$Matches[2] + [int]$Matches[4]) / 2)
            & $Adb -s $Device shell input tap $x $y | Out-Null
            Start-Sleep -Seconds 1
        }
    }
}

function Wait-AppSurface([string]$Device) {
    $deadline = (Get-Date).AddSeconds(25)
    do {
        Dismiss-PreviewDialogs $Device
        $ui = Get-UiDump $Device
        if ((Test-UiText $ui @('需要授权', '主页', 'Home', 'License required'))) { return $ui }
        Start-Sleep -Seconds 1
    } while ((Get-Date) -lt $deadline)
    return (Get-UiDump $Device)
}

function Get-DisplayedDeviceId($Ui) {
    $nodes = @($Ui.SelectNodes('//node'))
    for ($i = 0; $i -lt $nodes.Count; $i++) {
        if ($nodes[$i].text -eq '设备 ID' -or $nodes[$i].text -eq 'Device ID') {
            $limit = [Math]::Min($i + 8, $nodes.Count)
            for ($j = $i + 1; $j -lt $limit; $j++) {
                $text = $nodes[$j].text
                if ($text -match '^[A-Fa-f0-9]{8,}$') { return $text }
            }
        }
    }
    return $null
}

function Write-PreviewLicense([string]$Device, [string]$DeviceId) {
    $key = New-LicenseKey $DeviceId
    $xml = @"
<?xml version='1.0' encoding='utf-8' standalone='yes' ?>
<map>
    <string name="license_key">$key</string>
</map>
"@
    $tmp = Join-Path $OutDir 'zhitang_license.xml'
    [IO.File]::WriteAllText($tmp, $xml)
    Invoke-Adb -s $Device shell am force-stop $Package | Out-Null
    & $Adb -s $Device push $tmp /data/local/tmp/zhitang_license.xml | Out-Null
    $runAs = & $Adb -s $Device shell "run-as $Package sh -c 'mkdir -p shared_prefs && cp /data/local/tmp/zhitang_license.xml shared_prefs/zhitang_license.xml'"
    if ($LASTEXITCODE -ne 0) {
        Write-Host $runAs
        throw '写入模拟器授权失败。请确认已安装调试包。'
    }
}

function Show-EmulatorWindow {
    Add-Type @"
using System;
using System.Runtime.InteropServices;
public class ZhitangPreviewWin {
  [DllImport("user32.dll")] public static extern bool ShowWindow(IntPtr hWnd, int nCmdShow);
  [DllImport("user32.dll")] public static extern bool SetForegroundWindow(IntPtr hWnd);
  [DllImport("user32.dll")] public static extern bool SetWindowPos(IntPtr hWnd, IntPtr hWndInsertAfter, int X, int Y, int cx, int cy, uint uFlags);
}
"@ -ErrorAction SilentlyContinue
    $proc = Get-Process | Where-Object { $_.MainWindowTitle -like 'Android Emulator*' } | Select-Object -First 1
    if (-not $proc) { return }
    [void][ZhitangPreviewWin]::ShowWindow($proc.MainWindowHandle, 9)
    [void][ZhitangPreviewWin]::SetWindowPos($proc.MainWindowHandle, [IntPtr]::Zero, 16, 8, 400, 780, 0x0040)
    [void][ZhitangPreviewWin]::SetForegroundWindow($proc.MainWindowHandle)
}

function Grant-PreviewPermissions([string]$Device) {
    $runtime = @(
        'android.permission.POST_NOTIFICATIONS',
        'android.permission.NEARBY_WIFI_DEVICES',
        'android.permission.BLUETOOTH_CONNECT',
        'android.permission.BLUETOOTH_SCAN',
        'android.permission.BLUETOOTH_ADVERTISE',
        'android.permission.CAMERA',
        'android.permission.SEND_SMS',
        'android.permission.health.WRITE_BLOOD_GLUCOSE',
        'android.permission.health.READ_EXERCISE',
        'android.permission.health.READ_STEPS'
    )
    foreach ($perm in $runtime) {
        & $Adb -s $Device shell pm grant $Package $perm 2>$null | Out-Null
    }
    & $Adb -s $Device shell appops set $Package SYSTEM_ALERT_WINDOW allow | Out-Null
    & $Adb -s $Device shell dumpsys deviceidle whitelist "+$Package" | Out-Null
    & $Adb -s $Device shell cmd locale set-app-locales $Package --user 0 --locales zh-CN | Out-Null
}

New-Item -ItemType Directory -Force -Path $OutDir | Out-Null

if (-not (Test-Path $Adb)) { throw "找不到 adb: $Adb" }
if (-not (Test-Path $Emulator)) { throw "找不到 emulator: $Emulator" }

$serial = Get-EmulatorSerial
if (-not $serial) {
    Write-Host "启动模拟器 $Avd ..."
    Start-Process -FilePath $Emulator -ArgumentList @('-avd', $Avd, '-gpu', 'host', '-netdelay', 'none', '-netspeed', 'full') | Out-Null
    $deadline = (Get-Date).AddMinutes(2)
    do {
        Start-Sleep -Seconds 2
        $serial = Get-EmulatorSerial
    } while (-not $serial -and (Get-Date) -lt $deadline)
    if (-not $serial) { throw '模拟器没有出现在 adb devices' }
}

Wait-Boot $serial
Set-ChineseLocale $serial

$apk = Find-DebugApk
if ($Rebuild -or -not $apk) {
    Write-Host '编译 x86_64 调试包...'
    Push-Location $Repo
    try {
        & .\gradlew.bat :Common:assembleMobileDebug -PzhitangAbi=x86_64 --quiet
        if ($LASTEXITCODE -ne 0) { throw "调试包编译失败: $LASTEXITCODE" }
    } finally {
        Pop-Location
    }
    $apk = Find-DebugApk
}
if (-not $apk) { throw '没有找到调试 APK' }

Write-Host "安装 $($apk.Name) ..."
Invoke-Adb -s $serial install -r $apk.FullName | Out-Null
Grant-PreviewPermissions $serial

Invoke-Adb -s $serial shell am force-stop $Package | Out-Null
Invoke-Adb -s $serial shell am start -n "$Package/$Activity" | Out-Null
$ui = Wait-AppSurface $serial
$deviceId = Get-DisplayedDeviceId $ui

if (-not (Test-UiText $ui @('主页', 'Home'))) {
    if ([string]::IsNullOrWhiteSpace($deviceId)) {
        throw '读不到应用内设备 ID。请确认授权页已打开。'
    }
    Write-PreviewLicense $serial $deviceId
    Invoke-Adb -s $serial shell am start -n "$Package/$Activity" | Out-Null
    $ui = Wait-AppSurface $serial
    if (-not (Test-UiText $ui @('主页', 'Home'))) {
        throw '模拟器授权未生效'
    }
}

if ($NoLaunch) {
    Invoke-Adb -s $serial shell am force-stop $Package | Out-Null
}

Show-EmulatorWindow
Write-Host "预览已就绪：$serial  $Package"
if ($deviceId) { Write-Host "设备 ID：$deviceId" }
Write-Host "截图目录：$OutDir"
Write-Host "模拟器窗口可直接用鼠标点。"

if ($Capture) {
    & (Join-Path $PSScriptRoot 'Capture-ZhitangPreview.ps1') -Serial $serial
}
