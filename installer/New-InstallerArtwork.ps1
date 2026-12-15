[CmdletBinding()]
param (
    [Parameter(Mandatory = $true)]
    [string]$OutputPath,
    [Parameter(Mandatory = $true)]
    [string]$IconPath
)

$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing

$bitmap = $null
$graphics = $null
$gradient = $null
$glow = $null
$line = $null
$nameFont = $null
$taglineFont = $null
$creditFont = $null
$format = $null
$roseBrush = $null
$creamBrush = $null
$mutedBrush = $null
$icon = $null

try {
    $bitmap = New-Object System.Drawing.Bitmap(
        164,
        314,
        [System.Drawing.Imaging.PixelFormat]::Format24bppRgb
    )
    $graphics = [System.Drawing.Graphics]::FromImage($bitmap)
    $graphics.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::AntiAlias
    $graphics.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $graphics.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality

    $bounds = New-Object System.Drawing.Rectangle(0, 0, 164, 314)
    $gradient = New-Object System.Drawing.Drawing2D.LinearGradientBrush(
        $bounds,
        [System.Drawing.Color]::FromArgb(36, 26, 43),
        [System.Drawing.Color]::FromArgb(51, 35, 56),
        90
    )
    $graphics.FillRectangle($gradient, $bounds)

    $glow = New-Object System.Drawing.SolidBrush(
        [System.Drawing.Color]::FromArgb(30, 231, 141, 151)
    )
    $graphics.FillEllipse($glow, -48, -42, 250, 168)

    $icon = [System.Drawing.Image]::FromFile($IconPath)
    $graphics.DrawImage($icon, (New-Object System.Drawing.Rectangle(32, 38, 100, 90)))

    $format = New-Object System.Drawing.StringFormat
    $format.Alignment = [System.Drawing.StringAlignment]::Center

    $nameFont = New-Object System.Drawing.Font(
        'Georgia',
        13,
        [System.Drawing.FontStyle]::Regular,
        [System.Drawing.GraphicsUnit]::Point
    )
    $roseBrush = New-Object System.Drawing.SolidBrush(
        [System.Drawing.Color]::FromArgb(245, 231, 169, 188)
    )
    $graphics.DrawString(
        'R.O.S.A.V.I.E',
        $nameFont,
        $roseBrush,
        (New-Object System.Drawing.RectangleF(8, 151, 148, 28)),
        $format
    )

    $taglineFont = New-Object System.Drawing.Font(
        'Segoe UI',
        8,
        [System.Drawing.FontStyle]::Regular,
        [System.Drawing.GraphicsUnit]::Point
    )
    $creamBrush = New-Object System.Drawing.SolidBrush(
        [System.Drawing.Color]::FromArgb(235, 245, 233, 229)
    )
    $graphics.DrawString(
        'Your music, your moment',
        $taglineFont,
        $creamBrush,
        (New-Object System.Drawing.RectangleF(6, 181, 152, 20)),
        $format
    )

    $line = New-Object System.Drawing.Pen(
        [System.Drawing.Color]::FromArgb(125, 231, 169, 188),
        1
    )
    $graphics.DrawLine($line, 32, 228, 132, 228)

    $creditFont = New-Object System.Drawing.Font(
        'Segoe UI',
        7,
        [System.Drawing.FontStyle]::Regular,
        [System.Drawing.GraphicsUnit]::Point
    )
    $mutedBrush = New-Object System.Drawing.SolidBrush(
        [System.Drawing.Color]::FromArgb(220, 196, 174, 219)
    )
    $graphics.DrawString(
        'BLUESKY-RAN',
        $creditFont,
        $mutedBrush,
        (New-Object System.Drawing.RectangleF(12, 242, 140, 16)),
        $format
    )

    $bitmap.Save($OutputPath, [System.Drawing.Imaging.ImageFormat]::Bmp)
}
finally {
    if ($format) { $format.Dispose() }
    if ($creditFont) { $creditFont.Dispose() }
    if ($taglineFont) { $taglineFont.Dispose() }
    if ($nameFont) { $nameFont.Dispose() }
    if ($mutedBrush) { $mutedBrush.Dispose() }
    if ($creamBrush) { $creamBrush.Dispose() }
    if ($roseBrush) { $roseBrush.Dispose() }
    if ($line) { $line.Dispose() }
    if ($glow) { $glow.Dispose() }
    if ($gradient) { $gradient.Dispose() }
    if ($icon) { $icon.Dispose() }
    if ($graphics) { $graphics.Dispose() }
    if ($bitmap) { $bitmap.Dispose() }
}
