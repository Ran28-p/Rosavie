# Architecture

## Current structure

- UI: Compose Desktop in `app/src/main/kotlin/com/blueskyran/rosavie`.
- Theme: `RosavieTheme.kt` provides the Blushing Sunset palette.
- Playback: `MusicPlayback`, `StreamAudioPlayer`, and `YouTubePlaybackBuffer`.
- YouTube data: `YouTubeMusic` and `YouTubeStreamResolver`.
- Lyrics: `LyricsRepository`.
- Spotify: `SpotifyPublicPlaylist` and `SpotifyTrackMatching`.
- Persistence: `SessionLibrary`.
- Synchronization: `FirebaseSync`.
- Windows overlay: `DynamicIslandOverlay`.

## Application identity

The active source namespace is `com.blueskyran.rosavie`. Historical reverse-engineering material stays under `reference` and is not part of the application runtime.
