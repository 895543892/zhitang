# 知糖整机镜像实验室：在本机 Android 模拟器里跑完整 App，从手机克隆数据。
#
# 用法（手机和电脑同一 Wi-Fi）：
#   1. 手机 知糖 → 设置 → 镜像 → 添加
#        类型：直接 IP
#        发送：开    接收：关
#        方向：被动（等模拟器连过来）
#        端口：8795   密码：空
#        保存后不要锁屏杀后台
#   2. 手机看本机 WLAN IPv4（设置 → WLAN → 当前网络）
#   3. powershell -ExecutionPolicy Bypass -File tools\mirror-lab\start.ps1 -PhoneIp 192.168.x.x
#
# 可选：-Password 与手机镜像密码一致；-SkipInstall 只注入、不装 APK。

param(
    [string]$PhoneIp = "",
    [int]$Port = 8795,
    [string]$Password = "",
    [string]$Apk = "",
    [string]$AvdName = "zhitang-lab",
    [switch]$SkipInstall,
    [switch]$NoBoot
)

$ErrorActionPreference = "Stop"
$Sdk = if ($env:ANDROID_SDK_ROOT) { $env:ANDROID_SDK_ROOT } elseif ($env:ANDROID_HOME) { $env:ANDROID_HOME } else { "C:\Android\Sdk" }
$env:ANDROID_SDK_ROOT = $Sdk
$env:ANDROID_HOME = $Sdk
$Adb = Join-Path $Sdk "platform-tools\adb.exe"
$Emulator = Join-Path $Sdk "emulator\emulator.exe"
$AvdManager = Join-Path $Sdk "cmdline-tools\latest\bin\avdmanager.bat"
$SdkManager = Join-Path $Sdk "cmdline-tools\latest\bin\sdkmanager.bat"
$Image = "system-images;android-35;google_apis;x86_64"
$Pkg = "com.zkcarl.zhitang"
$Activity = "com.zkcarl.zhitang.MainActivity"

if (-not $Apk) {
    $desktop = Join-Path $env:USERPROFILE "Desktop\知糖-1.0.apk"
    $built = Join-Path $PSScriptRoot "..\..\Common\mobile\release\知糖-1.0.apk"
    if (Test-Path -LiteralPath $desktop) { $Apk = $desktop }
    elseif (Test-Path -LiteralPath $built) { $Apk = (Resolve-Path -LiteralPath $built).Path }
}

function Write-Step([string]$msg) { Write-Host "[镜像实验室] $msg" }

function Ensure-SdkPackage([string]$package) {
    if (-not (Test-Path -LiteralPath $SdkManager)) {
        throw "找不到 sdkmanager: $SdkManager"
    }
    Write-Step "安装 SDK 包 $package（可能要几分钟）"
    $yesFile = Join-Path $env:TEMP "sdk-yes.txt"
    Set-Content -LiteralPath $yesFile -Value (('y' + [char]10) * 80) -NoNewline
    cmd /c "type `"$yesFile`" | `"$SdkManager`" --sdk_root=`"$Sdk`" --install `"$package`""
    if ($LASTEXITCODE -ne 0) { throw "sdkmanager 安装失败: $package" }
}

function Ensure-Avd {
    if (-not (Test-Path -LiteralPath $Emulator)) {
        Ensure-SdkPackage "emulator"
    }
    $imageDir = Join-Path $Sdk ("system-images\android-35\google_apis\x86_64")
    if (-not (Test-Path -LiteralPath $imageDir)) {
        Ensure-SdkPackage $Image
    }
    $avdDir = Join-Path $env:USERPROFILE ".android\avd\$AvdName.avd"
    if (Test-Path -LiteralPath $avdDir) { return }
    if (-not (Test-Path -LiteralPath $AvdManager)) {
        throw "找不到 avdmanager: $AvdManager"
    }
    Write-Step "创建模拟器 $AvdName"
    $noFile = Join-Path $env:TEMP "avd-no.txt"
    Set-Content -LiteralPath $noFile -Value "no`n" -NoNewline
    cmd /c "type `"$noFile`" | `"$AvdManager`" create avd -n $AvdName -k `"$Image`" -d pixel_6 --force"
    if ($LASTEXITCODE -ne 0) { throw "创建 AVD 失败" }
}

function Get-EmulatorSerial {
    $lines = & $Adb devices | Where-Object { $_ -match "emulator-\d+\s+device" }
    if ($lines) { return ($lines[0] -split "\s+")[0] }
    return $null
}

function Wait-Boot([string]$serial) {
    Write-Step "等待 $serial 开机"
    for ($i = 0; $i -lt 90; $i++) {
        try {
            $boot = & $Adb -s $serial shell getprop sys.boot_completed 2>$null
            if (("$boot").Trim() -eq "1") { return }
        } catch { }
        Start-Sleep -Seconds 2
    }
    throw "模拟器开机超时"
}

function Start-LabEmulator {
    $serial = Get-EmulatorSerial
    if ($serial) { return $serial }
    if ($NoBoot) { throw "没有已运行的模拟器" }
    Ensure-Avd
    Write-Step "启动模拟器 $AvdName"
    Start-Process -FilePath $Emulator -ArgumentList @(
        "-avd", $AvdName,
        "-netdelay", "none",
        "-netspeed", "full",
        "-gpu", "host"
    ) | Out-Null
    for ($i = 0; $i -lt 60; $i++) {
        Start-Sleep -Seconds 3
        $serial = Get-EmulatorSerial
        if ($serial) {
            Wait-Boot $serial
            return $serial
        }
    }
    throw "模拟器没有出现在 adb devices 里"
}

function Install-Zhitang([string]$serial) {
    if ($SkipInstall) { return }
    if (-not $Apk -or -not (Test-Path -LiteralPath $Apk)) {
        throw "找不到 APK。把 知糖-1.0.apk 放到桌面，或传 -Apk 路径。"
    }
    Write-Step "安装 $Apk"
    & $Adb -s $serial install -r -g --user 0 $Apk
    if ($LASTEXITCODE -ne 0) {
        Write-Step "带权限安装失败，改用普通 install -r"
        & $Adb -s $serial install -r $Apk
        if ($LASTEXITCODE -ne 0) { throw "adb install 失败" }
    }
}

function New-MirrorPayload([string]$ip) {
    $passJson = ""
    if ($Password) {
        $escaped = $Password.Replace('\', '\\').Replace('"', '\"')
        $passJson = ",`"pass`":`"$escaped`""
    }
    return "{`"nr`":1,`"names`":[`"$ip`"],`"detect`":false,`"port`":`"$Port`",`"nums`":false,`"stream`":false,`"scans`":false,`"receive`":true,`"activeonly`":true,`"passiveonly`":false,`"label`":`"Phone Lab`",`"testip`":true$passJson} MirrorJuggluco"
}

function Inject-Mirror([string]$serial, [string]$ip) {
    $payload = New-MirrorPayload $ip
    Write-Step "向模拟器注入接收端（主动连 $ip`:$Port）"
    & $Adb -s $serial shell am force-stop $Pkg
    Start-Sleep -Seconds 1
    # Device-side am needs the JSON as one --es value. Single-quote the payload
    # so the Android shell does not eat the quotes.
    $cmd = "am start -n $Pkg/$Activity --es com.zkcarl.zhitang.extra.scan_text '$payload'"
    & $Adb -s $serial shell $cmd
    if ($LASTEXITCODE -ne 0) { throw "注入镜像 QR 失败" }
}

function Show-PhoneHelp {
    Write-Host ""
    Write-Host "手机端请这样开发送（同一 Wi-Fi，不要走流量）："
    Write-Host "  知糖 → 设置 → 镜像 → 添加"
    Write-Host "    类型：直接 IP"
    Write-Host "    发送：开     接收：关"
    Write-Host "    方向：被动"
    Write-Host "    端口：$Port   密码：$(if ($Password) { $Password } else { '空' })"
    Write-Host "  保存后把手机 IPv4 传给本脚本： -PhoneIp x.x.x.x"
    Write-Host "  小米/红米若连不上：关闭 WLAN 助手/双 Wi-Fi，允许知糖后台，防火墙放行 TCP $Port"
    Write-Host ""
}

if (-not (Test-Path -LiteralPath $Adb)) {
    throw "找不到 adb: $Adb"
}

Show-PhoneHelp

$serial = Start-LabEmulator
Write-Step "模拟器 $serial"
Install-Zhitang $serial

if (-not $PhoneIp) {
    Write-Step "模拟器已就绪。把手机 IPv4 再跑一次："
    Write-Host "  powershell -ExecutionPolicy Bypass -File `"$PSCommandPath`" -PhoneIp 手机IP -SkipInstall"
    exit 0
}

if ($PhoneIp -notmatch '^\d{1,3}(\.\d{1,3}){3}$') {
    throw "PhoneIp 不是 IPv4：$PhoneIp"
}

Inject-Mirror $serial $PhoneIp
Write-Step "已注入。模拟器设置 → 镜像 里应出现 Phone Lab；曲线会在手机推流后出现。"
Write-Host "电脑本机 WLAN 是 $((Get-NetIPAddress -AddressFamily IPv4 | Where-Object { $_.InterfaceAlias -eq 'WLAN' } | Select-Object -First 1 -ExpandProperty IPAddress))"
Write-Host "这条链路是：手机被动监听 $Port ← 模拟器主动去连 $PhoneIp"
