[CmdletBinding()]
param (
    [string]$MsiPath = (Join-Path $env:USERPROFILE 'Downloads\Rosavie-2.0.1.msi'),
    [string]$OutputDirectory = (Join-Path $env:USERPROFILE 'Downloads')
)

$ErrorActionPreference = 'Stop'
$repositoryRoot = Split-Path -Parent $PSScriptRoot
$msi = Get-Item -LiteralPath $MsiPath -ErrorAction Stop
$outputDirectory = [System.IO.Path]::GetFullPath($OutputDirectory)
$outputFile = Join-Path $outputDirectory 'Rosavie-Setup-2.0.1.exe'

if (Test-Path -LiteralPath $outputFile) {
    throw "Output already exists; move or remove it before rebuilding: $outputFile"
}

$compiler = (Get-Command ISCC.exe -ErrorAction SilentlyContinue).Source
if (-not $compiler) {
    $candidates = @(
        (Join-Path ${env:ProgramFiles(x86)} 'Inno Setup 6\ISCC.exe'),
        (Join-Path $env:ProgramFiles 'Inno Setup 6\ISCC.exe'),
        (Join-Path $env:LOCALAPPDATA 'Programs\Inno Setup 6\ISCC.exe')
    )
    $compiler = $candidates | Where-Object { Test-Path -LiteralPath $_ } | Select-Object -First 1
}
if (-not $compiler) {
    throw 'Inno Setup 6.7.3 is required. Install it with: winget install --id JRSoftware.InnoSetup --exact'
}

if (-not (Test-Path -LiteralPath $outputDirectory -PathType Container)) {
    New-Item -ItemType Directory -Path $outputDirectory -Force | Out-Null
}

$artwork = Join-Path $env:TEMP ("Rosavie-Setup-{0}.bmp" -f [guid]::NewGuid().ToString('N'))
$artworkScript = Join-Path $PSScriptRoot 'New-InstallerArtwork.ps1'
$icon = Join-Path $repositoryRoot 'app\src\main\resources\branding\rosavie-icon.png'
$setupScript = Join-Path $PSScriptRoot 'Rosavie-Setup.iss'

try {
    & $artworkScript -OutputPath $artwork -IconPath $icon

    $arguments = @(
        "/DSourceMsi=$($msi.FullName)",
        "/DOutputDir=$outputDirectory",
        "/DWizardArtwork=$artwork",
        $setupScript
    )
    & $compiler @arguments
    if ($LASTEXITCODE -ne 0) {
        throw "Inno Setup compilation failed with exit code $LASTEXITCODE."
    }

    if (-not (Test-Path -LiteralPath $outputFile -PathType Leaf)) {
        throw "Installer output was not created: $outputFile"
    }

    Get-Item -LiteralPath $outputFile | Select-Object FullName, Length, LastWriteTime
}
finally {
    if (Test-Path -LiteralPath $artwork) {
        Remove-Item -LiteralPath $artwork -Force
    }
}
