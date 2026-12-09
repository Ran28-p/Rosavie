# Rosavie Project Comparative Audit

Date: 2026-12-08
Scope: Rosavie main project, REA reference tree, Rest reference/recovery tree.

## Evidence boundaries

- Rosavie source: `C:\Users\Rand\Music\Rosavie-Desk\app\src\main\kotlin`.
- REA source: `D:\rea\Auralys-Project\src\main\kotlin`.
- Rest source evidence: `D:\Rest\app\src\main\kotlin` and `D:\Rest\recovered\src\main\kotlin`.
- REA and Rest were read-only references. No files in either project were changed.
- Rest UI is CFR/decompiled output. Its README says it is not asserted compilable or behaviorally equivalent.

## Project status

| Project | Build/source status | Rating |
|---|---|---|
| Rosavie | Active Kotlin Compose Desktop source, tests, Gradle build | Functional |
| REA | Modular Kotlin/Compose skeleton; imported implementations are absent | Prototype |
| Rest | Shipped-artifact decompilation plus partial Kotlin recovery | Evidence-only / Partially Implemented |

## Comparative matrix

| Category | Rosavie | REA | Rest |
|---|---|---|---|
| Feature availability | Broad working surface | Mostly declarations/placeholders | Broad historical behavior, weak source provenance |
| Implementation maturity | Functional | Prototype | Partially Implemented |
| Code quality | Good local boundaries; UI too large | Intended modularity, incomplete | Persistence recovery strong; decompiled UI fragile |
| UI/UX quality | Branded, functional, manually tested | Placeholder navigation | Rich historical UI, unsafe to copy |
| Error handling | Search, playback, library errors handled | Not proven | Strong persistence recovery patterns |
| Performance | Buffering and request generations present | Not proven | Cache and debounced writes evidenced |
| Maintainability | Medium | Low until completed | Low as migration source |

## Playback

Rosavie `MusicPlayback.kt` provides queue mutation, next/previous, seek, async lyrics, stream resolution, position updates, and stale-request protection through `generation`. `StreamAudioPlayer.kt` wraps JavaFX MediaPlayer and cleans temporary files. This is the best active implementation.

Missing or weak: shuffle, repeat modes, volume state, retry/recovery after interruption, persisted queue, and previous-track restart threshold. REA only declares `MediaEngine`, `PlaybackStateHolder`, `Equalizer`, and `CrossfadeManager` in `feature/playback/PlaybackModule.kt`; implementations are absent. Rest settings evidence mentions crossfade, shuffle startup, resume queue, and previous restart, but relevant code is decompiled.

Decision: Keep Rosavie engine and improve queue behavior. Rebuild only behind an interface if audio effects are later required.

## Discovery

Rosavie `YouTubeMusic.kt` implements home sections, songs, albums, artists, playlists, videos, and track expansion through unofficial Innertube. `RosavieApp.kt` adds debounced search, request invalidation, loading, retry, and error states. Spotify public playlist import is implemented by `SpotifyPublicPlaylist.kt` and `SpotifyTrackMatching.kt`, with tests.

Missing: persisted search history, related-track/radio behavior, and richer artist/album identity in `MusicTrack`. REA `NavGraph.kt` contains placeholder search UI. Rest settings contain search/radio flags but no trustworthy migration source.

Decision: Keep Rosavie discovery. Add bounded search history later.

## Library and persistence

Rosavie `SessionLibrary.kt` provides likes, recent tracks, play counts, playlists, settings, schema versioning, atomic replacement, corrupt-file protection, and backup import/export. Existing tests cover persistence, corruption, backups, migration, and playlist CRUD.

Rest recovery provides the strongest persistence patterns: `Store.kt` has bounded play events, backup preview, pre-import snapshots, and retention; `PersistenceScheduler.kt` provides debounced writes and damaged-file recovery; `SafeFile.kt` adds flush and retry behavior. Its mutable singleton and multi-file model should not be copied.

Decision: Merge durability patterns into Rosavie's single-document model.

## UI and system integration

Rosavie `RosavieApp.kt` contains home, search, library, liked, history, playlists, queue drawer, now playing, statistics, settings, lyrics, and Dynamic Island orchestration. `DynamicIslandOverlay.kt`, `WindowsDesktopIntegration.kt`, startup/splash files, and Rovie services are active Rosavie features.

REA navigation and lifecycle show intended modular structure but screens are placeholders. `DatabaseModule.kt` uses Android-specific `androidContext()`. Rest has historical tray, thumb-bar, hotkey, and Windows interop code, but it is decompiled and branded for another product.

Decision: Keep Rosavie visual/system behavior. Extract UI incrementally. Reject direct Windows/native code migration.

## Migration classification

- Adopt patterns: atomic durable writes, backup recovery, pre-import snapshots, bounded history, debounced persistence design.
- Improve: Rosavie persistence durability, queue repeat/shuffle/previous behavior, search history, playback boundary.
- Rebuild: only new queue model and future audio abstraction; no engine replacement now.
- Merge: Rosavie schema/generation logic with Rest persistence safeguards.
- Keep: Rosavie branding, YouTube discovery, Spotify matching, Rovie, Dynamic Island, startup, tray, current tests.
- Reject: REA incomplete modules, Android Room setup, Rest decompiled UI/native code, unproven sync/download/radio migrations.

## Constraints

No paid API, credential, API key, or reference-project branding is introduced. YouTube Music remains unofficial and externally changeable. Playback and network behavior require Windows/manual verification beyond unit tests.

## Reference index and acceptance evidence

- Rosavie: `app/src/main/kotlin/com/blueskyran/rosavie/MusicPlayback.kt`
- Rosavie: `app/src/main/kotlin/com/blueskyran/rosavie/SessionLibrary.kt`
- Rosavie: `app/src/main/kotlin/com/blueskyran/rosavie/YouTubeMusic.kt`
- REA: `src/main/kotlin/com/auralys/desktop/feature/playback/PlaybackModule.kt`
- REA: `src/main/kotlin/com/auralys/desktop/di/AppModule.kt`
- Rest: `recovered/src/main/kotlin/com/auralys/desktop/Store.kt`
- Rest: `recovered/src/main/kotlin/com/auralys/desktop/PersistenceScheduler.kt`
- Rest: `recovered/src/main/kotlin/com/auralys/desktop/SafeFile.kt`

Active-project acceptance requires `./gradlew.bat :app:test` and `./gradlew.bat :app:build`, targeted persistence and queue tests, and manual Windows checks for search, playback, queue, library, backup/restore, tray, and Rovie.

> Reference source trees remain read-only. Paths above are evidence, not migration targets.

## Continued engineering review — 2026-12-08

Source review found and corrected these issues from the previous migration slice:

- Playback history was recorded from Compose state changes, which could conflate recomposition with activity. Recording now comes from `MusicPlayback` lifecycle callbacks and generation guards.
- Shuffle had no restoration path. `PlaybackQueue` now retains original order while shuffle is active and restores it when disabled.
- Backup copies were not explicitly flushed. `SessionLibrary` now forces both temporary data and `.bak` file channels before replacement.
- Queue mutation remains pure-model tested; stale async callbacks remain rejected by `generation`.

Phase 3 implementation:

- `SessionLibraryState` schema v2 adds bounded typed `PlayEvent` records and bounded normalized `searchHistory`.
- `MusicPlayback` emits started, resumed, completed, skipped, and interrupted events once per request generation.
- Search records only after a valid current YouTube Music response. Empty, whitespace-only, and overlong queries are ignored.
- Home UI displays recent searches, supports replay, item deletion, and clear-all. One Rosavie `library.json` remains the storage source.
- `recentTracks` and `playCounts` remain compatibility projections from started events.

Verification:

- `./gradlew.bat :app:test --console=plain`: passed, 35 tests.
- `./gradlew.bat :app:build --console=plain`: passed.
- Runtime Windows playback, YouTube connectivity, tray, mini player, Rovie, and real backup recovery: pending manual verification.

**Status: Phase 1, Phase 2, and Phase 3 implementation complete; Phase 4 low-risk UI extraction started; runtime acceptance remains pending manual Windows verification.**

## Phase 4 UI extraction — first slice

- `AppUiTypes.kt` owns navigation and dialog/settings UI types previously local to `RosavieApp.kt`.
- `Sidebar.kt` owns the sidebar, navigation item rendering, and page icon mapping.
- `RosavieApp.kt` continues to own orchestration, state, callbacks, playback, persistence, tray, Rovie, Firebase, and Dynamic Island integration.
- Verification: `./gradlew.bat :app:test --console=plain` and `./gradlew.bat :app:build --console=plain` passed after Slice 1.
- Phase 4 Slice 2: `QueueDrawer.kt` now owns queue presentation only: current-track indicator, upcoming list and empty state, `LazyColumn` scrolling, play-at-index, move/reorder, remove, clear-upcoming, and close controls. `RosavieApp.kt` retains `PlaybackState`, drawer visibility, and callback wiring; `MusicPlayback.kt` retains all queue mutation and shuffle/repeat behavior.
- Phase 4 Slice 3: `MiniPlayer.kt` now owns the former `PlayerBar` presentation: artwork, track metadata, transport controls, queue toggle, playlist action, progress slider, scrubbing preview, and seek interaction. `RosavieApp.kt` retains playback state, navigation/library state, and callback ownership. `AddToPlaylistButton` and `formatDurationMs` are `internal` presentation helpers to support the extracted component without behavior changes.
- Phase 4 Slice 4: `HomeScreen.kt` owns Home and recommendation-card presentation. `SearchPanel.kt` remains unchanged in scope and is invoked from `HomeScreen`; `RosavieApp.kt` retains global state, orchestration, and callback wiring. Runtime verification is not claimed.
- Verification: source compilation, `:app:test`, and `:app:build` passed after the extraction. The existing warning at `MonthlyWrapped.kt:92` remains a preserved acceptance item and was not suppressed.
- No schema, dependency, branding, or business-logic changes were introduced. Runtime Windows verification remains pending.
