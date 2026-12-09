# Cinematic Startup

## Implementation

The main Compose window renders `RosavieStartupHost` before `RosavieApp`.

Startup uses:

- `INITIALIZING`
- `LOGO_ANIMATION`
- `BRAND_REVEAL`
- `TRANSITIONING`
- `READY`
- `ERROR`

Local SessionLibrary and configuration initialization runs in a coroutine. The splash remains visible until initialization completes and the visual sequence reaches its transition point.

The capital R is drawn with Compose Canvas paths and arcs. The supplied PNG assets remain reusable resources for branding and effects; the R itself is not rasterized.

## Assets

Production assets:

- `app/src/main/resources/branding/rosavie-icon.png`
- `app/src/main/resources/branding/rosavie-logo.png`
- `app/src/main/resources/branding/rosavie-wordmark.png`
- `app/src/main/resources/splash/splash-background.png`
- `app/src/main/resources/effects/sparkle.png`
- `app/src/main/resources/icon.ico`

## Recovery

Initialization has a three-second local timeout. Failure shows retry and offline continuation controls instead of an indefinite splash.
