# Simple Google YouTube Sign-In Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Simplify Google sign-in to a single button that requests only YouTube data (`openid https://www.googleapis.com/auth/youtube.readonly`) and optionally connects Firebase when configured.

**Architecture:** `GoogleYouTubeClient` handles OAuth PKCE with `openid https://www.googleapis.com/auth/youtube.readonly`, skips `/oauth2/v2/userinfo`, and resolves channel display name from YouTube Data API v3 `channels?part=snippet&mine=true` (fallback `"YouTube User"`). `AuthUi.kt` simplifies `LoginDialog` to a single "Masuk dengan Google" button. `RosavieApp.kt` stores `googleYouTubeSession` and calls `firebase.signInWithGoogleIdToken` only when `firebase.configured` is true. `%APPDATA%\Rosavie\firebase-config.json` is initialized with `googleClientId` and blank Firebase fields.

**Tech Stack:** Kotlin/JVM 21, Compose Desktop, Ktor 3.6.0, kotlinx.serialization, JUnit (`kotlin.test`).

**Spec:** `docs/superpowers/specs/2026-12-26-simple-google-youtube-signin-design.md`

## Global Constraints
- OAuth scope must be `openid https://www.googleapis.com/auth/youtube.readonly` (no `email` or `profile` scopes, no `userinfo` call).
- Do not bundle Firebase `apiKey`, `projectId`, or OAuth client secrets in source control.
- Existing PKCE + `state` verification in `GoogleYouTubeClient.signIn` must remain intact.
- `LoginDialog` exposes only "Masuk dengan Google" and "Batal".

## Review Focus
- Token response without `email`/`displayName` falls back to `"YouTube User"`.
- YouTube `channels?part=snippet&mine=true` parsing extracts channel title safely when empty/missing.
- `onGoogleSignIn` skips Firebase when `firebase.configured` is false without failing YouTube login.
- `%APPDATA%\Rosavie\firebase-config.json` is valid JSON with blank `apiKey`, `projectId`, `databaseUrl` and the user's `googleClientId`.

## Tasks

### Task 1: Scope `GoogleYouTubeClient` to YouTube-only + `openid` and channel title fallback
**Files:**
- Modify: `app/src/main/kotlin/com/blueskyran/rosavie/GoogleYouTubeClient.kt`
- Test: `app/src/test/kotlin/com/blueskyran/rosavie/GoogleYouTubeClientTest.kt`

- [ ] **Step 1: Write failing tests in `GoogleYouTubeClientTest.kt`**
  Add tests for:
  1. `parseChannelTitleJson(rawJson)` extracting `items[0].snippet.title` and returning `""` on empty items.
  2. `parseTokenResponseJson(...)` with empty `email` and empty `displayName` returning `youtubeSession.displayName == "YouTube User"`.
- [ ] **Step 2: Run targeted test to confirm failure**
  Run `.\gradlew.bat :app:test --tests com.blueskyran.rosavie.GoogleYouTubeClientTest --no-daemon --console=plain` and verify compilation/test failure for missing `parseChannelTitleJson` / `"YouTube User"` fallback.
- [ ] **Step 3: Update `GoogleYouTubeClient.kt`**
  - Change `scope` in `signIn()` to `"openid https://www.googleapis.com/auth/youtube.readonly"`.
  - Remove `fetchUserInfo` and `UserInfoResponse`.
  - Add `fetchChannelTitle(accessToken: String): String` calling `https://www.googleapis.com/youtube/v3/channels?part=snippet&mine=true` and `internal fun parseChannelTitleJson(rawJson: String): String` using `YouTubeChannelListResponse`.
  - Update `parseTokenResponseJson` fallback name from `"Google User"` to `"YouTube User"`.
  - In `signIn()`, resolve `displayName = runCatching { fetchChannelTitle(accessToken) }.getOrDefault("")` and pass `email = ""`.
- [ ] **Step 4: Run targeted tests**
  Run `.\gradlew.bat :app:test --tests com.blueskyran.rosavie.GoogleYouTubeClientTest --no-daemon --console=plain` and verify all tests pass.

### Task 2: Simplify `AuthUi.kt` (`LoginDialog`) and optional Firebase in `RosavieApp.kt`
**Files:**
- Modify: `app/src/main/kotlin/com/blueskyran/rosavie/AuthUi.kt`
- Modify: `app/src/main/kotlin/com/blueskyran/rosavie/RosavieApp.kt`

- [ ] **Step 1: Simplify `AuthControls` and `LoginDialog` in `AuthUi.kt`**
  - Remove `AuthInput`, `onAuthenticate`, email/password/register state, and inline `googleClientId` input from `LoginDialog`.
  - Keep a single primary button `"Masuk dengan Google"` (or `"Menunggu browser…"` when busy) and `"Batal"` button, plus error text display.
  - Simplify `onGoogleSignIn: suspend () -> Unit` and clean unused imports (`PasswordVisualTransformation`, `VisualTransformation`, `BasicTextField` if unused).
- [ ] **Step 2: Update `AuthControls` call site in `RosavieApp.kt`**
  - In `onGoogleSignIn`: call `googleYouTube.signIn(activeGoogleClientId)`, save `persistedGoogleSession` and `persistAuthBundle { it.copy(googleYouTubeSession = result.youtubeSession) }`.
  - Only call `firebase.signInWithGoogleIdToken(result.idToken)` and `completeSignIn(authenticated)` if `firebase.configured` is true.
  - Remove unused `onAuthenticate` argument from `AuthControls(...)`.
- [ ] **Step 3: Compile and run tests**
  Run `.\gradlew.bat :app:test --tests com.blueskyran.rosavie.GoogleYouTubeClientTest --tests com.blueskyran.rosavie.SecureCredentialStoreTest --no-daemon --console=plain` and verify exit code 0.

### Task 3: Create `%APPDATA%\Rosavie\firebase-config.json` and final verification
**Files:**
- Create (outside repo): `%APPDATA%\Rosavie\firebase-config.json`

- [ ] **Step 1: Write `%APPDATA%\Rosavie\firebase-config.json`**
  Create directory `%APPDATA%\Rosavie` if missing and write JSON with empty `"apiKey"`, `"projectId"`, `"databaseUrl"`, and `"googleClientId": "1068952565662-d5ufv2620nf0ce3n4fhn3t447keseb3l.apps.googleusercontent.com"`.
- [ ] **Step 2: Run full test verification and diff check**
  Run `.\gradlew.bat :app:test --no-daemon --console=plain` and `git diff --check`.
