# Testing

## Automated

Run:

```powershell
.\gradlew.bat :app:test
```

Existing tests cover library persistence, corrupt data, backup and restore, Spotify parsing, lyrics parsing, and playback buffer behavior.

Migration tests cover copying valid legacy data, preserving the original, preferring existing Rosavie data, and keeping corrupt legacy data from affecting new data.
Rovie tests cover exact wake-phrase gating (including Whisper punctuation), rejection of aliases and phrase mentions, English playback commands, direction-over-play priority, negation and lyric rejection, the silence gate, retry with backoff, and music ducking.
The supplied Whisper CLI reports version 1.9.4-dev and its packaged binary is hash-verified. Automated tests do not verify acoustic recognition or microphone hardware.
Manual local Whisper checks decoded the supplied speech sample and synthetic SAPI speech “Hey Rovie, play”; real microphone, noise, and accent behavior still need device testing.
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
- With Rovie disabled, verify microphone capture stays off. Enable it and verify model download, “Hey Rovie” gating, recognized playback commands, disable behavior, and microphone error feedback.
- Verify an English female Windows SAPI voice is selected when installed (en-US preferred); verify a missing English female voice appears as an explicit status error.
- With music playing, say “Hey Rovie” and verify the volume drops while Rovie listens and speaks, then returns to normal. If the silence gate misses quiet speech, lower `FRAME_RMS_THRESHOLD` in `RovieSilenceGate`.
- MSI install and upgrade from the previous UUID.
