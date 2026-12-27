# Rosavie Free Hybrid Features — Implementation Plan

**Architecture:** C1 — Firebase Spark-only, free-by-default  
**Date:** 2026-12-27  
**Status:** Awaiting user approval; no product code changed

## Overview and hard constraints

Build local recommendations and AI-style playlists, improve lyrics presentation and sharing, then add collaborative playlists and group listening sessions. No paid AI API, paid backend, Cloud Functions, Cloud Run, or automatic Firebase billing upgrade. Local features work without sign-in; collaboration needs network and Firebase Auth.

- “AI playlist” MVP means deterministic local personalized generation from Rosavie library/play history, not hosted LLM inference. No API key bundled; optional local model is out of scope.
- Firebase Spark RTDB is the only collaboration store. Official limits checked 2026-12-27: up to 1 GB stored and 360 MB/day downloaded. Standard Auth services are free within published limits (currently 50K MAU). Spark does not allow Cloud Functions deploy. Recheck before release; limits change.
- Use conservative app budgets below Firebase quotas. Pause cloud writes on app budget, permission, or quota errors; no tight retry loop, billing upgrade, or provider substitution. Local features remain usable.
- Firebase quota is project-wide. Promise no required payment and no automatic upgrade, not infinite free cloud operation; other clients can consume shared quota.
- Never upload audio, lyric text/files, local paths, or full personal history. Share only explicitly selected playlist/room metadata and track IDs needed for playback.
- Group sessions sync metadata (host, queue, track, position/timestamp), not audio. Each user plays from their own source; availability and sync can differ.
- Use Rosavie `MusicTrack`/YouTube Music IDs and existing playback, not Spotify IDs as playable sources.

## Existing context

- `SessionLibraryState` (`SessionLibrary.kt`) stores likes, recents, playlists, play counts/events, and queue state. Derive recommendation inputs from it; avoid another history store.
- `FirebaseSync.kt` transfers whole personal state at `/users/{uid}/library/state.json`. Do not reuse this overwrite path for shared rooms; isolate room paths and use conflict-safe operations.
- `LyricsRepository.kt` has provider lookups, timeouts, cache, local LRC loading and parsed lines. Reuse it; never upload lyrics.
- Local playlists/playback are the basis for generation and per-device playback. Firebase is optional; local features must not need sign-in.
- Worktree has uncommitted Monthly Wrapped changes and deleted `eror login.txt`; do not stage, overwrite, or mix them into this feature.

## Architecture decisions

1. Pure Kotlin deterministic `RecommendationEngine`; use history/likes/metadata, handle sparse data and duplicates, use recency/skips only with evidence, and return grounded reasons.
2. Preview generated playlist; save as ordinary local playlist only on user action. Regeneration never overwrites existing playlists.
3. Initial share is offline copy/export + validated import of a bounded, versioned per-playlist payload. No hosted backend; audit deep-link conventions first.
4. RTDB collaboration paths separate from personal state. Model schema version, membership/roles, revision/operation IDs and bounded data. Rules enforce auth, membership and role; client checks do not authorize.
5. Never blindly PUT stale shared state. Use RTDB atomic/conditional operations verified against official RTDB docs, revision checks and idempotency keys. Do not assume Firestore semantics.
6. Group session has bounded queue/current track/position+timestamp, host, heartbeat/expiry and throttled updates. No audio streaming.
7. Centralize conservative budgets for writes/downloads, room size, item counts and presence cadence. Use narrow subscriptions; surface read-only/unavailable state. Client budgets are guardrails, not project-wide guarantees.
8. Test Rules with Firebase Emulator Suite. Verify live project is Spark before cloud release; no billing changes.

## Task 1 — Verify Firebase project, Rules, free-tier assumptions

Inspect deployed RTDB Rules, Auth providers, config loading, current data/usage, project plan and emulator tooling. No billing changes.

**Acceptance:** Existing personal sync behavior and Rules documented; no paid service introduced. If live status cannot be verified, cloud release is blocked, not inferred from repo config.
**Verification:** Inspect Firebase console/Rules and run existing Firebase tests; document gaps.
**Dependencies:** None. **Scope:** Small. **Likely files:** `FirebaseSync.kt`, Rules/config, docs.

## Task 2 — Define contracts and quota budgets

Define versioned contracts for recommendation inputs/output, generated playlist, share payload, collaborative room/member/operation, session, and conservative budgets. Keep limits centralized.

**Acceptance:** Payloads bounded and allowlisted; budget exhaustion maps to a clear nonfatal result; no paid fallback. Add serialization and quota-boundary tests.
**Dependencies:** Task 1. **Scope:** Medium. **Likely files:** focused model/policy files, tests, docs.

### Checkpoint: Guardrails
No path requires Blaze, paid AI, Functions/Run, audio/lyric upload, or silent upgrade.

## Task 3 — Implement local RecommendationEngine

Rank existing playable tracks from current state plus optional intent. Use deterministic scoring, stable tie breaks, duplicate removal, sparse/no-history fallback, and evidence-based recency/skip handling.

**Acceptance:** Same input gives same result; no network; empty/sparse inputs are safe; results are known Rosavie tracks; reasons match input signals.
**Verification:** Unit tests for ranking, tie breaks, duplicates, sparse inputs and exclusions.
**Dependencies:** Task 2. **Scope:** Medium. **Likely files:** new `RecommendationEngine.kt` and test.

## Task 4 — Generated playlist preview and save

Add preview, local explanation, regenerate/save/play. Save only after explicit action through existing local playlist model.

**Acceptance:** Preview/play via existing APIs; save cannot overwrite another playlist; no network/API key required.
**Verification:** State/UI tests, focused tests and Kotlin compile.
**Dependencies:** Task 3. **Scope:** Medium. **Likely files:** playlist UI/state/navigation and tests.

### Checkpoint: Local value
Recommendation, generated playlist, normal playback and cached/local lyrics work without Firebase sign-in. Existing online lyric-provider calls remain network-dependent.

## Task 5 — Integrate existing lyrics capability

Reuse `LyricsRepository`, local LRC parser and current track state. Present timed/plain, loading, not-found and failure states; preserve timeout/cache behavior.

**Acceptance:** No duplicate lyrics engine; local LRC stays local; lyrics are not uploaded/exported by default.
**Verification:** Repository/parser tests and UI state tests for found/missing/failure.
**Dependencies:** Task 2; parallel with Task 3 after contract review. **Scope:** Medium.

## Task 6 — Privacy-safe playlist share/import

Implement explicit per-playlist copy/export and validated import with bounded versioned format. Exclude tokens, paths, history and unselected library data.

**Acceptance:** Round-trip preserves supported metadata/tracks; malformed, oversized, unsupported-version and unsafe inputs reject clearly; import requires confirmation.
**Verification:** Codec/validation tests and manual round trip.
**Dependencies:** Task 2. **Scope:** Medium. **Likely files:** codec, playlist UI, tests.

### Checkpoint: Free local slice
Tasks 1–6 work without a cloud backend or paid model. Sharing is offline payload import/export, not a hosted link.

## Task 7 — RTDB collaborative playlist operations and Rules

Add separate narrow RTDB repository for create/join/leave, roles, playlist edits, bounded data, revisions and idempotent operations. Preserve personal sync path.

**Acceptance:** Authenticated members only; roles enforced server-side; stale/conflicting writes cannot silently erase edits; retries idempotent; no whole-library upload.
**Verification:** Emulator Rules tests: unauthenticated/non-member/member roles, stale revision, duplicate retry, oversized payload. Repository error mapping tests.
**Dependencies:** Tasks 1 and 2. **Scope:** Large. **Likely files:** RTDB repository or focused `FirebaseSync.kt` additions, Rules, tests.

## Task 8 — Collaborative playlist UI

Add create/join, member/role UI, live updates, leave/copy and offline/read-only/error state. Subscribe only to active room; debounce writes.

**Acceptance:** Roles behave correctly; offline edits are not falsely reported as cloud success; leave/delete follow documented Rules.
**Verification:** UI state tests, emulator integration and manual two-client run.
**Dependencies:** Task 7. **Scope:** Large.

## Task 9 — Group-session sync protocol

Add host/member role, bounded queue/current track, position+timestamp, heartbeat/expiry, operation IDs, revision checks, and throttled RTDB updates.

**Acceptance:** Host changes propagate; participants can follow/leave; drift correction is bounded; missing track and expired room are handled; budget pauses writes.
**Verification:** Unit tests for host change, stale events/retry, expiry, drift, missing track and quota pause.
**Dependencies:** Task 7. **Scope:** Large. **Likely files:** group-session model/repository and tests.

## Task 10 — Group-session UI and playback integration

Add create/join, host controls, participant status, follow/leave and existing local playback integration. State clearly each client plays its own source and can drift.

**Acceptance:** No audio streaming; local playback remains usable during network loss; clear reconnect/host state.
**Verification:** UI state tests, emulator integration and manual two-client run.
**Dependencies:** Task 9. **Scope:** Large.

## Final checkpoint

Run focused/full tests, `./gradlew.bat :app:compileKotlin`, Firebase Emulator Rules tests, and `git diff --check`. Verify no paid provider/dependency, bundled secret, audio/lyric upload, unbounded listeners/payloads, unsafe unauthenticated access, or untested offline/quota behavior. Confirm live project remains Spark; do not change billing.

## Risks and release gates

| Risk | Mitigation |
|---|---|
| Finite project-wide Spark quota | Conservative app budgets, narrow listeners, pause cloud writes, clear status; acknowledge other clients can consume quota. |
| Shared-state races | Separate room paths, RTDB-appropriate atomic/conditional updates, revisions, operation IDs, emulator Rules tests. |
| Modified desktop client | Enforce auth/membership/role/size in Rules; client checks never authorize. |
| “AI” interpreted as hosted LLM | Label as local personalized/AI-style generation; explain no hosted LLM in MVP. |
| Lyrics provider policy/availability | Keep current bounded behavior/cache; no redistribution or availability guarantee. |
| Different playback sources | Sync intent only; show missing track/drift and allow independent playback. |

Cloud implementation/release is blocked until deployed RTDB Rules and project Spark status/usage are verified. Recheck Firebase pricing before release. Firebase API key is not a server secret; protect data with Auth and Rules. Room IDs are not authorization. No lyrics-provider expansion, Spotify API dependency, media hosting, invite SMS/email, server deployment, ads, or monetization.

## Tracker

Local markdown tracker: `.scratch/rosavie-free-hybrid-plan.md` (`gh` unavailable).

- [ ] Task 1: Verify Firebase project/rules/free-tier assumptions.
- [ ] Task 2: Define contracts and quota budgets.
- [ ] Task 3: Implement local RecommendationEngine.
- [ ] Task 4: Add generated playlist preview/save.
- [ ] Task 5: Integrate lyrics capability.
- [ ] Task 6: Add privacy-safe playlist share/import.
- [ ] Task 7: Add RTDB collaboration operations and Rules.
- [ ] Task 8: Add collaborative playlist UI.
- [ ] Task 9: Add group-session protocol.
- [ ] Task 10: Add group-session UI and playback integration.
- [ ] Final checkpoint: tests, Rules, compile, Spark/quota review.

**Dependencies:** Task 2 gates Tasks 3–6; Task 1+2 gate Task 7→8; Task 7 gates Task 9→10. Local tasks may proceed while live cloud verification is pending. First implement local-only Tasks 1–6, then collaboration (7–8), then group session (9–10).

**Plan status:** Awaiting user approval. No implementation or commit included. Existing Monthly Wrapped changes and deleted `eror login.txt` must remain separate.

**Sources:** Firebase pricing https://firebase.google.com/pricing ; plans https://firebase.google.com/docs/projects/billing/firebase-pricing-plans ; code: `FirebaseSync.kt`, `SessionLibrary.kt`, `LyricsRepository.kt`, `ARCHITECTURE.md`.

**User-approved architecture:** C1 — Firebase Spark-only, local AI/heuristic playlists, no paid backend/API.
**Review points:** Is deterministic local generation acceptable as “AI playlist”? Is offline copy/import acceptable for initial sharing? Is collaboration unavailable at conservative budget acceptable?
**Explicit stop condition:** At app budget/quota/permission failure, pause cloud writes, show warning, do not auto-retry, enable billing, change providers, or upload private local data.
**End of plan.**

