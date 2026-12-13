# THE HOLY QUR’AN

Native Android application for offline Qur’an reading, recitation and study.

## Current release

- Main application: **1.4.8** (version code 24), package `org.theholyquran.app`
- Offline audio companion: **1.0.2**, package `org.theholyquran.audiolibrary`
- Minimum Android: API 26 (Android 8.0); target SDK 35
- Kotlin + Jetpack Compose
- Main APK: 70,653,932 bytes (67.4 MiB)
- Companion audio APK: 2,252,400,372 bytes (2.10 GiB)

## App contents

- Five tabs: Home, Qur’an, Recitation, Learning and Library.
- Offline English Sher Ali, Arabic-only and Asante Twi Qur’an editions.
- Continuous vertical reading, pinch zoom, Surah/Juz navigation and saved reading position.
- Daily Qur’an verse on Home.
- Learning guides are attributed and based on Alislam Digital Library and the supplied reference materials.
- Recitation offers only the three reciters listed in Alislam’s Digital Library:
  - Maulana Feroz Alam — 30 parts with English translation.
  - Aiman Almaliki — 30 recitation-only parts.
  - Qari Muhammad Ashiq — 558 chapter/Ruku tracks from the English audio library.
- The release companion package contains 618 offline tracks. It is accessed through a signature-protected local ContentProvider; no streaming, runtime downloads or manual audio imports are used.
- Qur’an Reading supports private on-device recording, playback and manual review. Automatic live mistake detection and red word-highlighting are not yet implemented.
- No Android INTERNET permission, accounts, telemetry, cloud sync or remote runtime services.

## Build

Requires JDK 17, Android SDK, Gradle 8.9, Android Gradle Plugin 8.7.3 and Kotlin 2.0.21.

```bash
gradle --no-daemon :app:assembleRelease :audio-library:assembleRelease
```

A release signing key and the corresponding Gradle properties are required locally. Never commit signing material or credentials.

## Audio assets and repository size

The 2.10 GiB release companion APK includes the recitation binaries. Those large audio files are intentionally excluded from this source repository. A source checkout contains the companion provider and an empty audio catalogue; to reproduce the populated release package, place the verified audio assets under `audio-library/src/main/assets/audio/` and populate `catalog.json` with each track’s ID, reciter, title and asset path.

The three Qur’an editions, source PDFs, generated APKs, audio binaries, signing keys and passwords are not committed. The release APKs were built and verified separately.

See `docs/PROJECT_STATUS.md`, `docs/COMPANION_AUDIO_LIBRARY.md` and `docs/OFFLINE_AUDIO.md`.
