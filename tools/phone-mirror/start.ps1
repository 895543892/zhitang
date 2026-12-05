# 知糖 · 手机数据预览（不用 Nightscout 云，不用镜像协议）
# 数据源：手机上的知糖「Web 服务器 / xDrip 网页服务器」，默认端口 17580。
#
# 优先 USB：adb reverse 把手机 17580 映射到本机。
# 否则局域网：填 http://手机IP:17580/
#
# 用法：
#   powershell -ExecutionPolicy Bypass -File tools\phone-mirror\start.ps1
param(
    [string]$PhoneUrl = "",
    [string]$Secret = "",
    [int]$Port = 8766,
    [int]$PhonePort = 17580
)

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent $MyInvocation.MyCommand.Path
$ConfigPath = Join-Path $Root ".config.json"
$IndexPath = Join-Path $Root "index.html"

[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
[Net.ServicePointManager]::ServerCertificateValidationCallback = { $true }

function Read-Config {
    if (Test-Path -LiteralPath $ConfigPath) {
        return Get-Content -LiteralPath $ConfigPath -Raw -Encoding UTF8 | ConvertFrom-Json
    }
    return [pscustomobject]@{ url = ""; secret = ""; mode = "auto" }
}

function Write-Config([string]$Url, [string]$Sec, [string]$Mode) {
    $obj = @{ url = $Url; secret = $Sec; mode = $Mode }
    [System.IO.File]::WriteAllText($ConfigPath, ($obj | ConvertTo-Json -Compress), [System.Text.UTF8Encoding]::new($false))
}

function Find-Adb {
    $cmd = Get-Command adb -ErrorAction SilentlyContinue
    if ($cmd) { return $cmd.Source }
    $candidates = @(
        "$env:ANDROID_HOME\platform-tools\adb.exe",
        "C:\Android\Sdk\platform-tools\adb.exe",
        "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
    )
    foreach ($c in $candidates) {
        if (Test-Path -LiteralPath $c) { return $c }
    }
    return $null
}

function Try-AdbReverse([int]$RemotePort) {
    $adb = Find-Adb
    if (-not $adb) { return $null }
    $devices = & $adb devices 2>$null | Select-String "device$"
    if (-not $devices) { return $null }
    & $adb reverse "tcp:$RemotePort" "tcp:$RemotePort" | Out-Null
    if ($LASTEXITCODE -ne 0) { return $null }
    return "http://127.0.0.1:$RemotePort/"
}

$config = Read-Config
if ($PhoneUrl) { $config.url = $PhoneUrl.TrimEnd("/") + "/" }
if ($null -ne $Secret -and $PSBoundParameters.ContainsKey("Secret")) { $config.secret = $Secret }

$script:PhoneUrl = [string]$config.url
$script:Secret = [string]$config.secret
$script:Mode = "manual"

$adbUrl = Try-AdbReverse $PhonePort
if ($adbUrl) {
    $script:PhoneUrl = $adbUrl
    $script:Mode = "adb"
    Write-Host "USB adb reverse 已就绪：$adbUrl"
} elseif ($script:PhoneUrl) {
    $script:Mode = "lan"
    Write-Host "使用已保存地址：$($script:PhoneUrl)"
} else {
    Write-Host "未检测到 USB 设备。请在手机知糖打开「Web 服务器」，同一 Wi-Fi 下填写 http://手机IP:17580/"
}

Write-Config $script:PhoneUrl $script:Secret $script:Mode

function Send-Bytes([System.Net.HttpListenerResponse]$res, [int]$code, [string]$contentType, [byte[]]$bytes) {
    $res.StatusCode = $code
    $res.ContentType = $contentType
    $res.Headers.Add("Cache-Control", "no-store")
    $res.Headers.Add("Access-Control-Allow-Origin", "*")
    $res.ContentLength64 = $bytes.Length
    $res.OutputStream.Write($bytes, 0, $bytes.Length)
}

function Send-Text([System.Net.HttpListenerResponse]$res, [int]$code, [string]$contentType, [string]$text) {
    Send-Bytes $res $code $contentType ([System.Text.Encoding]::UTF8.GetBytes($text))
}

function Invoke-Phone([string]$rel) {
    if (-not $script:PhoneUrl) { throw "还没有手机地址。请插 USB（开 USB 调试）或填写 http://手机IP:17580/" }
    $base = $script:PhoneUrl.TrimEnd("/")
    if ($rel.StartsWith("/")) { $rel = $rel.Substring(1) }
    $target = "$base/$rel"
    $headers = @{
        "Accept"     = "application/json"
        "User-Agent" = "zhitang-phone-mirror/1.0"
    }
    if ($script:Secret) {
        $headers["API-SECRET"] = $script:Secret
        $headers["Authorization"] = "Bearer $($script:Secret)"
        if ($target -notmatch "(\?|&)token=") {
            $sep = if ($target.Contains("?")) { "&" } else { "?" }
            $target = "$target${sep}token=$([uri]::EscapeDataString($script:Secret))"
        }
    }
    return Invoke-WebRequest -Uri $target -Headers $headers -Method GET -UseBasicParsing -TimeoutSec 12
}

$prefix = "http://127.0.0.1:$Port/"
$listener = [System.Net.HttpListener]::new()
$listener.Prefixes.Add($prefix)
try {
    $listener.Start()
} catch {
    $Port = 8767
    $prefix = "http://127.0.0.1:$Port/"
    $listener = [System.Net.HttpListener]::new()
    $listener.Prefixes.Add($prefix)
    $listener.Start()
}

$shortcut = Join-Path ([Environment]::GetFolderPath("Desktop")) "知糖手机数据预览.lnk"
$w = New-Object -ComObject WScript.Shell
$s = $w.CreateShortcut($shortcut)
$s.TargetPath = "powershell.exe"
$s.Arguments = "-NoExit -ExecutionPolicy Bypass -File `"$($MyInvocation.MyCommand.Path)`""
$s.WorkingDirectory = $Root
$s.Description = "知糖手机数据预览（Web 服务器 / USB）"
$s.Save()

Write-Host "知糖手机数据预览  $prefix"
Start-Process $prefix

while ($listener.IsListening) {
    $ctx = $listener.GetContext()
    $req = $ctx.Request
    $res = $ctx.Response
    try {
        $path = $req.Url.AbsolutePath
        if ($path -eq "/" -or $path -eq "/index.html") {
            Send-Text $res 200 "text/html; charset=utf-8" ([System.IO.File]::ReadAllText($IndexPath, [System.Text.Encoding]::UTF8))
        } elseif ($path -eq "/config" -and $req.HttpMethod -eq "GET") {
            $safe = @{
                url      = [string]$script:PhoneUrl
                hasSecret = -not [string]::IsNullOrEmpty($script:Secret)
                mode     = [string]$script:Mode
            } | ConvertTo-Json -Compress
            Send-Text $res 200 "application/json; charset=utf-8" $safe
        } elseif ($path -eq "/config" -and $req.HttpMethod -eq "POST") {
            $body = (New-Object System.IO.StreamReader($req.InputStream, [System.Text.Encoding]::UTF8)).ReadToEnd()
            $incoming = $body | ConvertFrom-Json
            if ($incoming.url) {
                $script:PhoneUrl = ([string]$incoming.url).Trim().TrimEnd("/") + "/"
                $script:Mode = "lan"
            }
            if ($null -ne $incoming.secret) { $script:Secret = [string]$incoming.secret }
            if ($incoming.preferAdb -eq $true) {
                $again = Try-AdbReverse $PhonePort
                if ($again) {
                    $script:PhoneUrl = $again
                    $script:Mode = "adb"
                }
            }
            Write-Config $script:PhoneUrl $script:Secret $script:Mode
            Send-Text $res 200 "application/json; charset=utf-8" (('{"ok":true,"url":' + ($script:PhoneUrl | ConvertTo-Json -Compress) + ',"mode":' + ($script:Mode | ConvertTo-Json -Compress) + '}'))
        } elseif ($path.StartsWith("/phone/")) {
            $rel = $path.Substring(7)
            if ($req.Url.Query) { $rel = "$rel$($req.Url.Query)" }
            $remote = Invoke-Phone $rel
            $ctype = $remote.Headers["Content-Type"]
            if (-not $ctype) { $ctype = "application/json; charset=utf-8" }
            Send-Text $res 200 $ctype $remote.Content
        } else {
            Send-Text $res 404 "text/plain; charset=utf-8" "not found"
        }
    } catch {
        Send-Text $res 502 "application/json; charset=utf-8" (('{"error":' + ($_.Exception.Message | ConvertTo-Json -Compress) + '}'))
    } finally {
        $res.OutputStream.Close()
    }
}
