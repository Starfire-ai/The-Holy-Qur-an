# THE HOLY QUR’AN

Native Android application for offline Qur’an reading and study.

## Current source snapshot
- Application ID: `org.theholyquran.app`
- Version: `1.4.0` (version code `16`)
- Minimum Android: API 26 (Android 8.0); target SDK 35
- Kotlin + Jetpack Compose
- Continuous vertical PDF reading, pinch zoom, lazy page rendering and saved reading position
- English Sher Ali and Asante Twi editions are included as local build assets
- Library now indexes 24 recovered reference PDFs and records extraction/OCR status
- No Android INTERNET permission; core app is designed to operate offline

## Build
Requires JDK 17, Android SDK, Gradle 8.9, Android Gradle Plugin 8.7.3 and Kotlin 2.0.21.

```bash
gradle --no-daemon assembleRelease
```

## Important local inputs
Signing keys, passwords, local SDK paths, generated APKs and source PDFs are intentionally excluded. The two Qur’an PDF assets and the recovered source-book PDFs are local build inputs and must be supplied separately to reproduce the complete content build. Never commit private signing material or credentials.

## Pending work
- Package the recovered source-book PDFs or verified extracts into the app's offline Learning experience.
- Verify extracted text against printed page numbers and OCR scanned sources.
- Complete source-based History material; no historical curriculum is invented.
- Add the planned recitation audio catalogue and playback.
- Implement recording-based reading assessment.
- Complete physical-device runtime testing.

See `docs/PROJECT_STATUS.md` and `docs/RELEASE_NOTES_v1.4.0.md`.
