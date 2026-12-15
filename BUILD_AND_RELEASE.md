# Build and Release

## Requirements

- Windows
- JDK 21
- Gradle wrapper

## Build

```powershell
.\gradlew.bat :app:test
.\gradlew.bat :app:packageMsi
```

## Bundled FFmpeg runtime

Resource processing downloads the FFmpeg LGPL shared Windows x64 release asset `879905491` and verifies SHA-256 `99ff6b9db245cc23ffd4ac0b7e67af5468034fe053df1b2d5a8559f8c999ab3f`. The source build project is [FFmpeg-Builds](https://github.com/FFmpeg-Builds/FFmpeg-Builds); the matching FFmpeg source is pinned to commit [`60a52807d7`](https://github.com/FFmpeg/FFmpeg/commit/60a52807d7). The LGPL v3 license is copied into application resources and remains in the bundled archive. Application notice: `app/src/main/resources/audio/ffmpeg/NOTICE.txt`.

The archive is 83,233,387 bytes and is included in application resources. On first filter-support check, loudness analysis, or DSP playback, Rosavie extracts the executable and required DLLs to `%APPDATA%\Rosavie\audio-tools\ffmpeg-lgpl-20261214`. DSP profiles use the bundled FFmpeg with Java Sound `SourceDataLine`; Standard playback remains on JavaFX. Resource processing requires network access unless the verified archive is already cached at `app\build\ffmpeg-runtime\ffmpeg-lgpl-shared.zip`.

The package name is `Rosavie` 2.0.1. Product identity is `R.O.S.A.V.I.E`, with the tagline `Your music, your moment` and vendor `Bluesky-Ran`. The MSI upgrade UUID remains `179C766F-F233-4FDE-94A0-0E439F96D813` for in-place upgrade compatibility.

## Configuration and signing

Firebase and Google OAuth configuration is optional for local playback and library use. Configure `firebase-config.json` outside the repository before testing account or cloud-sync flows. Never package OAuth client secrets, service-account credentials, private keys, keystores, or signing certificates.

After building, sign the MSI:

```powershell
powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath "<msi-path>"
```

Signing reports `BERHASIL` only when Authenticode status is `Valid`.
