# R.O.S.A.V.I.E Privacy Policy

**Draft status:** Requires owner and legal review before publication.  
**Effective date:** `[INSERT EFFECTIVE DATE]`  
**Publisher:** `Bluesky-Ran` (`[INSERT LEGAL ENTITY NAME]`)  
**Contact:** `[INSERT PRIVACY CONTACT EMAIL]`

This policy describes how the Windows desktop application R.O.S.A.V.I.E ("Rosavie", "we", "us") stores and processes information. It is a product draft, not legal advice. Replace bracketed fields and confirm the policy against the jurisdictions where Rosavie is distributed.

## 1. Information processed

### Information stored locally

Rosavie can operate without an account. In local mode, it stores application data on the device, including:

- liked tracks, recent tracks, playlists, playlist descriptions, and selected playback queue;
- play counts, playback events, search history, lyric offsets, settings, theme configuration, and monthly listening statistics;
- user-selected theme and companion image files;
- cached lyrics and temporary audio buffers used for playback or export.

The primary paths are `%APPDATA%\\Rosavie\\library.json`, `%APPDATA%\\Rosavie\\monthly-listening.json`, `%APPDATA%\\Rosavie\\lyrics-cache`, `%APPDATA%\\Rosavie\\themes\\uploads`, `%TEMP%\\rosavie-playback`, and `%TEMP%\\rosavie-export-temp`. Exported audio is written to the folder selected by the user, defaulting to `%USERPROFILE%\\Music\\Rosavie`.

### Account and authentication information

If you use Firebase login or Google sign-in, Rosavie processes the identifiers and tokens needed for authentication, including Firebase user ID, email address, display name, ID/access token, refresh token, and token expiry. Windows builds store the session bundle in `%APPDATA%\\Rosavie\\auth-session.dat` protected with Windows DPAPI. This protects the file using the Windows user profile; it does not make the account independent of Google or Firebase.

### Usage and listening information

Rosavie records playback state locally to provide recents, play counts, playback history, and monthly listening summaries. The monthly summary includes track and artist metadata, counts, listening seconds, and calendar dates. There is no documented analytics or crash-reporting service in the inspected application.

### User-provided content

Rosavie reads files you explicitly select for lyrics, backups, theme backgrounds, companion artwork, or import/export. Image uploads are limited by the application to 5 MB and 2048 pixels per side. Rosavie does not claim ownership of this content.

## 2. Online services and disclosures

When a feature is used, Rosavie may send requests to:

- YouTube Music/YouTube services for home sections, search, metadata, stream resolution, and playback;
- Google OAuth, Google Identity Toolkit/Firebase Authentication, Google Secure Token, and YouTube Data API for sign-in and optional liked-video/playlist access;
- the Firebase Realtime Database configured by the publisher for optional authenticated library sync;
- BetterLyrics, LyricsPlus mirrors, and LRCLIB for lyric lookup;
- SponsorBlock for optional segment metadata used during playback;
- Discord local IPC when Discord Rich Presence is enabled.

These services receive request data required for their function, such as search text, track title/artist/duration, video IDs, OAuth credentials, authorization headers, and synchronized library state. Their own privacy policies, terms, retention, and international transfer rules apply. Rosavie does not control third-party processing.

Rosavie uses HTTPS for remote service requests inspected in the source. The Google OAuth desktop callback uses a loopback address on `127.0.0.1` and PKCE. Tokens must be treated as sensitive credentials.

## 3. Purposes

We process information to:

1. provide music search, metadata, playback, lyrics, playlists, and audio export;
2. save preferences and restore the local library;
3. calculate local listening history and monthly summaries;
4. authenticate the user and provide optional cloud synchronization;
5. display optional Discord Rich Presence;
6. protect, troubleshoot, and maintain the application when local error handling requires it.

Rosavie does not sell personal information and does not include an inspected advertising or analytics SDK. Do not treat this statement as a warranty about third-party services.

## 4. Retention and deletion

Local data remains until you delete it, clear the relevant history in Settings, remove backups/cache/files, uninstall the application, or otherwise overwrite the files. Clearing playback history does not necessarily remove liked tracks, playlists, settings, monthly statistics, authentication sessions, exported files, or third-party cloud copies.

The inspected application has no complete in-app Firebase account deletion workflow. To request deletion of publisher-controlled account or cloud data, use `[INSERT PRIVACY CONTACT EMAIL]`; the publisher must document identity verification, applicable exceptions, backup handling, and the actual deletion process before publication. Deleting local files does not delete data held by Google, Firebase, YouTube, lyrics providers, SponsorBlock, Discord, or other third parties.

## 5. Security

Rosavie uses atomic local writes for library data and DPAPI protection for the Windows authentication bundle. No local security control guarantees protection against malware, other users with access to the Windows profile, administrator access, compromised third-party services, or unauthorized backups. Keep Windows, the application, and backups protected.

## 6. Children

Rosavie is not knowingly directed to children under the minimum age required by applicable law. Do not use account features if you are not legally permitted to do so.

## 7. International transfers

Third-party services may process information in countries other than your own. Confirm the applicable transfer mechanism and disclosures for each distribution region before release.

## 8. Your rights

Depending on your location, you may have rights to access, correct, delete, restrict, object to, or export personal information. Contact `[INSERT PRIVACY CONTACT EMAIL]`. We may need to verify the request and may retain information where law permits or requires it.

## 9. Changes

We may update this policy when Rosavie or its data practices change. The effective date above identifies the current version. Material changes should be announced through an appropriate distribution channel.

## 10. Contact

Privacy requests: `[INSERT PRIVACY CONTACT EMAIL]`  
Publisher address: `[INSERT PUBLISHER ADDRESS]`
