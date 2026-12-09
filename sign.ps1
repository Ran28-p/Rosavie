param (
    [Parameter(Mandatory=$true)]
    [string]$FilePath
)

$Thumbprint = "79C4C2BDA8BDA11D2C6848013E72B9ED8F50DE05"
$cert = Get-ChildItem -Path "Cert:\CurrentUser\My\$Thumbprint" -ErrorAction SilentlyContinue

if (-not $cert) {
    Write-Error "Sertifikat Bluesky tidak ditemukan di CurrentUser\My!"
    exit 1
}

if (-not (Test-Path $FilePath)) {
    Write-Error "File target tidak ditemukan: $FilePath"
    exit 1
}

$sig = Set-AuthenticodeSignature -FilePath $FilePath -Certificate $cert
if ($sig.Status -eq "Valid") {
    Write-Output "BERHASIL: $FilePath telah ditandatangani (Status: Valid)."
} else {
    Write-Error "GAGAL menandatangani file. Status: $($sig.Status)"
    exit 1
}
