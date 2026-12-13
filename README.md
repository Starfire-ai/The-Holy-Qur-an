# THE HOLY QUR’AN

Native Android application for offline Qur’an reading and study.

## Current source snapshot
- Application ID: `org.theholyquran.app`
- Version: `1.4.2` (version code `18`)
- Minimum Android: API 26 (Android 8.0); target SDK 35
- Kotlin + Jetpack Compose
- Continuous vertical PDF reading, pinch zoom, lazy page rendering and saved reading position
- Offline English Sher Ali, Arabic-only (Yassarnal Qur’an style), and Asante Twi editions are included as local build assets
- Home rotates a Sher Ali daily verse through Al-Fatihah; Settings is grouped into the requested sections
- Learning includes concise, attributed offline guides based on Alislam Digital Library books and supplied source materials
- Recitation has ten reciter slots for user-imported local audio; no audio is streamed or bundled
- Qur’an Reading includes local recording, playback review and private on-device notes
- Library indexes 24 recovered reference PDFs and records extraction/OCR and packaging status
- No Android INTERNET permission; microphone permission is used only for the requested local recording feature

## Build
Requires JDK 17, Android SDK, Gradle 8.9, Android Gradle Plugin 8.7.3 and Kotlin 2.0.21.

```bash
gradle --no-daemon assembleRelease
```

## Important local inputs
Signing keys, passwords, local SDK paths, generated APKs and source PDFs are intentionally excluded. The three Qur’an PDF editions and recovered source-book PDFs are local build inputs and must be supplied separately to reproduce the full content build. Never commit private signing material or credentials.

## Remaining work
- Integrate more verified source-based lessons, with OCR/page verification for scanned books.
- Supply/import recitation audio files for the ten reciter slots.
- Implement the requested live on-device mistake detection and red word-highlighting; the current recorder supports local capture and manual review only.
- Complete physical-device installation, runtime, and performance testing.

See `docs/PROJECT_STATUS.md`.
