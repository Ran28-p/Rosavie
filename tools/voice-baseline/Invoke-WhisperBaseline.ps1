[CmdletBinding()]
param(
    [Parameter(Mandatory = $true)]
    [ValidateScript({ Test-Path -LiteralPath $_ -PathType Leaf })]
    [string] $Executable,
    [Parameter(Mandatory = $true)]
    [ValidateScript({ Test-Path -LiteralPath $_ -PathType Leaf })]
    [string] $Model,
    [Parameter(Mandatory = $false)]
    [ValidateScript({ Test-Path -LiteralPath $_ -PathType Container })]
    [string] $WavDirectory,
    [Parameter(Mandatory = $false)]
    [ValidateScript({ Test-Path -LiteralPath $_ -PathType Leaf })]
    [string] $Manifest,
    [Parameter(Mandatory = $false)]
    [ValidateRange(1, 100)]
    [int] $Runs = 3,
    [Parameter(Mandatory = $false)]
    [string] $OutputDirectory = (Join-Path $PSScriptRoot 'results'),
    [Parameter(Mandatory = $false)]
    [string] $ExpectedExecutableSha256 = 'a3a3e872029f97448dbdaa133a76a250a9976c04fb0f3d721dbafb57b5b5c348'
)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

function Get-AbsolutePath([string] $Path) {
    return (Resolve-Path -LiteralPath $Path).Path
}

function Test-WakeTranscript([string] $Transcript) {
    return $Transcript -match '^\s*hey[\s,.!\-]+rovie(?=$|[\s,.:;!?\-])'
}

function Get-Percentile([double[]] $Values, [double] $Percentile) {
    if (-not $Values -or $Values.Count -eq 0) { return $null }
    $sorted = $Values | Sort-Object
    $index = [Math]::Ceiling(($Percentile / 100.0) * $sorted.Count) - 1
    $clampedIndex = [Math]::Max(0, [Math]::Min($index, $sorted.Count - 1))
    return [Math]::Round($sorted[$clampedIndex], 2)
}

function Get-LatencyMetrics([object[]] $Items) {
    if (-not $Items -or $Items.Count -eq 0) { return $null }
    $elapsedValues = [double[]]@($Items | ForEach-Object { [double]$_.ElapsedMs })
    $cpuValues = [double[]]@($Items | ForEach-Object { [double]$_.AverageCpuPercentEstimate })
    $memValues = [double[]]@($Items | ForEach-Object { [double]$_.PeakWorkingSetMb })
    $loadValues = [double[]]@($Items | Where-Object { $_.ModelLoadMs -ne $null } | ForEach-Object { [double]$_.ModelLoadMs })
    $decodeValues = [double[]]@($Items | Where-Object { $_.DecodeMs -ne $null } | ForEach-Object { [double]$_.DecodeMs })

    $elapsedMeasure = $elapsedValues | Measure-Object -Average -Minimum -Maximum
    $cpuMeasure = $cpuValues | Measure-Object -Average -Maximum
    $memMeasure = $memValues | Measure-Object -Average -Maximum

    return [pscustomobject]@{
        Count = $Items.Count
        ElapsedMsMedian = (Get-Percentile $elapsedValues 50)
        ElapsedMsP95 = (Get-Percentile $elapsedValues 95)
        ElapsedMsMin = [Math]::Round($elapsedMeasure.Minimum, 2)
        ElapsedMsMax = [Math]::Round($elapsedMeasure.Maximum, 2)
        ElapsedMsAvg = [Math]::Round($elapsedMeasure.Average, 2)
        AverageCpuPercent = [Math]::Round($cpuMeasure.Average, 2)
        MaxCpuPercent = [Math]::Round($cpuMeasure.Maximum, 2)
        PeakWorkingSetMb = [Math]::Round($memMeasure.Maximum, 2)
        ModelLoadMsAvg = if ($loadValues.Count -gt 0) { [Math]::Round(($loadValues | Measure-Object -Average).Average, 2) } else { $null }
        DecodeMsAvg = if ($decodeValues.Count -gt 0) { [Math]::Round(($decodeValues | Measure-Object -Average).Average, 2) } else { $null }
    }
}

function Invoke-WhisperMeasurement([string] $WavPath, [string] $RunType, [int] $RunNumber) {
    $arguments = @(
        '--model', $Model, '--file', $WavPath, '--language', 'en',
        '--threads', '2', '--beam-size', '1', '--best-of', '1',
        '--no-timestamps', '--no-gpu'
    )
    $stopwatch = [System.Diagnostics.Stopwatch]::StartNew()
    $process = New-Object System.Diagnostics.Process
    $process.StartInfo = New-Object System.Diagnostics.ProcessStartInfo
    $process.StartInfo.FileName = (Get-AbsolutePath $Executable)
    $process.StartInfo.Arguments = (($arguments | ForEach-Object {
        if ($_ -match '[\s"]') { '"' + ($_ -replace '"', '\"') + '"' } else { $_ }
    }) -join ' ')
    $process.StartInfo.UseShellExecute = $false
    $process.StartInfo.CreateNoWindow = $true
    $process.StartInfo.RedirectStandardOutput = $true
    $process.StartInfo.RedirectStandardError = $true
    $process.StartInfo.StandardOutputEncoding = [System.Text.Encoding]::UTF8
    $process.StartInfo.StandardErrorEncoding = [System.Text.Encoding]::UTF8
    try {
        if (-not $process.Start()) { throw "Tidak dapat memulai Whisper: $Executable" }
        $stdoutTask = $process.StandardOutput.ReadToEndAsync()
        $stderrTask = $process.StandardError.ReadToEndAsync()

        $peakWorkingSet = 0L
        $totalCpuMilliseconds = 0L
        $timeoutMs = 45000
        while (-not $process.WaitForExit(20)) {
            if ($stopwatch.ElapsedMilliseconds -gt $timeoutMs) {
                if (-not $process.HasExited) { $process.Kill() }
                throw "Whisper melebihi batas waktu 45 detik: $WavPath"
            }
            try {
                $process.Refresh()
                $peakWorkingSet = [Math]::Max($peakWorkingSet, $process.WorkingSet64)
                $totalCpuMilliseconds = [Math]::Max($totalCpuMilliseconds, [int64]$process.TotalProcessorTime.TotalMilliseconds)
            } catch [System.InvalidOperationException] { }
        }
        $stopwatch.Stop()
        [System.Threading.Tasks.Task]::WaitAll(@($stdoutTask, $stderrTask))
        $stdoutRaw = $stdoutTask.Result
        $stderrRaw = $stderrTask.Result

        $transcriptLines = @()
        foreach ($line in ($stdoutRaw -split "`r?`n")) {
            $trimmed = $line.Trim()
            if (-not $trimmed) { continue }
            if ($trimmed -match '^whisper_' -or $trimmed -match 'system_info:') { continue }
            $transcriptLines += $trimmed
        }
        $transcript = ($transcriptLines -join ' ').Trim()

        $modelLoadMs = $null
        $decodeMs = $null
        $combinedOutput = "$stdoutRaw`n$stderrRaw"
        if ($combinedOutput -match 'load time\s*=\s*([0-9.]+)\s*ms') {
            $modelLoadMs = [double]$Matches[1]
        }
        if ($combinedOutput -match '(?:encode|mel|total) time\s*=\s*([0-9.]+)\s*ms') {
            $decodeMs = [double]$Matches[1]
        }

        $exitCode = $process.ExitCode
        $elapsedMs = [Math]::Round($stopwatch.Elapsed.TotalMilliseconds, 2)
        $avgCpuPercent = if ($elapsedMs -gt 0) {
            [Math]::Round(($totalCpuMilliseconds / $elapsedMs) / [Environment]::ProcessorCount * 100, 2)
        } else { 0 }
        if ($exitCode -ne 0) {
            throw "Whisper exit code $exitCode. $stderrRaw"
        }
        return [pscustomobject]@{
            Timestamp = (Get-Date).ToUniversalTime().ToString('o')
            RunType = $RunType
            RunNumber = $RunNumber
            WavPath = $WavPath
            ElapsedMs = $elapsedMs
            AverageCpuPercentEstimate = $avgCpuPercent
            PeakWorkingSetMb = [Math]::Round($peakWorkingSet / 1MB, 2)
            ModelLoadMs = $modelLoadMs
            DecodeMs = $decodeMs
            Transcript = $transcript
            WakeDetected = (Test-WakeTranscript $transcript)
            ExitCode = $exitCode
        }
    } finally {
        if (-not $process.HasExited) { $process.Kill() }
        $process.Dispose()
    }
}

New-Item -ItemType Directory -Path $OutputDirectory -Force | Out-Null
$executablePath = Get-AbsolutePath $Executable
$modelPath = Get-AbsolutePath $Model
$actualHash = (Get-FileHash -LiteralPath $executablePath -Algorithm SHA256).Hash.ToLowerInvariant()
if ($ExpectedExecutableSha256 -and $actualHash -ne $ExpectedExecutableSha256.ToLowerInvariant()) {
    throw "SHA-256 executable tidak cocok. Expected=$ExpectedExecutableSha256 Actual=$actualHash"
}

$allResults = [System.Collections.Generic.List[object]]::new()
$benchmarkWav = $null
if ($Manifest) {
    $manifestPath = Get-AbsolutePath $Manifest
    $manifestRows = Import-Csv -LiteralPath $manifestPath
    $requiredColumns = @('Path', 'ExpectedWake', 'MusicPlaying', 'Label')
    $manifestColumns = @($manifestRows | ForEach-Object { $_.PSObject.Properties.Name } | Select-Object -Unique)
    foreach ($column in $requiredColumns) {
        if ($column -notin $manifestColumns) { throw "Manifest membutuhkan kolom $column." }
    }
    foreach ($row in $manifestRows) {
        if (-not $row.Path) { throw 'Manifest membutuhkan kolom Path.' }
        $expectedWake = $null
        if (-not [bool]::TryParse([string]$row.ExpectedWake, [ref]$expectedWake)) {
            throw "ExpectedWake harus true atau false: $($row.Path)"
        }
        $candidate = if ([System.IO.Path]::IsPathRooted($row.Path)) {
            $row.Path
        } else {
            Join-Path (Split-Path -Parent $manifestPath) $row.Path
        }
        if (-not (Test-Path -LiteralPath $candidate -PathType Leaf)) {
            throw "WAV tidak ditemukan: $candidate"
        }
        if (-not $benchmarkWav) { $benchmarkWav = $candidate }
        for ($run = 1; $run -le $Runs; $run++) {
            $result = Invoke-WhisperMeasurement $candidate 'dataset' $run
            $result | Add-Member -NotePropertyName ExpectedWake -NotePropertyValue $expectedWake
            $result | Add-Member -NotePropertyName MusicPlaying -NotePropertyValue $row.MusicPlaying
            $result | Add-Member -NotePropertyName Label -NotePropertyValue $row.Label
            $allResults.Add($result)
        }
    }
} elseif ($WavDirectory) {
    $files = Get-ChildItem -LiteralPath (Get-AbsolutePath $WavDirectory) -Filter '*.wav' -File
    $benchmarkWav = $files | Select-Object -First 1 -ExpandProperty FullName
    if (-not $benchmarkWav) { throw "Tidak ada file WAV di $WavDirectory" }
} else {
    throw 'Berikan -Manifest untuk metrik wake atau -WavDirectory untuk benchmark latency.'
}

if ($benchmarkWav) {
    for ($run = 1; $run -le $Runs; $run++) {
        $allResults.Add((Invoke-WhisperMeasurement $benchmarkWav 'latency' $run))
    }
}

$timestamp = Get-Date -Format 'yyyyMMdd-HHmmss'
$csvPath = Join-Path $OutputDirectory "whisper-baseline-$timestamp.csv"
$jsonPath = Join-Path $OutputDirectory "whisper-baseline-$timestamp.json"
$allResults | Export-Csv -LiteralPath $csvPath -NoTypeInformation -Encoding UTF8

$datasetRuns = @($allResults | Where-Object { $_.PSObject.Properties.Name -contains 'ExpectedWake' })
$dataset = @($datasetRuns | Where-Object { $_.RunNumber -eq 1 })
$correct = @($dataset | Where-Object { $_.ExpectedWake -eq $_.WakeDetected }).Count
$latencyRuns = @($allResults | Where-Object { $_.RunType -eq 'latency' })
$latencyCold = @($latencyRuns | Where-Object { $_.RunNumber -eq 1 })
$latencyWarm = @($latencyRuns | Where-Object { $_.RunNumber -gt 1 })
$summary = [pscustomobject]@{
    GeneratedAtUtc = (Get-Date).ToUniversalTime().ToString('o')
    ComputerName = $env:COMPUTERNAME
    ProcessorCount = [Environment]::ProcessorCount
    WindowsVersion = [System.Environment]::OSVersion.Version.ToString()
    WindowsBuild = (Get-CimInstance Win32_OperatingSystem).BuildNumber
    PowerShellVersion = $PSVersionTable.PSVersion.ToString()
    Executable = $executablePath
    ExecutableSha256 = $actualHash
    Model = $modelPath
    RunsPerInput = $Runs
    ResultCsv = $csvPath
    DatasetSamples = $dataset.Count
    DatasetRuns = $datasetRuns.Count
    FalseAccepts = @($dataset | Where-Object { -not $_.ExpectedWake -and $_.WakeDetected }).Count
    FalseRejects = @($dataset | Where-Object { $_.ExpectedWake -and -not $_.WakeDetected }).Count
    WakeAccuracy = if ($dataset.Count -gt 0) { [Math]::Round(($correct / $dataset.Count) * 100, 2) } else { $null }
    LatencyCold = Get-LatencyMetrics $latencyCold
    LatencyWarm = Get-LatencyMetrics $latencyWarm
    Measurements = $allResults
}
$summary | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath $jsonPath -Encoding UTF8

Write-Host "CSV:  $csvPath"
Write-Host "JSON: $jsonPath"
Write-Host "Executable SHA-256: $actualHash"
if ($dataset.Count -gt 0) {
    Write-Host "False accepts: $($summary.FalseAccepts)"
    Write-Host "False rejects: $($summary.FalseRejects)"
    Write-Host "Wake accuracy run 1: $($summary.WakeAccuracy)%"
}
foreach ($label in @('LatencyCold', 'LatencyWarm')) {
    $metrics = $summary.$label
    if ($metrics) {
        Write-Host "$label elapsed median/p95: $($metrics.ElapsedMsMedian)/$($metrics.ElapsedMsP95) ms; average CPU: $($metrics.AverageCpuPercent)%"
        Write-Host "$label peak working set: $($metrics.PeakWorkingSetMb) MB; model load avg: $($metrics.ModelLoadMsAvg) ms; decode avg: $($metrics.DecodeMsAvg) ms"
    }
}
Write-Host 'Catatan: elapsed process mencakup startup executable, model initialization, decode, dan shutdown.'
