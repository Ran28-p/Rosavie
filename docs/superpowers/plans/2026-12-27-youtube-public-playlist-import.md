# YouTube Public Playlist Import Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task.

**Goal:** Import public YouTube playlists into local Rosavie playlists without Google login or API keys.

**Architecture:** Add a small HTTP/parser client beside `SpotifyPublicPlaylistClient`. Extend the existing Pustaka screen with an inline card below Spotify; `RosavieApp` owns async state and saves the returned `MusicTrack` list through `SessionLibrary`.

**Tech Stack:** Kotlin/JVM, Java `HttpClient`, kotlinx serialization already used by the app, Compose Material 3, kotlin.test, Gradle.

**Spec:** `docs/superpowers/specs/2026-12-27-youtube-public-playlist-import-design.md`

## Tasks

- [ ] Add `YouTubePublicPlaylistTest.kt` with failing tests for valid URL parsing, invalid hosts/paths, JSON conversion, invalid items, 100-item cap, and empty playlist failure.
- [ ] Add `YouTubePublicPlaylist.kt` implementing `YouTubePublicPlaylistClient`, `parsePlaylistId`, `parsePlaylistJson`, and `importPlaylist`; use IO dispatching and reject non-2xx/empty results.
- [ ] Run `./gradlew.bat :app:test --tests '*YouTubePublicPlaylistTest'` and confirm parser tests pass.
- [ ] Extend `SpotifyLibraryScreen` with YouTube URL/busy/progress/message/error parameters and a public-import card directly below Spotify.
- [ ] Add YouTube client state and import callback in `RosavieApp`; save imported tracks as `LocalMusicPlaylist` and surface failures without changing Google login state.
- [ ] Audit active source files for `1.9.7`, update only active version/About references to `2.0.1`, then run `./gradlew.bat :app:test`.
- [ ] Verify edited files, `git diff --check`, and repository status; preserve the pre-existing `.gitignore` change.

## Review focus

- URL parsing must not accept arbitrary hosts or non-playlist paths.
- JSON parsing must ignore unavailable/private items and reject a playlist with no usable tracks.
- Import must not invoke OAuth or persist credentials.
- The 100-track cap must apply after filtering invalid items.
- Error/cancellation handling must match existing coroutine patterns.
