# Split Common strings.xml into feature files. Resource names stay stable; aapt merges them.
$ErrorActionPreference = 'Stop'
$Root = Split-Path -Parent $PSScriptRoot
if (-not (Test-Path (Join-Path $Root 'Common'))) { $Root = (Get-Location).Path }

$SectionRules = @(
    @{ Needle = 'debug settings'; Stem = 'strings_debug' }
    @{ Needle = 'mirror settings'; Stem = 'strings_mirror' }
    @{ Needle = 'clone'; Stem = 'strings_mirror' }
    @{ Needle = 'sensor lifecycle'; Stem = 'strings_sensors' }
    @{ Needle = 'sensor screen'; Stem = 'strings_sensors' }
    @{ Needle = 'sensor management'; Stem = 'strings_sensors' }
    @{ Needle = 'sensor onboarding'; Stem = 'strings_setup' }
    @{ Needle = 'sibionics setup'; Stem = 'strings_setup' }
    @{ Needle = 'libre setup'; Stem = 'strings_setup' }
    @{ Needle = 'dexcom setup'; Stem = 'strings_setup' }
    @{ Needle = 'accu-chek setup'; Stem = 'strings_setup' }
    @{ Needle = 'caresens'; Stem = 'strings_setup' }
    @{ Needle = 'ottai setup'; Stem = 'strings_setup' }
    @{ Needle = 'ottai wizard'; Stem = 'strings_setup' }
    @{ Needle = 'anytime'; Stem = 'strings_setup' }
    @{ Needle = 'yuwell'; Stem = 'strings_setup' }
    @{ Needle = 'mq/glutec'; Stem = 'strings_setup' }
    @{ Needle = 'aidex setup'; Stem = 'strings_setup' }
    @{ Needle = 'delete sensor'; Stem = 'strings_sensors' }
    @{ Needle = 'expressive settings'; Stem = 'strings_settings' }
    @{ Needle = 'settings strings'; Stem = 'strings_settings' }
    @{ Needle = 'settings tab'; Stem = 'strings_settings' }
    @{ Needle = 'settings search'; Stem = 'strings_settings' }
    @{ Needle = 'libreview'; Stem = 'strings_libreview' }
    @{ Needle = 'alert types'; Stem = 'strings_alerts' }
    @{ Needle = 'alert settings'; Stem = 'strings_alerts' }
    @{ Needle = 'sensor-expiry'; Stem = 'strings_alerts' }
    @{ Needle = 'alarm quiet'; Stem = 'strings_alerts' }
    @{ Needle = 'emergency sms'; Stem = 'strings_alerts' }
    @{ Needle = 'overlay/notification'; Stem = 'strings_alerts' }
    @{ Needle = 'spoken glucose'; Stem = 'strings_alerts' }
    @{ Needle = 'voice readings'; Stem = 'strings_alerts' }
    @{ Needle = 'statistics'; Stem = 'strings_stats' }
    @{ Needle = 'variability'; Stem = 'strings_stats' }
    @{ Needle = 'insight messages'; Stem = 'strings_stats' }
    @{ Needle = 'gvi and psg'; Stem = 'strings_stats' }
    @{ Needle = 'time range'; Stem = 'strings_stats' }
    @{ Needle = 'time labels'; Stem = 'strings_stats' }
    @{ Needle = 'detail modal'; Stem = 'strings_stats' }
    @{ Needle = 'stats screen'; Stem = 'strings_stats' }
    @{ Needle = 'report localization'; Stem = 'strings_stats' }
    @{ Needle = 'glucose colour'; Stem = 'strings_stats' }
    @{ Needle = 'in-app updates'; Stem = 'strings_updates' }
    @{ Needle = 'web server'; Stem = 'strings_exchange' }
    @{ Needle = 'aidex auto'; Stem = 'strings_aidex' }
    @{ Needle = 'explicit firmware'; Stem = 'strings_ottai' }
    @{ Needle = 'started-sensor ota'; Stem = 'strings_ottai' }
    @{ Needle = 'restricted mode'; Stem = 'strings_restricted' }
    @{ Needle = 'food catalogue'; Stem = 'strings_food' }
    @{ Needle = 'food library'; Stem = 'strings_food' }
    @{ Needle = '/food catalogue'; Stem = 'strings_food' }
    @{ Needle = 'composehost'; Stem = 'strings_ui' }
    @{ Needle = 'missing ui'; Stem = 'strings_ui' }
    @{ Needle = 'main ui'; Stem = 'strings_ui' }
    @{ Needle = 'trend descriptions'; Stem = 'strings_ui' }
    @{ Needle = 'duration strings'; Stem = 'strings_ui' }
    @{ Needle = 'hardcoded strings'; Stem = 'strings_ui' }
    @{ Needle = 'new strings for material'; Stem = 'strings_ui' }
    @{ Needle = 'model names stay'; Stem = 'strings_ui' }
)

$NamePrefixRules = @(
    @{ Prefix = 'debug_'; Stem = 'strings_debug' }
    @{ Prefix = 'mirror_'; Stem = 'strings_mirror' }
    @{ Prefix = 'clone_'; Stem = 'strings_mirror' }
    @{ Prefix = 'alert_'; Stem = 'strings_alerts' }
    @{ Prefix = 'alarm_'; Stem = 'strings_alerts' }
    @{ Prefix = 'stats_'; Stem = 'strings_stats' }
    @{ Prefix = 'stat_'; Stem = 'strings_stats' }
    @{ Prefix = 'ottai_'; Stem = 'strings_ottai' }
    @{ Prefix = 'aidex_'; Stem = 'strings_aidex' }
    @{ Prefix = 'sibionics_'; Stem = 'strings_setup' }
    @{ Prefix = 'anytime_'; Stem = 'strings_setup' }
    @{ Prefix = 'mq_'; Stem = 'strings_setup' }
    @{ Prefix = 'food_'; Stem = 'strings_food' }
    @{ Prefix = 'update_'; Stem = 'strings_updates' }
    @{ Prefix = 'app_update'; Stem = 'strings_updates' }
    @{ Prefix = 'webserver_'; Stem = 'strings_exchange' }
    @{ Prefix = 'restricted_'; Stem = 'strings_restricted' }
)

function Get-TargetStem([string]$Section, [string]$Name) {
    $sec = $Section.ToLowerInvariant()
    foreach ($rule in $SectionRules) {
        if ($sec.Contains($rule.Needle)) { return $rule.Stem }
    }
    $n = $Name.ToLowerInvariant()
    foreach ($rule in $NamePrefixRules) {
        if ($n.StartsWith($rule.Prefix)) { return $rule.Stem }
    }
    return 'strings'
}

function Split-StringsFile([string]$Path) {
    $text = [System.IO.File]::ReadAllText($Path)
    $nl = if ($text.Contains("`r`n")) { "`r`n" } else { "`n" }
    $lines = $text -split "`r?`n", -1

    $startI = -1; $endI = -1
    for ($i = 0; $i -lt $lines.Count; $i++) {
        if ($startI -lt 0 -and $lines[$i] -match '<resources') { $startI = $i }
        if ($lines[$i] -match '</resources>') { $endI = $i }
    }
    if ($startI -lt 0 -or $endI -lt 0) { throw "resources tags not found in $Path" }

    $header = ($lines[0..$startI] -join $nl) + $nl
    $footer = ($lines[$endI..($lines.Count - 1)] -join $nl)
    if (-not $footer.EndsWith($nl)) { $footer += $nl }

    $section = 'root'
    $resources = New-Object System.Collections.Generic.List[object]
    $i = $startI + 1
    while ($i -lt $endI) {
        $ln = $lines[$i]
        if ($ln -match '^\s*<!--\s*(.+?)\s*-->\s*$' -and $Matches[1] -notmatch 'existing:') {
            $section = $Matches[1]
            $i++
            continue
        }
        if ([string]::IsNullOrWhiteSpace($ln)) { $i++; continue }

        $lead = New-Object System.Collections.Generic.List[string]
        while ($i -lt $endI) {
            $cur = $lines[$i]
            if ([string]::IsNullOrWhiteSpace($cur)) {
                if ($lead.Count -gt 0) { $lead.Add($cur); $i++; continue }
                $i++; continue
            }
            if ($cur -match '^\s*<!--\s*(.+?)\s*-->\s*$' -and $Matches[1] -notmatch 'existing:') {
                $section = $Matches[1]
                $lead.Clear()
                $i++
                continue
            }
            if ($cur.TrimStart().StartsWith('<!--') -and $cur -notmatch '^\s*<(string|plurals|string-array)\b') {
                $lead.Add($cur)
                $i++
                if ($cur -notmatch '-->') {
                    while ($i -lt $endI -and $lines[$i] -notmatch '-->') { $lead.Add($lines[$i]); $i++ }
                    if ($i -lt $endI) { $lead.Add($lines[$i]); $i++ }
                }
                continue
            }
            break
        }
        if ($i -ge $endI) { break }

        if ($lines[$i] -notmatch '^\s*<(string|plurals|string-array)\b') {
            $body = ($lead + $lines[$i]) -join $nl
            $resources.Add([pscustomobject]@{ Name = "__orphan_$i"; Kind = 'orphan'; Body = $body; Section = $section })
            $i++
            continue
        }

        $block = New-Object System.Collections.Generic.List[string]
        foreach ($l in $lead) { $block.Add($l) }
        $first = $lines[$i]
        $block.Add($first)
        $name = '__anon'
        $kind = 'string'
        if ($first -match '<(string|plurals|string-array)\s+[^>]*\bname="([^"]+)"') {
            $kind = $Matches[1].ToLowerInvariant()
            $name = $Matches[2]
        }
        if ($first -match '/>' -or $first -match "</$kind>") {
            $i++
        } else {
            $i++
            while ($i -lt $endI) {
                $block.Add($lines[$i])
                if ($lines[$i] -match "</$kind>") { $i++; break }
                $i++
            }
        }
        $resources.Add([pscustomobject]@{
            Name = $name
            Kind = $kind
            Body = (($block -join $nl).TrimEnd() + $nl)
            Section = $section
        })
    }

    $buckets = [ordered]@{}
    foreach ($res in $resources) {
        $stem = Get-TargetStem $res.Section $res.Name
        if (-not $buckets.Contains($stem)) { $buckets[$stem] = New-Object System.Collections.Generic.List[string] }
        $buckets[$stem].Add($res.Body)
    }

    $dir = Split-Path -Parent $Path
    foreach ($stem in $buckets.Keys) {
        $outPath = Join-Path $dir "$stem.xml"
        $sb = New-Object System.Text.StringBuilder
        [void]$sb.Append($header)
        foreach ($b in $buckets[$stem]) {
            [void]$sb.Append($b)
            if (-not $b.EndsWith($nl)) { [void]$sb.Append($nl) }
            [void]$sb.Append($nl)
        }
        [void]$sb.Append($footer)
        $utf8NoBom = New-Object System.Text.UTF8Encoding $false
        [System.IO.File]::WriteAllText($outPath, $sb.ToString(), $utf8NoBom)
        $size = (Get-Item $outPath).Length
        Write-Host ("  wrote {0} ({1} resources, {2} bytes)" -f (Resolve-Path $outPath -Relative), $buckets[$stem].Count, $size)
    }
    return $resources.Count
}

foreach ($rel in @('Common\src\main\res\values\strings.xml', 'Common\src\main\res\values-zh\strings.xml')) {
    $path = Join-Path $Root $rel
    Write-Host "Splitting $rel ..."
    $n = Split-StringsFile $path
    Write-Host "  parsed $n resources"
}
Write-Host 'Done.'
