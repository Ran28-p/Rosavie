# Monthly Wrapped Hybrid Design

**Date:** 2026-12-27
**Status:** Awaiting approval

## Goal

Expose the existing monthly listening statistics as a polished hybrid experience: a practical dashboard with an optional full-screen story mode. Users can understand their month quickly, then browse a more visual narrative without leaving Rosavie.

## Existing context

`MonthlyWrapped.kt` already provides:

- `MonthlyListeningStore.report(YearMonth)`
- total listening seconds
- qualified play count
- top five songs
- top ten artists
- daily activity
- mood classification
- persisted local data at `%APPDATA%\\Rosavie\\monthly-listening.json`

The statistics engine and its persistence tests are already present. The missing piece is user-facing navigation and UI. The implementation must not modify `MonthlyWrapped.kt` or the existing storage schema.

## Scope

### Dashboard

Add a `MONTHLY_WRAPPED` application page and a navigation entry. The dashboard shows:

- current report month
- previous/next month controls, with next disabled for future months
- empty state when the selected month has no qualified plays
- total listening time
- qualified play count
- top song with artwork when available
- top artist
- mood hashtag
- daily activity visualization
- `View full story` action when report data exists

The dashboard uses the active Rosavie theme and existing Compose/Material components. It must remain usable in the current resizable desktop window.

### Story mode

Open story mode from the dashboard as an in-app overlay or dedicated page state. It contains one focused card at a time with progress indicators and previous/next controls.

Story sequence:

1. Intro: `Your [month] in music`
2. Listening total and qualified plays
3. Top song
4. Top artist
5. Mood hashtag
6. Most active listening day and activity pattern
7. Closing card with a play action for the top songs

The story must support mouse controls, keyboard left/right navigation, Escape/back navigation, and a visible close/back action. The final play action queues the report's top songs and navigates to `NOW_PLAYING` using existing playback APIs.

### Empty and partial data

- No report data: show a clear empty state and do not offer story mode.
- Report with listening time but no qualified play: show available totals but omit ranking claims and keep story mode unavailable.
- Missing artwork: use the existing artwork fallback rather than adding a new image dependency.
- Missing mood signal: show the existing `#UNDEFINED` value with neutral copy.

## Out of scope

- Changes to `MonthlyWrapped.kt`, `MonthlyListeningStore`, tracker thresholds, mood classification, or JSON schema.
- Cloud synchronization of wrapped data.
- Image export, social sharing, or clipboard rendering.
- Yearly Wrapped.
- New analytics or privacy telemetry.
- New third-party dependencies.

## Integration points

- Add `AppPage.MONTHLY_WRAPPED` to the existing page enum.
- Add the page to the existing sidebar/navigation model.
- Instantiate `MonthlyListeningStore(defaultWrappedPath())` once at app scope and read the selected report through Compose state.
- Refresh the displayed report after the tracker records a new session, using the tracker callback or an equivalent existing state trigger.
- Reuse existing `MusicTrack`, artwork loading, playback queue, theme, and navigation patterns.

The store instance must be stable for the lifetime of the app window. Report reads must not run on every recomposition without a state key or explicit refresh trigger.

## Acceptance criteria

1. A user can open Monthly Wrapped from the main navigation.
2. The current month renders the existing report data without changing its values.
3. A user can browse available prior months and cannot navigate into a future month with fabricated data.
4. The dashboard displays the specified summary sections and a usable empty state.
5. `View full story` opens the seven-card story sequence.
6. Story progress, previous/next, Escape/back, and close controls work.
7. The final story action queues top songs through existing playback behavior.
8. Artwork fallback, missing mood, and partial data do not crash or produce misleading claims.
9. Existing theme styling is respected at normal and narrow desktop window sizes.
10. Unit tests cover report-to-view-model formatting, month navigation boundaries, empty/partial states, and story progression.
11. Existing test suite remains green.

## Implementation notes

Keep the feature split into small units:

- report/view-model formatting helpers with unit tests
- dashboard composable
- story state and story composable
- navigation and playback wiring

Do not add a second persistence layer or duplicate listening aggregation logic.

## Confirmed decisions

- Story mode is an in-app state rather than a separate OS window.
- The dashboard is the default Monthly Wrapped surface; story mode is opt-in.
- The current month is always the initial selection. If it has no data, keep the current month selected and show the empty state rather than automatically switching months.
- Story cards use existing artwork and theme primitives instead of custom media assets.
