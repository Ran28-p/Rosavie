# Documentation Audit

**Audit date:** 2026-12-27  
**Scope:** Root documentation, runtime storage, authentication, cloud sync, external services, export, and user-facing privacy claims.

## Findings

| Area | Status | Evidence | Action |
| --- | --- | --- | --- |
| Build and run instructions | Verified | `README.md`, `BUILD_AND_RELEASE.md`, Gradle wrapper | No command change required. |
| Runtime architecture | Updated | `SessionLibrary.kt`, `MonthlyWrapped.kt`, `SecureCredentialStore.kt`, `LyricsRepository.kt`, `AudioExportService.kt` | Added storage paths and credential behavior to `ARCHITECTURE.md`. |
| Local-only privacy claim | Corrected | `RosavieApp.kt`, `FirebaseSync.kt` | Local mode is local; account and cloud sync send data to Firebase/Google. |
| Credential storage | Corrected | `SecureCredentialStore.kt` | Documented DPAPI-protected `auth-session.dat`. |
| Listening statistics | Corrected | `MonthlyWrapped.kt` | Documented `monthly-listening.json` and separate retention. |
| Lyrics and media network calls | Documented | `LyricsRepository.kt`, `SponsorBlockClient.kt`, YouTube client | Listed in `PRIVACY_POLICY.md`. |
| Discord Rich Presence | Documented | `SettingsScreen.kt`, Discord integration | Listed as optional local IPC disclosure. |
| Data deletion | Limitation documented | No account deletion flow found; history clear only clears selected local history | Privacy policy does not promise remote account deletion through the app. |
| Terms and legal identity | Draft | No legal entity, address, support email, or jurisdiction found in repository | Replace placeholders before publication. |
| Existing ADRs and glossary | Not present | `docs/adr/` and root `GLOSSARY.md` were not found | No ADR created; this audit did not introduce architecture changes. |

## Documentation gaps remaining

1. Add publisher legal name, contact email, effective date, and governing law to the privacy policy and terms.
2. Confirm the Firebase project privacy configuration, retention, region, and deletion process.
3. Confirm third-party service terms and API policies before public release.
4. Add a product-level account deletion flow if account creation is offered to end users.
5. Decide whether audio export is permitted for every source and document any copyright restrictions in the UI.

## Verification boundaries

This audit inspected source and repository documentation. It did not validate production Firebase rules, Google Cloud retention, third-party provider policies, installer signing, or legal compliance in a specific jurisdiction. Those require owner and legal review.

## Documents reviewed

- `README.md`
- `ARCHITECTURE.md`
- `BUILD_AND_RELEASE.md`
- `STARTUP.md`
- `TESTING.md`
- `CHANGELOG.md`
- `DESIGN_SYSTEM.md`
- `database.rules.json`
- Relevant Kotlin sources under `app/src/main/kotlin/com/blueskyran/rosavie`

## Outcome

Technical documentation is aligned with the inspected implementation for storage, authentication, cloud sync, local statistics, lyrics cache, theme uploads, export temp files, and optional Discord presence. Legal drafts remain subject to owner and counsel review before publication.
