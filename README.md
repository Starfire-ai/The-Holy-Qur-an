# THE HOLY QUR’AN

Native Android application for offline Qur’an reading and study.

## Current source snapshot
- Application ID: `org.theholyquran.app`
- Version: `1.4.1` (version code `17`)
- Minimum Android: API 26 (Android 8.0); target SDK 35
- Kotlin + Jetpack Compose
- Continuous vertical PDF reading, pinch zoom, lazy page rendering and saved reading position
- Offline English Sher Ali, Arabic-only (Yassarnal Qur’an style), and Asante Twi editions are included as local build assets
- Library indexes 24 recovered reference PDFs and records extraction/OCR status
- Includes an offline register of selected official Alislam online reference resources
- No Android INTERNET permission; core app is designed to operate offline

## Build
Requires JDK 17, Android SDK, Gradle 8.9, Android Gradle Plugin 8.7.3 and Kotlin 2.0.21.

```bash
gradle --no-daemon assembleRelease
```

## Important local inputs
Signing keys, passwords, local SDK paths, generated APKs and source PDFs are intentionally excluded. The Qur’an PDF assets and recovered source-book PDFs are local build inputs and must be supplied separately to reproduce the full content build. Never commit private signing material or credentials.

## Pending work
- Package verified source-book content into the offline Learning experience.
- Verify extracted text against printed page numbers and OCR scanned sources.
- Complete source-based History material; no historical curriculum is invented.
- Add the planned recitation audio catalogue and playback.
- Implement recording-based reading assessment.
- Complete physical-device runtime testing.

See `docs/PROJECT_STATUS.md` and `docs/RELEASE_NOTES_v1.4.1.md`.
