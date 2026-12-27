# Build and Release

## Requirements

- Windows
- JDK 21
- Gradle wrapper
- Inno Setup 6.7.3 to build the branded standalone installer

## Build

```powershell
.\gradlew.bat :app:test
.\gradlew.bat :app:packageMsi
powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath ".\app\build\compose\binaries\main\msi\Rosavie-2.0.1.msi"
powershell -ExecutionPolicy Bypass -File .\installer\build-installer.ps1 -MsiPath ".\app\build\compose\binaries\main\msi\Rosavie-2.0.1.msi"
powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath "$env:USERPROFILE\Downloads\Rosavie-Setup-2.0.1.exe"
```

The standalone `Rosavie-Setup-2.0.1.exe` wraps the signed MSI in a branded wizard. The MSI bundles the application, Java runtime, resources, and FFmpeg archive; target computers do not need source code or a separate Java installation. The setup requires Windows x64, Windows Installer, and administrator approval. The existing MSI upgrade UUID remains unchanged.

The setup defaults to `%USERPROFILE%\Downloads`. Build from an existing MSI with:

```powershell
powershell -ExecutionPolicy Bypass -File .\installer\build-installer.ps1 -MsiPath "<msi-path>" -OutputDirectory "<output-directory>"
```

Inno Setup is available through:

```powershell
winget install --id JRSoftware.InnoSetup --exact
```

## Bundled FFmpeg runtime

Resource processing downloads the FFmpeg LGPL shared Windows x64 release archive from [FFmpeg-Builds](https://github.com/FFmpeg-Builds/FFmpeg-Builds/releases/download/latest/ffmpeg-master-latest-win64-lgpl-shared.zip) and verifies SHA-256 `c33b3935724cf1b1b8fe8259d8a0f3474f6a0fcc2ffbc6f21b6943da0375943b`. The archive contains FFmpeg `N-130238-gbd505dec27-20261218`, built from source commit [`bd505dec27`](https://github.com/FFmpeg/FFmpeg/commit/bd505dec27). The LGPL v3 license is copied into application resources and remains in the bundled archive. Application notice: `app/src/main/resources/audio/ffmpeg/NOTICE.txt`.

The archive is 83,112,744 bytes and is included in application resources. On first filter-support check, loudness analysis, or DSP playback, Rosavie extracts the executable and required DLLs to `%APPDATA%\Rosavie\audio-tools\ffmpeg-lgpl-20261218`. DSP profiles use the bundled FFmpeg with Java Sound `SourceDataLine`; Standard playback remains on JavaFX. Resource processing requires network access unless the verified archive is already cached at `app\build\ffmpeg-runtime\ffmpeg-lgpl-shared.zip`.

The package name is `Rosavie` 2.0.1. Product identity is `R.O.S.A.V.I.E`, with the tagline `Your music, your moment` and vendor `Bluesky-Ran`. The MSI upgrade UUID remains `179C766F-F233-4FDE-94A0-0E439F96D813` for in-place upgrade compatibility.

## Configuration and signing

Firebase and Google OAuth configuration is optional for local playback and library use. Configure `firebase-config.json` outside the repository before testing account or cloud-sync flows. Never package OAuth client secrets, service-account credentials, private keys, keystores, or signing certificates.

Sign the MSI before wrapping it, then sign the standalone setup:

```powershell
powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath "<msi-path>"
powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath "$env:USERPROFILE\Downloads\Rosavie-Setup-2.0.1.exe"
```

Signing reports `BERHASIL` only when Authenticode status is `Valid`.
