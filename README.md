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
- Use optional English-only Rovie voice controls (play, pause, next, previous, now playing) with a local “Hey Rovie” wake check, wake-gated command recognition, music ducking, and an English female Windows voice for replies.
- Keep the Downloads screen limited to content from sources that permit saving. Rosavie does not offer a download/export feature for restricted YouTube streams or bypass DRM.

Spotify's public embed metadata and YouTube Music's Innertube interface are unofficial and may change. Errors are shown when a public playlist cannot be read or a track cannot be matched. Phone synchronization is not available without a compatible companion app/protocol.

## Requirements

- Windows
- JDK 21
- Internet access for YouTube Music, Spotify public embeds, artwork, and lyrics
- A microphone and internet access for the one-time ~57 MiB Whisper model download when Rovie is enabled

Rovie stays disabled until enabled in **Pengaturan > Rovie**. Audio and recognition stay local; enabling Rovie downloads and hash-verifies a multilingual Whisper model to `%LOCALAPPDATA%\Rosavie\voice`. Rovie understands English only. Speech output uses an installed English female Windows voice (en-US preferred) and reports an explicit error when none is installed. Model and TTS errors appear in settings; no paid AI API is required. The bundled Whisper CLI and downloaded model use MIT terms; the license notice is in `app/src/main/resources/rovie/WHISPER_CPP_LICENSE.txt`.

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
```

The MSI is written to `app\build\compose\binaries\main\msi\Rosavie-1.9.7.msi`.

Sign the MSI with `sign.ps1` after building. Public playlist parsing, online stream availability, and install/upgrade behavior still require validation on a target Windows machine.
