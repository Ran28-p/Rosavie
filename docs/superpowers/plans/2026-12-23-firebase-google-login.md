# Firebase Google Login Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Make the existing Google login button authenticate through Firebase Auth without requiring a separate YouTube login.

**Architecture:** Reuse `FirebaseSync.signInWithGoogle()` (loopback OAuth + PKCE and Firebase token exchange), already present. Store configuration in `%APPDATA%\Rosavie\firebase-config.json`; retain YouTube sign-in as a separate feature. No OAuth secrets are bundled.

**Tech Stack:** Kotlin/JVM 21, Compose Desktop, Ktor 3.6.0, JUnit.

**Spec:** Approved in conversation: Google button signs into Firebase only; user supplies Firebase API key, project ID, and Desktop OAuth client ID in the existing config file.

## Files
- `app/src/main/kotlin/com/blueskyran/rosavie/RosavieApp.kt` — route Google button to Firebase OAuth and persist Firebase session.
- `app/src/main/kotlin/com/blueskyran/rosavie/AuthUi.kt` — remove misleading inline client-ID entry and make Google action Firebase-specific.
- `app/src/main/resources/firebase-config.example.json` — describe required vs optional values without embedding credentials.
- Existing targeted tests — add a focused wiring/config test if supported by current patterns; do not add network-dependent tests.

## Tasks
- [ ] Verify the pending karaoke Gradle process/result; rerun targeted tests if the process is stale, then run `git diff --check`.
- [ ] Update the Google button callback to call `firebase.signInWithGoogle()` and `completeSignIn`; do not call `googleYouTube.signIn()` in this path. Keep YouTube sign-in available only through its own control.
- [ ] Remove Google client-ID editing from the Firebase login dialog; use configured `googleClientId` only and clarify the button copy.
- [ ] Clarify config example: `apiKey`, `projectId`, and `googleClientId` required for Google Firebase login; `databaseUrl` only required for cloud sync. Preserve the existing `%APPDATA%` path.
- [ ] Run relevant unit tests and `git diff --check`; report that real Google/Firebase sign-in still requires user-provided configuration and cannot be proven without it.

## Verification
Run the focused test suite using `./gradlew.bat :app:test --tests com.blueskyran.rosavie.MusicPlaybackTest --tests com.blueskyran.rosavie.KaraokeToggleTest --tests com.blueskyran.rosavie.PitchSpeedFilterTest --no-daemon --console=plain` and require exit code 0. Run `git diff --check` and require no output.

## Review Focus
- Google Firebase sign-in succeeds without YouTube OAuth being configured.
- OAuth client ID remains a public client identifier, not a secret; no key is added to source control.
- Existing email/password and YouTube flows remain unchanged.
- Callback state and PKCE protections remain intact.
- Real network sign-in remains unverified until the user fills Firebase config and provider settings.

## Plan self-review
All approved requirements map to tasks. Tests avoid requiring real Google credentials or network login. No separate authentication subsystem or dependency is introduced.

## Sources
- Google OAuth desktop apps: https://developers.google.com/identity/protocols/oauth2/native-app
- Firebase Google sign-in: https://firebase.google.com/docs/auth/web/google-signin
- Firebase Android sign-in reference (native platform sample; not directly applicable to desktop): https://firebase.google.com/docs/auth/android/google-signin

## Execution handoff
After review, execute this plan inline with `executing-plans`.
- [ ] Plan reviewed and approved.
- [ ] Implementation complete and verified.
- [ ] Follow-up commit decision deferred to user.
