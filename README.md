# THE HOLY QUR’AN

Native Android application for offline Qur’an reading and study.

## Current source snapshot
- Application ID: `org.theholyquran.app`
- Version: `1.4.2` (version code `18`)
- Minimum Android: API 26 (Android 8.0); target SDK 35
- Kotlin + Jetpack Compose
- Continuous vertical PDF reading, pinch zoom, lazy page rendering and saved reading position
- Offline English Sher Ali, Arabic-only (Yassarnal Qur’an style), and Asante Twi editions are included as local build assets
- Home includes a Sher Ali verse card; Settings is grouped into the requested sections
- Learning includes concise, attributed offline guides based on Alislam Digital Library books and the supplied source materials
- Library indexes 24 recovered reference PDFs and records extraction/OCR and packaging status
- Selected official Alislam resources are recorded in an in-app reference register
- No Android INTERNET permission; core app is designed to operate offline

## Build
Requires JDK 17, Android SDK, Gradle 8.9, Android Gradle Plugin 8.7.3 and Kotlin 2.0.21.

```bash
gradle --no-daemon assembleRelease
```

## Important local inputs
Signing keys, passwords, local SDK paths, generated APKs and source PDFs are intentionally excluded. The three Qur’an PDF editions and recovered source-book PDFs are local build inputs and must be supplied separately to reproduce the full content build. Never commit private signing material or credentials.

## Remaining work
- Integrate more verified source-based lessons, with OCR/page verification for scanned books.
- Add offline recitation audio assets and playback; no audio files are in this release.
- Implement local recording and the requested on-device mistake-detection/review workflow; this is not yet present.
- Complete physical-device installation, runtime, and performance testing.

See `docs/PROJECT_STATUS.md`.
