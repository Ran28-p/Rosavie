# Rosavie Feature Migration Plan

## Goal

Improve Rosavie using verified patterns from REA and Rest without copying incomplete code, decompiled code, branding, or unsafe dependencies.

## Phase order

### Phase 0 — Documentation

Create and maintain `PROJECT_COMPARATIVE_AUDIT.md` and this plan. Record source references, decisions, risks, and test evidence.

### Phase 1 — Fundamental persistence

Target: `app/src/main/kotlin/com/blueskyran/rosavie/SessionLibrary.kt`.

Implement:

- atomic replacement with flush and retry;
- `.bak` recovery without overwriting unreadable source;
- pre-import snapshot with bounded retention;
- explicit backup validation before mutation;
- tests for damaged files, backup recovery, import snapshot, and cleanup.

Keep one Rosavie `library.json` document. Do not copy Rest's seven-file mutable singleton model.

### Phase 2 — Queue correctness

Target: `MusicPlayback.kt` and new pure queue tests.

Implement a small Rosavie-owned queue model with:

- repeat off/all/one;
- shuffle preserving current track;
- previous restart threshold;
- stable current-index updates after move/remove;
- deterministic tests without network or JavaFX.

Keep `generation` stale-callback protection.

### Phase 3 — Library history and search history

Add bounded play events and bounded, deduplicated search history to Rosavie schema. Migrate old documents without data loss. Keep existing recent-track UI compatibility.

### Phase 4 — UI extraction

Split `RosavieApp.kt` incrementally into state, navigation, screen, and component files. Do not alter branding or visual tokens. Add UI tests only where the current environment supports them.

### Phase 5 — Audio boundary

Only after queue tests pass, introduce an internal `AudioPlayer` boundary around `StreamAudioPlayer`. Add retry/interruption handling before considering volume, crossfade, or equalizer.

## Explicit decisions

| Feature | Decision | Reason |
|---|---|---|
| YouTube discovery | Keep | Rosavie is functional and tested at parser/service boundaries |
| Spotify public import | Keep | Working without login/API key; matching is tested |
| Library persistence | Improve/Merge | Rest has stronger recovery patterns |
| Queue | Improve/Rebuild | Rosavie lacks repeat/shuffle semantics |
| REA Koin/Room | Reject | Incomplete and Android-specific setup |
| Rest decompiled UI/native code | Reject | Provenance and compile safety insufficient |
| Radio/recommendations | Defer | No stable implementation or acceptance criteria |
| Offline downloads | Reject for now | Legal, stream, and storage behavior not proven |
| Cloud sync expansion | Defer | Existing Firebase path needs separate conflict audit |

## Risks and mitigation

- Schema corruption: versioned migration, atomic writes, `.bak`, and import snapshots.
- Async playback races: preserve `generation`, test queue transitions.
- Network instability: preserve loading/error/retry states; do not claim offline playback.
- UI regression: extract incrementally and run existing tests after each slice.
- External protocol changes: isolate unofficial YouTube client and report runtime failures.
- Windows lifecycle: manual test JavaFX, tray, startup, and close behavior on target Windows.

## Acceptance criteria

1. `./gradlew.bat :app:test` passes.
2. `./gradlew.bat :app:build` passes.
3. Existing library, playlist, backup, lyrics, Spotify, Rovie, and buffer tests remain green.
4. New persistence tests prove backup recovery, durable write behavior, damaged-file retention, and pre-import snapshot retention.
5. New queue tests prove repeat, shuffle, previous, move, remove, and completion behavior.
6. Manual verification confirms search, YouTube playback, seek, queue controls, playlist persistence, backup/restore, navigation, tray, and Rovie.
7. No active Rosavie source or documentation introduces REA/Rest author or branding, Auralys compatibility identifiers, secrets, or paid services.

## Implementation log

- Phase 0: complete.
- Phase 1: implemented and verified by `SessionLibraryTest`.
- Phase 2: implemented and verified by `PlaybackQueueTest`; integrated into `MusicPlayback`.
- Phase 3: implemented in Rosavie schema v2. `PlayEvent` is bounded to 15,000 records, typed as started/resumed/completed/skipped/interrupted, and emitted from `MusicPlayback` generation-guarded lifecycle callbacks. `searchHistory` is bounded to 50 normalized, case-insensitive deduplicated entries with item/all deletion and persistent UI display. Legacy schema v1 remains readable through default fields.
- Phase 3 verification: `:app:test` and `:app:build` pass. Search/network playback event delivery, close/reopen persistence, and corrupted-file recovery are unit-covered where deterministic; Windows YouTube and shell integration remain manual.
- Phase 4 Slice 1: low-risk UI extraction completed. `AppPage`, `PlaylistDialogState`, and `SettingsTab` moved to `AppUiTypes.kt`; `Sidebar`, `NavigationItem`, and `iconFor` moved to `Sidebar.kt`. RosavieApp orchestration and callback contracts remain unchanged. Tests and build pass.
- Phase 4 Slice 2: `QueueDrawer` moved to `QueueDrawer.kt`. Queue presentation includes current-track indicator, upcoming queue empty state, scrollable list, play-at-index, move up/down, remove, clear-upcoming, and close controls. Queue state and playback callbacks remain owned by RosavieApp/MusicPlayback; no queue business logic or shuffle/repeat rules moved. Tests and build pass.
- Phase 4 Slice 3: `PlayerBar` moved and renamed to `MiniPlayer` in `MiniPlayer.kt`. Presentation includes artwork, metadata/error, previous/play/pause/next, queue toggle, playlist action, progress display, scrubbing preview, and seek interaction. Playback state and callback wiring remain owned by RosavieApp/MusicPlayback; transient scrubbing state remains local to MiniPlayer. Tests and build pass.
- Phase 4 Slice 4: `HomeScreen` and `HomeResultCard` moved to `HomeScreen.kt`. `SearchPanel` remains the search-active presentation and is invoked by the extracted Home boundary; global state, orchestration, and callback ownership remain in `RosavieApp.kt`. No runtime verification is claimed; Windows runtime acceptance remains manual.
- Phase 4 Slice 5: `RosavieApp.kt` reduced from 1,973 to about 790 lines by moving top-level helper composables, unchanged apart from visibility, into `SearchScreens.kt` (currently unused `SearchHeader` and `SearchScreen`), `TrackComponents.kt` (`InputField`, `ActionButton`, `SearchChip`, `TrackRow`, `SearchResultRow`), `LibraryScreens.kt` (`SpotifyLibraryScreen`, `SessionTracksScreen`, `EmptyLibraryScreen`, `DownloadsScreen`, `StatisticsScreen`, `StorageErrorBanner`), and `PlaylistScreens.kt` (`AddToPlaylistButton`, `PlaylistEditorDialog`, `PlaylistDetailScreen`, `MultiSelectActionBar`, `DeletePlaylistDialog`). Island setting parsers moved to `IslandSettings.kt`; Rovie command execution and the status indicator moved to `RovieIntegration.kt`; the duplicated email and Google sign-in sync sequence is now one local `completeSignIn`. The `RosavieApp` composable still owns all state; moving that state into holder classes is the next step. Compose files were not compiled in the authoring environment, so run `gradlew.bat :app:test` and a manual Windows smoke test.
- Phase 4 remaining: dialog extraction and manual Windows runtime verification for Home, queue, MiniPlayer, playback, tray, Rovie, and Dynamic Island.
