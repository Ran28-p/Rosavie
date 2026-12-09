# Build and Release

## Requirements

- Windows
- JDK 21
- Gradle wrapper

## Build

```powershell
.\gradlew.bat :app:test
.\gradlew.bat :app:packageMsi
```

The package name is `Rosavie` 1.9.7. Product identity is `R.O.S.A.V.I.E`, with the tagline `Your music, your moment` and vendor `Bluesky-Ran`. The MSI upgrade UUID remains `179C766F-F233-4FDE-94A0-0E439F96D813` for in-place upgrade compatibility.

## Signing

After building, sign the MSI:

```powershell
powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath "<msi-path>"
```

Signing reports `BERHASIL` only when Authenticode status is `Valid`.
