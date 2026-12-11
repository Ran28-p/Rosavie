# Testing

## Automated

Run:

```powershell
.\gradlew.bat :app:test
```

Existing tests cover library persistence, corrupt data, backup and restore, Spotify parsing, lyrics parsing, and playback buffer behavior.

Migration tests cover copying valid legacy data, preserving the original, preferring existing Rosavie data, and keeping corrupt legacy data from affecting new data.
Startup verification covers cold start, startup initialization, splash disposal, and one-time dashboard reveal.

## Runtime verification

Before release, manually verify:

- Application starts and shows the `R.O.S.A.V.I.E` title.
- Search and YouTube playback.
- Spotify public playlist import.
- Liked tracks and local playlists.
- Library migration.
- Lyrics and Dynamic Island.
- Backup and restore.
- MSI install and upgrade from the previous UUID.
