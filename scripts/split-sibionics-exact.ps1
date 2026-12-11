# Split generated Sibionics exact-algorithm dumps into reviewable files.
# Behavior is unchanged: only file boundaries and file-private -> internal.
# After splitting, run scripts/compress-sibionics-exact.ps1 so dumps land in
# Common/src/exact/java with GENERATED banners (CI verifies -Verify).
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot

function Promote-TopLevelPrivate([string]$line) {
    if ($line -match '^private ') { return ($line -replace '^private ', 'internal ') }
    return $line
}

function Write-Kt([string]$path, [string[]]$body, [string]$package, [string[]]$imports = @()) {
    $dir = Split-Path -Parent $path
    if (-not (Test-Path $dir)) { New-Item -ItemType Directory -Path $dir | Out-Null }
    $out = New-Object System.Collections.Generic.List[string]
    $out.Add('@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")')
    $out.Add('')
    $out.Add("package $package")
    $out.Add('')
    foreach ($imp in $imports) { $out.Add($imp) }
    if ($imports.Count -gt 0) { $out.Add('') }
    foreach ($line in $body) { $out.Add((Promote-TopLevelPrivate $line)) }
    [System.IO.File]::WriteAllLines($path, $out)
}

function Split-ExactFile(
    [string]$source,
    [string]$outDir,
    [string]$package,
    [string]$prefix,
    [string]$corePattern,
    [string[]]$coreImports
) {
    $lines = [System.IO.File]::ReadAllLines($source)
    $firstFrame = -1
    $coreStart = -1
    for ($i = 0; $i -lt $lines.Length; $i++) {
        if ($firstFrame -lt 0 -and $lines[$i] -match '^private class \w+Frame') { $firstFrame = $i }
        if ($coreStart -lt 0 -and $lines[$i] -match $corePattern) { $coreStart = $i }
    }
    if ($firstFrame -lt 0 -or $coreStart -lt 0) {
        throw "Could not find split points in $source (frame=$firstFrame core=$coreStart)"
    }

    $supportEnd = $firstFrame
    while ($supportEnd -gt 0 -and [string]::IsNullOrWhiteSpace($lines[$supportEnd - 1])) { $supportEnd-- }
    $support = $lines[0..($supportEnd - 1)] | Where-Object {
        $_ -notmatch '^@file:Suppress' -and $_ -notmatch '^package ' -and $_ -notmatch '^import '
    }
    Write-Kt (Join-Path $outDir "${prefix}Support.kt") $support $package

    $groups = @()
    $currentName = $null
    $current = New-Object System.Collections.Generic.List[string]
    for ($i = $firstFrame; $i -lt $coreStart; $i++) {
        $line = $lines[$i]
        if ($line -match '^private class (\w+)Frame') {
            if ($currentName) { $groups += @{ Name = $currentName; Lines = $current.ToArray() } }
            $currentName = $Matches[1]
            $current = New-Object System.Collections.Generic.List[string]
        }
        if ($null -eq $currentName) { $currentName = 'Pipeline' ; $current = New-Object System.Collections.Generic.List[string] }
        $current.Add($line)
    }
    if ($currentName) { $groups += @{ Name = $currentName; Lines = $current.ToArray() } }

    foreach ($group in $groups) {
        $name = $group.Name
        $glines = $group.Lines
        if ($name -eq 'Clippingfilter') {
            $header = New-Object System.Collections.Generic.List[string]
            $stepBuckets = @{}
            $inStep = $false
            $stepNo = -1
            foreach ($line in $glines) {
                if ($line -match '^private fun ClippingfilterStep(\d+)') {
                    $inStep = $true
                    $stepNo = [int]$Matches[1]
                    $bucket = [int][Math]::Floor($stepNo / 40)
                    if (-not $stepBuckets.ContainsKey($bucket)) {
                        $stepBuckets[$bucket] = New-Object System.Collections.Generic.List[string]
                    }
                    $stepBuckets[$bucket].Add($line)
                    continue
                }
                if ($inStep -and $line -match '^(private |internal )') {
                    $inStep = $false
                }
                if ($inStep) {
                    $bucket = [int][Math]::Floor($stepNo / 40)
                    $stepBuckets[$bucket].Add($line)
                } else {
                    $header.Add($line)
                }
            }
            Write-Kt (Join-Path $outDir "${prefix}Clipping.kt") $header.ToArray() $package
            foreach ($bucket in ($stepBuckets.Keys | Sort-Object)) {
                $from = $bucket * 40
                $to = $from + 39
                Write-Kt (Join-Path $outDir ("{0}ClippingSteps{1:D2}-{2:D2}.kt" -f $prefix, $from, $to)) $stepBuckets[$bucket].ToArray() $package
            }
        } else {
            Write-Kt (Join-Path $outDir "${prefix}${name}.kt") $glines $package
        }
    }

    $core = $lines[$coreStart..($lines.Length - 1)]
    Write-Kt (Join-Path $outDir "${prefix}Core.kt") $core $package $coreImports
}

$v116a = Join-Path $root 'Common\src\main\java\com\zkcarl\zhitang\drivers\sibionics\v116a\SibionicsExactV116A.kt'
$v115 = Join-Path $root 'Common\src\main\java\com\zkcarl\zhitang\drivers\sibionics\SibionicsExactV115GClip.kt'
$v115Dir = Join-Path $root 'Common\src\main\java\com\zkcarl\zhitang\drivers\sibionics\v115gclip'

Split-ExactFile $v116a (Split-Path $v116a) 'com.zkcarl.zhitang.drivers.sibionics.v116a' 'SibionicsExactV116A' '^internal class SibionicsExactV116ACore' @(
    'import com.zkcarl.zhitang.drivers.sibionics.SibionicsChemicalSignal',
    'import com.zkcarl.zhitang.drivers.sibionics.SibionicsSensorObservation'
)

Split-ExactFile $v115 $v115Dir 'com.zkcarl.zhitang.drivers.sibionics.v115gclip' 'SibionicsExactV115G' '^internal data class ExactV115GClipResult' @()

Remove-Item -LiteralPath $v116a
Remove-Item -LiteralPath $v115
Write-Output 'split complete'
Get-ChildItem (Split-Path $v116a) | Select-Object Name, Length
Get-ChildItem $v115Dir | Select-Object Name, Length
