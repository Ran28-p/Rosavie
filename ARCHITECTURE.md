# Architecture

## Runtime

Rosavie is a Kotlin/JVM Compose Desktop application for Windows.

- Entry point: `com.blueskyran.rosavie.MainKt`.
- Window: undecorated, resizable, minimum `960x640`, initial `1344x756`.
- Startup: `OpeningAnimationWindow` then `RosavieStartupHost` and `RosavieApp`.
- UI source: `app/src/main/kotlin/com/blueskyran/rosavie`.
- Build target: Windows MSI only, package version `2.0.1`.

## Main modules

- Navigation and screens: `AppUiTypes`, `HomeScreen`, `SearchScreens`, `LibraryScreens`, `PlaylistScreens`, `SettingsScreen`, `NowPlayingScreen`.
- Theme: `RosavieTheme` and `ThemeSpec` provide preset and user-customizable gradients, hero backgrounds, overlays, colors, and companion artwork.
- Playback: `MusicPlayback`, `PlaybackQueue`, `PlaybackPreferences`, `AudioSettings`, `StreamAudioPlayer`, and `YouTubePlaybackBuffer`.
- Audio processing: JavaFX `AudioEqualizer` applies ten bands to the active player; `FfmpegLoudnessAnalyzer` measures integrated LUFS and true peak from buffered source audio; `FfmpegDspSupport` and `FfmpegPcmAudioPlayer` provide the bundled FFmpeg DSP playback path.
- YouTube Music: `YouTubeMusic` and `YouTubeStreamResolver` use bundled Innertube libraries for home, search, browse, and stream resolution.
- Google YouTube account: `GoogleYouTubeClient` uses desktop OAuth with PKCE for liked videos and owned playlists.
- Spotify: `SpotifyPublicPlaylist` reads public embed metadata; `SpotifyTrackMatching` matches tracks against YouTube Music.
- Lyrics: `LyricsRepository` and `KaraokeLyrics` parse and display synchronized lyrics.
- Local state: `SessionLibrary` stores liked tracks, recents, playlists, settings, play counts, playback events, and search history.
- Cloud sync: `FirebaseSync` supports optional email/password and Google sign-in plus Realtime Database state sync.
- Windows integration: `WindowController`, `WindowsDesktopIntegration`, `WindowsOverlayInterop`, and `DynamicIslandOverlayCompose` provide window controls, tray behavior, and the always-on-top player overlay.
- Visual companion: `CompanionBlock` renders built-in or user-selected Rovie artwork and voice-state bubbles.

## Data flow

1. `MainKt` creates the window, tray integration, and opening animation.
2. `RosavieApp` creates `SessionLibrary`, YouTube Music, Spotify, playback, lyrics, Firebase, and Google YouTube clients.
3. UI actions update `SessionLibrary`; its state is persisted atomically to `library.json`.
4. Playback resolves YouTube metadata and streams through a temporary JavaFX-compatible `.m4a` buffer.
5. Audio settings are persisted in the existing library settings map. JavaFX equalizer changes apply without replacing the active player or queue.
6. FFmpeg analyzes the buffered source when available. Loudness normalization uses measured integrated LUFS and true peak, with a -1 dBTP ceiling; stream metadata remains the authority for format, bitrate, sample rate, and known bit depth.
7. Optional authenticated cloud sync pushes the local library state to the configured Firebase Realtime Database. Firebase authentication tokens are sent to Google/Firebase endpoints and stored locally in the DPAPI-protected session bundle.

The current extractor requests MP4 audio and the playback buffer rejects other MIME types. MP3 320 kbps and FLAC profiles are unavailable unless both source and playback decoder support them. Rosavie does not upsample or infer bit depth from AAC metadata.

## Persistence and compatibility

- Library state: `%APPDATA%\\Rosavie\\library.json`; schema version `2`, with legacy schema version `1` migrated on load.
- Monthly listening statistics: `%APPDATA%\\Rosavie\\monthly-listening.json`.
- OAuth/Firebase session bundle: `%APPDATA%\\Rosavie\\auth-session.dat`; Windows builds protect it with DPAPI. Do not treat this as portable backup data.
- Firebase configuration: `%APPDATA%\\Rosavie\\firebase-config.json`; it is read locally and is not application state.
- Lyrics disk cache: `%APPDATA%\\Rosavie\\lyrics-cache`.
- User theme assets: `%APPDATA%\\Rosavie\\themes\\uploads`.
- Temporary playback and export data: `%TEMP%\\rosavie-playback` and `%TEMP%\\rosavie-export-temp`; export output is selected by the user, with the default folder `%USERPROFILE%\\Music\\Rosavie`.
- Optional Discord Rich Presence uses local Discord IPC and may expose the current track to Discord when enabled.
- Historical reverse-engineering material remains under `reference` and is not application runtime.
