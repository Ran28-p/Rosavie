# Google OAuth Desktop YouTube Login Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Make the existing Rosavie desktop Google login use PKCE loopback OAuth with YouTube read access, secure token persistence, automatic refresh, and optional Firebase linking.

**Architecture:** Reuse `GoogleYouTubeClient` for Google OAuth and YouTube Data API calls. Reuse `FirebaseSync.signInWithGoogleIdToken` for optional Firebase Auth. Reuse `DpapiCredentialStore` for encrypted local token storage and the existing `AuthUi`/`RosavieApp` wiring.

**Tech Stack:** Kotlin/JVM 21, Compose Desktop, Ktor OkHttp client, kotlinx.serialization, JDK `HttpServer`, Windows DPAPI.

**Scope:** OAuth scopes are `openid email profile https://www.googleapis.com/auth/youtube.readonly`. No client secret is added. Existing unrelated working-tree changes remain untouched.

## File map

- `app/src/main/kotlin/com/blueskyran/rosavie/GoogleYouTubeClient.kt`: OAuth request, callback validation, token parsing/refresh, YouTube API calls.
- `app/src/main/kotlin/com/blueskyran/rosavie/FirebaseSync.kt`: Firebase config and optional Google ID-token exchange.
- `app/src/main/kotlin/com/blueskyran/rosavie/RosavieApp.kt`: resolve desktop client ID, restore/persist sessions, invoke optional Firebase exchange.
- `app/src/main/kotlin/com/blueskyran/rosavie/SecureCredentialStore.kt`: preserve encrypted token bundle contract.
- `app/src/main/kotlin/com/blueskyran/rosavie/AuthUi.kt`: one-click Google login UI and failure display.
- `app/src/main/resources/firebase-config.example.json`: documented local config with desktop client ID.
- `app/src/test/kotlin/com/blueskyran/rosavie/GoogleYouTubeClientTest.kt`: token, scope, channel, and playlist parsing tests.

## Tasks

### 1. Add failing OAuth/config tests

- [ ] Add a test proving the OAuth scope contains `openid`, `email`, `profile`, and `youtube.readonly`.
- [ ] Add a test proving the configured client ID is selected before the built-in desktop fallback.
- [ ] Run `./gradlew.bat :app:test --tests com.blueskyran.rosavie.GoogleYouTubeClientTest`; confirm the new assertions fail for the missing behavior.

### 2. Implement OAuth scope and client-ID fallback

- [ ] Change `GoogleYouTubeClient` authorization scope to the four required scopes.
- [ ] Keep PKCE S256, random state, loopback `127.0.0.1`, and callback state checking.
- [ ] Add one public/internal default desktop client ID constant and resolve config/settings first in `RosavieApp`.
- [ ] Run the focused test; it must pass.

### 3. Verify and harden token persistence/refresh

- [ ] Keep access token, refresh token, and expiry in `GoogleYouTubeSession` and `StoredAuthBundle`.
- [ ] Ensure refresh-token responses preserve the existing refresh token when Google omits a replacement.
- [ ] Ensure refresh failures surface a re-login error instead of leaking response details.
- [ ] Run `SecureCredentialStoreTest` and `GoogleYouTubeClientTest`.

### 4. Integrate Google ID token with Firebase

- [ ] Keep Firebase exchange optional behind `firebase.configured`.
- [ ] Preserve existing local session and sync behavior when Firebase is unavailable.
- [ ] Verify `accounts:signInWithIdp` receives the Google ID token and returns a stored `RosavieUser`.
- [ ] Run all app unit tests.

### 5. Verify UI and repository safety

- [ ] Confirm `AuthUi.kt` exposes only the one-click Google flow and clear errors for cancellation, timeout, browser failure, and token exchange failure.
- [ ] Run `./gradlew.bat :app:test`, `./gradlew.bat :app:compileKotlin`, and `git diff --check`.
- [ ] Inspect `git diff --stat` and `git status --short`; do not include unrelated user changes or client secrets.

## Review focus

- Callback must reject a mismatched state.
- Loopback server must stop on success, failure, and timeout.
- Refresh must not discard a usable refresh token.
- Tokens must not be written to plaintext config or logs.
- Firebase failure must not erase the successful YouTube session.
- Existing unrelated changes must remain unchanged.

## Verification commands

```powershell
./gradlew.bat :app:test --tests com.blueskyran.rosavie.GoogleYouTubeClientTest
./gradlew.bat :app:test --tests com.blueskyran.rosavie.SecureCredentialStoreTest
./gradlew.bat :app:test
./gradlew.bat :app:compileKotlin
git diff --check
git status --short
```

## Assumptions

- The supplied OAuth client is a Google Desktop application client and accepts loopback redirects.
- The supplied client ID is non-secret and may be shipped as a fallback.
- Firebase config remains local and ignored by Git.
- Google OAuth is the only login UI requested; email/password UI is not reintroduced.
