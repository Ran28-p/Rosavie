# R.O.S.A.V.I.E

Your music, your moment

Developed by Bluesky-Ran. R.O.S.A.V.I.E is a Windows desktop music player with a Blushing Sunset visual identity. It preserves compatible data from older installations during migration.

## Features

- Load YouTube Music home recommendations on startup and search songs, albums, artists, playlists, and videos through the bundled Innertube client.
- Play search and playlist matches as audio with artwork, seeking, a selectable queue, and synchronized lyrics. MP4 audio is buffered to a temporary `.m4a` file for JavaFX; buffers are removed when playback changes or the app closes.
- Import public Spotify playlists without an API key, match their tracks against YouTube Music, review ambiguous matches, and play selected matches through YouTube Music. Imports are limited to 100 tracks; private playlists are not supported.
- Persist liked tracks, recent history, local playlists, playback counts, and app settings under `%APPDATA%\Rosavie\library.json`.
- Export or restore a versioned local library backup from **Pengaturan > Cadangan**.
- Find synchronized lyrics through BetterLyrics, LyricsPlus, then LRCLib; choose the preferred provider in settings.
- Show an always-on-top Dynamic Island with artwork, progress, controls, adjustable width/position, and an optional two-line lyric view.
- Customize gradient presets, hero backgrounds, overlays, accent colors, companion artwork, and language from the appearance settings.
- Sign in to Google for YouTube liked videos and owned playlists, or use optional Firebase email/password and Google authentication for cloud library sync.
- Use Rovie companion states and voice-command integration when the local voice services are configured.
- Adjust the active stream with a real-time 10-band equalizer, persistent presets, and source-backed audio details. Optional EBU R128 normalization uses measured LUFS and a true-peak ceiling; unsupported MP3/FLAC profiles remain unavailable.
- Keep the Downloads screen limited to content from sources that permit saving. Rosavie does not offer a download/export feature for restricted YouTube streams or bypass DRM.

Spotify's public embed metadata, YouTube Music's Innertube interface, and Google YouTube API are external integrations and may change. Errors are shown when a public playlist cannot be read, a track cannot be matched, or an account service is unavailable. Firebase cloud sync is optional; phone synchronization is not implemented in this desktop project.

## Requirements

- Windows
- JDK 21
- Internet access for YouTube Music, Spotify public embeds, artwork, and lyrics

## Firebase configuration

Cloud sync is optional. Copy `app/src/main/resources/firebase-config.example.json` to `%APPDATA%\\Rosavie\\firebase-config.json`, then fill the Firebase project values and Google OAuth desktop client ID.

Never add `firebase-config.json`, `google-services.json`, service-account JSON, OAuth client secrets, private keys, keystores, or signing certificates to Git. A desktop app must not ship an OAuth client secret. Restrict the Firebase API key by application and API where supported, and configure Firebase Authentication and Realtime Database rules before release.

The previously committed OAuth client secret must be revoked and replaced in Google Cloud before launch. Removing it from the current file does not remove it from Git history.

## Run and test

From PowerShell:

```powershell
.\gradlew.bat :app:run
.\gradlew.bat :app:test
```

## Spotify playlist import

Open **Pustaka**, paste a public Spotify playlist URL, and select **Impor & cocokkan**. Rosavie reads the Spotify embed metadata without login or a Client ID, searches YouTube Music for each track, and queues selected matches. Confirm ambiguous results before playback. The Spotify Free tier is supported because Spotify is not used as the audio player.

## Local data and backups

Library data is stored locally in `%APPDATA%\Rosavie\library.json` and written atomically. Use **Pengaturan > Cadangan** to export or restore the library.

## Build the Windows installer

```powershell
.\gradlew.bat :app:packageMsi
powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath ".\app\build\compose\binaries\main\msi\Rosavie-2.0.1.msi"
powershell -ExecutionPolicy Bypass -File .\installer\build-installer.ps1 -MsiPath ".\app\build\compose\binaries\main\msi\Rosavie-2.0.1.msi"
powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath "$env:USERPROFILE\Downloads\Rosavie-Setup-2.0.1.exe"
```

The branded standalone installer is written to `%USERPROFILE%\Downloads\Rosavie-Setup-2.0.1.exe`. It contains the MSI, bundled Java runtime, app resources, and FFmpeg archive. Target computers do not need source code or a separate Java installation. The original MSI remains available for enterprise deployment and in-place upgrades.

Inno Setup 6.7.3 is required to build the branded wizard. Public playlist parsing, online stream availability, and install/upgrade behavior still require validation on a target Windows machine.
