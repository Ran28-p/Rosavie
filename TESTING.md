# Testing

## Automated

Run:

```powershell
.\gradlew.bat :app:test
```

The test suite covers:

- `SessionLibrary`: liked tracks, recents, playlists, search history, persistence, corrupt data, schema migration, backup, and restore.
- Playback: queue repeat modes, shuffle, preferences, sleep timer, playback events, and temporary `.m4a` buffering.
- Network parsing: YouTube API responses, public Spotify embed rows, LRC lyrics, karaoke timing, and lyrics-provider caching.
- Presentation state: theme palette, artwork palette, Dynamic Island settings, and window state tracking.
- Windows overlay geometry and rounded-region calculations.
- Audio settings: equalizer profiles, loudness preference state, and normalization values.

Tests are under `app/src/test/kotlin/com/blueskyran/rosavie`. They do not replace online service, audio-device, Windows installer, or OAuth verification.

## Runtime verification

Before release, manually verify:

- Opening animation, retry, offline continuation, and one-time dashboard reveal.
- Main window resize, minimize, maximize, close-to-tray, tray restore, and application exit.
- Home recommendations, search by songs/albums/artists/playlists/videos, and YouTube playback.
- Seeking, volume, speed, repeat, shuffle, sleep timer, stop-after-current, queue, and playback cleanup.
- Lyrics provider selection, synchronized timing, and Dynamic Island compact/hover/expanded states.
- Theme presets, custom colors, hero backgrounds, overlays, companion artwork, and readable text.
- Public Spotify playlist import, 100-track cap, matching review, and selected-track playback.
- Liked tracks, recents, search history, local playlists, monthly wrapped data, and library migration.
- Email/password Firebase login, Google OAuth, optional cloud sync, and behavior when Firebase is unconfigured.
- Google YouTube liked videos and owned playlists when OAuth is configured.
- Backup export/restore and corrupt-backup handling.
- `:app:packageMsi`, MSI installation, upgrade using UUID `179C766F-F233-4FDE-94A0-0E439F96D813`, and Authenticode signing.
- Branded standalone setup creation with `installer\build-installer.ps1`, installation on Windows x64 without a separate Java installation, and MSI in-place upgrade.
