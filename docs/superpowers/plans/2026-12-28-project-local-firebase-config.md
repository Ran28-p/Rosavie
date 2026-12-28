# Project-Local Firebase Config Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Make the project-local `firebase-config.json` the primary Firebase configuration source while retaining the installed-app fallback under `%APPDATA%`.

**Architecture:** Keep configuration loading inside `FirebaseSync`. Resolve `firebase-config.json` from `System.getProperty("user.dir")` first, then fall back to `%APPDATA%\Rosavie` (or the user home fallback already used). Keep the config file ignored by Git.

**Tech Stack:** Kotlin/JVM, kotlinx.serialization, Gradle, JUnit via `kotlin.test`.

**Spec:** `docs/superpowers/specs/2026-12-26-simple-google-youtube-signin-design.md`

## Global Constraints

- Do not add dependencies.
- Do not read or commit secret values from `firebase-config.json`.
- Do not modify unrelated working-tree changes: `library.json`, `audio-tools/`, or `library.json.bak`.
- Preserve the existing `%APPDATA%\Rosavie\firebase-config.json` fallback for packaged installs.

## File Map

- `app/src/test/kotlin/com/blueskyran/rosavie/FirebaseSyncTest.kt`: regression tests for config source precedence and missing-file behavior.
- `app/src/main/kotlin/com/blueskyran/rosavie/FirebaseSync.kt`: config path resolution and user-facing missing-config path text.
- `README.md`: document project-local config as the primary development location and APPDATA as the installed-app fallback.

## Task 1: Add failing resolver tests

- [x] Add tests that create temporary project and fallback paths, invoke the config resolver with explicit paths/roots, and assert project-local config wins, fallback is used when local is absent, and missing files produce an empty `FirebaseConfig`.
- [x] Run `./gradlew :app:test --tests com.blueskyran.rosavie.FirebaseSyncTest --offline -x prepareFfmpegRuntime --no-daemon --console=plain`; confirm the new tests fail because the current resolver only checks APPDATA.

## Task 2: Implement minimal resolution

- [x] Refactor `FirebaseSync` config path resolution so project-local `firebase-config.json` is selected when present, otherwise the existing APPDATA/user-home path is selected.
- [x] Keep `loadConfig(path: Path)` behavior unchanged for explicit paths and malformed/missing files.
- [x] Update the Google OAuth configuration error to mention the project-local path and APPDATA fallback without exposing values.
- [x] Re-run the focused test; all FirebaseSync tests must pass.

## Task 3: Update documentation
- [x] Update `README.md` setup instructions to use `<project-root>\\firebase-config.json` for development and `%APPDATA%\\Rosavie\\firebase-config.json` for packaged installs.
- [x] Keep the warning that config files and OAuth secrets must not be committed.

## Task 4: Verify and review scope

- [x] Run `./gradlew :app:test --offline -x prepareFfmpegRuntime --no-daemon --console=plain`.
- [x] Run `git diff --check`.
- [x] Verify the diff contains only the three intended files and no secret contents; confirm unrelated working-tree changes remain untouched.

## Review Focus

- Project-local config must take precedence over a stale APPDATA config.
- Packaged installs must still find APPDATA config.
- Missing or malformed config must preserve optional/local-only startup behavior.
- No Firebase or OAuth values may appear in source, tests, documentation, or the diff.