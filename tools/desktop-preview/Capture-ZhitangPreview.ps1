#requires -Version 5.1
<#
.SYNOPSIS
  截取知糖模拟器当前画面，并依次打开首页、报表、传感器、设置。
#>
param(
    [string]$Serial
)

$ErrorActionPreference = 'Stop'
$Repo = (Resolve-Path (Join-Path $PSScriptRoot '..\..')).Path
$Sdk = if ($env:ANDROID_HOME) { $env:ANDROID_HOME } elseif ($env:ANDROID_SDK_ROOT) { $env:ANDROID_SDK_ROOT } else { 'C:\Android\Sdk' }
$Adb = Join-Path $Sdk 'platform-tools\adb.exe'
$OutDir = Join-Path $Repo '.local\desktop-preview'
New-Item -ItemType Directory -Force -Path $OutDir | Out-Null

function Get-UiDump {
    $local = Join-Path $OutDir 'ui.xml'
    $deadline = (Get-Date).AddSeconds(12)
    do {
        if (Test-Path $local) { Remove-Item $local -Force }
        $prev = $ErrorActionPreference
        $ErrorActionPreference = 'Continue'
        $dump = & $Adb -s $Serial shell uiautomator dump /sdcard/zhitang-ui.xml 2>&1 | Out-String
        $ErrorActionPreference = $prev
        if ($dump -match 'dumped') {
            & $Adb -s $Serial pull /sdcard/zhitang-ui.xml $local | Out-Null
            if ((Test-Path $local) -and (Get-Item $local).Length -gt 80) {
                return [xml](Get-Content -Raw -Encoding UTF8 $local)
            }
        }
        Start-Sleep -Milliseconds 700
    } while ((Get-Date) -lt $deadline)
    throw '读不到模拟器界面'
}

function Tap-Node($Node) {
    if (-not $Node -or $Node.bounds -notmatch '\[(\d+),(\d+)\]\[(\d+),(\d+)\]') { return $false }
    $x = [int](([int]$Matches[1] + [int]$Matches[3]) / 2)
    $y = [int](([int]$Matches[2] + [int]$Matches[4]) / 2)
    & $Adb -s $Serial shell input tap $x $y | Out-Null
    Start-Sleep -Seconds 1
    return $true
}

function Tap-AllowIfNeeded {
    $ui = Get-UiDump
    $allow = $ui.SelectNodes('//node') | Where-Object { $_.text -eq 'Allow' -or $_.text -eq '允许' } | Select-Object -First 1
    if ($allow) { [void](Tap-Node $allow) }
}

function Save-Shot([string]$Name) {
    $path = Join-Path $OutDir "$Name.png"
    $tmp = "/sdcard/zhitang-$Name.png"
    & $Adb -s $Serial shell screencap -p $tmp | Out-Null
    & $Adb -s $Serial pull $tmp $path | Out-Null
    & $Adb -s $Serial shell rm $tmp | Out-Null
    if (-not (Test-Path $path) -or (Get-Item $path).Length -lt 1000) {
        throw "截图失败：$Name"
    }
    Write-Host "截图 $path"
}

function Tap-Label([string[]]$Labels) {
    $ui = Get-UiDump
    $node = $ui.SelectNodes('//node') | Where-Object {
        ($Labels -contains $_.text) -or ($Labels -contains $_.'content-desc')
    } | Select-Object -First 1
    if (-not $node) {
        Write-Host "未找到：$($Labels -join ' / ')"
        return $false
    }
    if (-not (Tap-Node $node)) { return $false }
    Start-Sleep -Seconds 1
    return $true
}

if (-not $Serial) {
    $lines = & $Adb devices | Select-Object -Skip 1
    foreach ($line in $lines) {
        if ($line -match '^(emulator-\d+)\s+device') { $Serial = $Matches[1]; break }
    }
}
if (-not $Serial) { throw '没有正在运行的模拟器' }

$deadline = (Get-Date).AddSeconds(20)
do {
    Tap-AllowIfNeeded
    $ui = Get-UiDump
    $ready = $ui.SelectNodes('//node') | Where-Object {
        $_.text -eq '主页' -or $_.text -eq 'Home' -or $_.'content-desc' -eq '主页' -or $_.'content-desc' -eq 'Home'
    }
    if ($ready) { break }
    Start-Sleep -Seconds 1
} while ((Get-Date) -lt $deadline)

Save-Shot '01-current'

$tabs = @(
    @{ Labels = @('主页', 'Home'); File = '02-home' },
    @{ Labels = @('报表', 'Stats'); File = '03-stats' },
    @{ Labels = @('传感器', 'Sensors'); File = '04-sensors' },
    @{ Labels = @('设置', 'Settings'); File = '05-settings' }
)
foreach ($tab in $tabs) {
    if (Tap-Label $tab.Labels) {
        Save-Shot $tab.File
    }
}

$shots = Get-ChildItem $OutDir -Filter '*.png' | Where-Object { $_.Name -match '^\d{2}-' } | Sort-Object Name
$cards = ($shots | ForEach-Object {
    $name = $_.Name
    "<figure><img src='$name' alt='$name'><figcaption>$name</figcaption></figure>"
}) -join "`n"
$html = @"
<!doctype html>
<html lang="zh-CN">
<head>
  <meta charset="utf-8">
  <title>知糖电脑预览</title>
  <style>
    body { margin: 24px; font-family: sans-serif; background: #f2f2f7; color: #111; }
    h1 { font-size: 22px; }
    .grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(240px, 1fr)); gap: 16px; }
    figure { margin: 0; background: #fff; border-radius: 16px; padding: 12px; }
    img { width: 100%; height: auto; border-radius: 12px; }
    figcaption { margin-top: 8px; color: #6c6c70; font-size: 13px; }
  </style>
</head>
<body>
  <h1>知糖电脑预览</h1>
  <p>这些截图来自本机模拟器。模拟器窗口里也可以直接点。</p>
  <div class="grid">
$cards
  </div>
</body>
</html>
"@
$htmlPath = Join-Path $OutDir 'index.html'
[IO.File]::WriteAllText($htmlPath, $html, [Text.UTF8Encoding]::new($false))
Write-Host "预览页 $htmlPath"
Start-Process $htmlPath
