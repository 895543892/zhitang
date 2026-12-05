# 知糖通知栏模拟：本机打开预览页，经代理读取手机上传到 Nightscout 的血糖。
# 用法：
#   powershell -ExecutionPolicy Bypass -File tools\notify-sim\start.ps1
#   powershell -File tools\notify-sim\start.ps1 -Url https://your-ns.example -Token your-token
param(
    [string]$Url = "",
    [string]$Token = "",
    [int]$Port = 8765
)

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent $MyInvocation.MyCommand.Path
$ConfigPath = Join-Path $Root ".config.json"
$IndexPath = Join-Path $Root "index.html"

[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
# Nightscout 常见自签证书；只用于本机预览代理。
[Net.ServicePointManager]::ServerCertificateValidationCallback = { $true }

function Read-Config {
    if (Test-Path -LiteralPath $ConfigPath) {
        return Get-Content -LiteralPath $ConfigPath -Raw -Encoding UTF8 | ConvertFrom-Json
    }
    return [pscustomobject]@{ url = ""; token = "" }
}

function Write-Config([string]$NsUrl, [string]$NsToken) {
    $obj = @{ url = $NsUrl; token = $NsToken }
    $json = $obj | ConvertTo-Json -Compress
    [System.IO.File]::WriteAllText($ConfigPath, $json, [System.Text.UTF8Encoding]::new($false))
}

$config = Read-Config
if ($Url) { $config.url = $Url.TrimEnd("/") + "/" }
if ($Token) { $config.token = $Token }
if ($Url -or $Token) { Write-Config $config.url $config.token }

$script:NsUrl = [string]$config.url
$script:NsToken = [string]$config.token

function Send-Bytes([System.Net.HttpListenerResponse]$res, [int]$code, [string]$contentType, [byte[]]$bytes) {
    $res.StatusCode = $code
    $res.ContentType = $contentType
    $res.Headers.Add("Cache-Control", "no-store")
    $res.ContentLength64 = $bytes.Length
    $res.OutputStream.Write($bytes, 0, $bytes.Length)
}

function Send-Text([System.Net.HttpListenerResponse]$res, [int]$code, [string]$contentType, [string]$text) {
    $bytes = [System.Text.Encoding]::UTF8.GetBytes($text)
    Send-Bytes $res $code $contentType $bytes
}

function Invoke-Nightscout([string]$rel) {
    if (-not $script:NsUrl) { throw "还没有 Nightscout 地址。请在页面里填写并点连接。" }
    $base = $script:NsUrl.TrimEnd("/")
    if ($rel.StartsWith("/")) { $rel = $rel.Substring(1) }
    $target = "$base/$rel"
    $headers = @{
        "Accept"     = "application/json"
        "User-Agent" = "zhitang-notify-sim/1.0"
    }
    if ($script:NsToken) {
        $headers["API-SECRET"] = $script:NsToken
        $headers["Authorization"] = "Bearer $($script:NsToken)"
        if ($target -notmatch "(\?|&)token=") {
            $sep = if ($target.Contains("?")) { "&" } else { "?" }
            $target = "$target${sep}token=$([uri]::EscapeDataString($script:NsToken))"
        }
    }
    return Invoke-WebRequest -Uri $target -Headers $headers -Method GET -UseBasicParsing -TimeoutSec 20
}

$prefix = "http://127.0.0.1:$Port/"
$listener = [System.Net.HttpListener]::new()
$listener.Prefixes.Add($prefix)
try {
    $listener.Start()
} catch {
    Write-Host "端口 $Port 被占用，换 8766。"
    $Port = 8766
    $prefix = "http://127.0.0.1:$Port/"
    $listener = [System.Net.HttpListener]::new()
    $listener.Prefixes.Add($prefix)
    $listener.Start()
}

$shortcut = Join-Path ([Environment]::GetFolderPath("Desktop")) "知糖通知栏模拟.lnk"
if (-not (Test-Path -LiteralPath $shortcut)) {
    $w = New-Object -ComObject WScript.Shell
    $s = $w.CreateShortcut($shortcut)
    $s.TargetPath = "powershell.exe"
    $s.Arguments = "-NoExit -ExecutionPolicy Bypass -File `"$($MyInvocation.MyCommand.Path)`""
    $s.WorkingDirectory = $Root
    $s.WindowStyle = 1
    $s.Description = "知糖通知栏模拟（Nightscout）"
    $s.Save()
}

Write-Host "知糖通知栏模拟  $prefix"
if ($script:NsUrl) { Write-Host "Nightscout  $($script:NsUrl)" } else { Write-Host "打开页面后填写 Nightscout 地址和 token。" }
Start-Process $prefix

while ($listener.IsListening) {
    $ctx = $listener.GetContext()
    $req = $ctx.Request
    $res = $ctx.Response
    try {
        $path = $req.Url.AbsolutePath
        if ($path -eq "/" -or $path -eq "/index.html") {
            $html = [System.IO.File]::ReadAllText($IndexPath, [System.Text.Encoding]::UTF8)
            Send-Text $res 200 "text/html; charset=utf-8" $html
        } elseif ($path -eq "/config" -and $req.HttpMethod -eq "GET") {
            $safe = @{
                url      = [string]$script:NsUrl
                hasToken = -not [string]::IsNullOrEmpty($script:NsToken)
            } | ConvertTo-Json -Compress
            Send-Text $res 200 "application/json; charset=utf-8" $safe
        } elseif ($path -eq "/config" -and $req.HttpMethod -eq "POST") {
            $reader = New-Object System.IO.StreamReader($req.InputStream, [System.Text.Encoding]::UTF8)
            $body = $reader.ReadToEnd()
            $incoming = $body | ConvertFrom-Json
            if ($incoming.url) { $script:NsUrl = ([string]$incoming.url).Trim().TrimEnd("/") + "/" }
            if ($null -ne $incoming.token) { $script:NsToken = [string]$incoming.token }
            Write-Config $script:NsUrl $script:NsToken
            Send-Text $res 200 "application/json; charset=utf-8" '{"ok":true}'
        } elseif ($path.StartsWith("/ns/")) {
            $rel = $path.Substring(4)
            if ($req.Url.Query) { $rel = "$rel$($req.Url.Query)" }
            $remote = Invoke-Nightscout $rel
            $ctype = $remote.Headers["Content-Type"]
            if (-not $ctype) { $ctype = "application/json; charset=utf-8" }
            Send-Text $res 200 $ctype $remote.Content
        } else {
            Send-Text $res 404 "text/plain; charset=utf-8" "not found"
        }
    } catch {
        $msg = $_.Exception.Message
        Send-Text $res 502 "application/json; charset=utf-8" (('{"error":' + ($msg | ConvertTo-Json -Compress) + '}'))
    } finally {
        $res.OutputStream.Close()
    }
}
