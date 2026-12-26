# Simple Google Sign-In (YouTube Only + Optional Firebase)

**Goal:** Simplify login to a single "Masuk dengan Google" button that requests only YouTube data (`openid https://www.googleapis.com/auth/youtube.readonly`) and optionally connects Firebase when configured.

**Architecture:**
- `GoogleYouTubeClient.signIn()` uses OAuth loopback + PKCE with scope `openid https://www.googleapis.com/auth/youtube.readonly` (drops `email`, `profile`, and `/oauth2/v2/userinfo`).
- Display name is resolved from YouTube Data API `channels?part=snippet&mine=true` with fallback `"YouTube User"`.
- `AuthUi.kt` (`LoginDialog`) removes inline Client ID, Email, Password, and Register inputs, leaving only a single "Masuk dengan Google" button and Cancel.
- `RosavieApp.kt` (`onGoogleSignIn`) authenticates with `googleYouTube.signIn(activeGoogleClientId)`, persists `googleYouTubeSession` via DPAPI, and only calls `firebase.signInWithGoogleIdToken(result.idToken)` when `firebase.configured` is true.
- `%APPDATA%\Rosavie\firebase-config.json` is created with the Desktop `googleClientId` prefilled and `apiKey`, `projectId`, `databaseUrl` left blank for the user to fill in.

**Testing:** Unit test updates in `GoogleYouTubeClientTest.kt` for YouTube channel snippet parsing and token response without email/profile. Run `:app:test --tests com.blueskyran.rosavie.GoogleYouTubeClientTest` and `git diff --check`.
