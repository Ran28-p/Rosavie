# Changelog

## 2026-12-27

- Audited project documentation and added `PRIVACY_POLICY.md`, `TERMS_OF_SERVICE.md`, and `DOCUMENTATION_AUDIT.md`.
- Clarified local storage paths, OAuth credential storage, cloud-sync behavior, third-party services, and data deletion limits.

## 2.0.1

- Prepared Windows MSI release 2.0.1.

## Unreleased

- Updated the bundled FFmpeg LGPL Windows x64 runtime to the 2026-12-18 build and pinned it by checksum for resource processing.
- Added a persistent real-time 10-band equalizer, source-backed audio quality details, and optional EBU R128 loudness normalization with true-peak protection.
- Split the large app screen implementation into focused search, track, library, playlist, and island settings modules. Behavior is unchanged.
- Fixed garbled characters in the UI (sync status ellipsis, em dash, bullet, and the three-dot menu hint).
- Rovie is now English-only: commands (play, pause, next, previous, now playing) and spoken replies are English, and Whisper always runs with `--language en`. The spoken reply uses an English female Windows voice (en-US preferred).
- Rovie parser rewritten: direction words win over play ("play the previous song" is previous), negations are rejected, and a command must start the phrase, so lyrics heard from speakers do not trigger it.
- Wake phrase now accepts Whisper punctuation such as "Hey, Rovie.". The wake transcript is reused for the command, which removes one Whisper run per wake.
- Added a silence gate so silent clips never reach Whisper (less CPU, fewer hallucinated wake phrases).
- A single audio or recognition failure no longer stops Rovie; it retries with backoff and stops with an error after five consecutive failures.
- Music volume is lowered while Rovie waits for a command and while it speaks.
- Set visible product identity to `R.O.S.A.V.I.E` with tagline `Your music, your moment`.
- Added `Bluesky-Ran` as vendor and developer attribution.
- Added centralized Blushing Sunset color tokens.
- Consolidated library storage under `%APPDATA%\Rosavie`.
- Updated Dynamic Island, window, settings, backup, and playback labels.
- Added Rovie status and privacy documentation in Settings.
- Added tested text command parsing for Rovie playback actions.
- Added Rovie command execution controls and About settings.
- Replaced application icon and logo assets with Blushing Sunset artwork.
- Added a cinematic Canvas-based startup splash with animated R, glow, particles, brand reveal, and dashboard transition.
- Added bounded startup initialization with retry and offline continuation.
- Preserved the existing MSI upgrade UUID.
- Migrated source package to `com.blueskyran.rosavie`.
- Renamed active source identifiers to Rosavie and removed obsolete compatibility aliases.
- Added Windows tray and close-to-tray behavior.
- Added Windows startup registration controls.
- Added Ambient Mode controls for Now Playing.
- Added local Faster-Whisper wake phrase capture and F5-TTS response service.
- Added Windows reduced-motion startup detection and adjustable startup speed.
