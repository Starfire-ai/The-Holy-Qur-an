# THE HOLY QUR’AN

Native Android application for Qur’an reading, recitation and Islamic study, with Ahmadiyya source alignment.

## Current development build

- Application: **1.6.0** (version code 26), package `org.theholyquran.app`
- Minimum Android: API 26 (Android 8.0); target SDK 35
- Kotlin + Jetpack Compose
- The built APK includes the three supplied Qur’an editions as local PDFs. The source PDFs are excluded from Git because they are user-supplied source documents; see `docs/ASSET_MANIFEST.md` for exact filenames, sizes and checksums needed to reproduce the build.
- Android `INTERNET` permission is used only by the Recitation feature. No accounts, cloud sync, app analytics, telemetry or remote user-data services are included.

## Qur’an editions

- English Arabic-text edition with translation by Maulawi Sher Ali
- Arabic-only edition
- Asante Twi edition

Reading is local and continuous, with Surah/Juz navigation, pinch zoom and saved reading position. The Home screen includes a daily verse.

## Recitation

Audio is streamed and is not bundled in the APK:

- **Maulana Feroz Alam** — 30-part English-translation playlist from Al Islam Audio on SoundCloud.
- **Aiman Almaliki** — 30-part recitation-only playlist from Al Islam Audio on SoundCloud.
- **Qari Muhammad Ashiq** — 558 chapter/Ruku English-audio tracks streamed directly from Alislam's audio host.

The Qari track catalogue is bundled as metadata only (`app/src/main/assets/recitation/qari_tracks.json`). No audio files are stored in the app. SoundCloud playback is provided through its official embedded player; Qari audio uses direct HTTPS MP3 streams from Alislam.

## Learning and reference areas

- Arabic Language — an 18-lesson beginner reading sequence, Qur’anic vocabulary, script and grammar references.
- Qur’an Reading — Alislam Qaida and Talim-ul-Qur’an study guides, Tajweed and the existing local recording/manual-review assessment.
- History — Qur’anic history and the life of the Holy Prophet (sa).
- Qur’an Study and Understanding — Five-Volume Commentary, Dictionary of the Holy Qur’an, Message of the Holy Qur’an and related works.
- Hadith and Sunnah — attributed introductory guides and references to Alislam Hadith collections.
- Daily Islamic Practice — attributed study guides for Salat, duas, prayer-time calculation, Qibla and Hijri dates.

Alislam is the primary religious source. Alif and other reference tools are used for research and supplementary lesson structure. External classical Hadith/Tafsir catalogues are not presented as Ahmadiyya doctrine. Full-text rights and source verification are required before adding additional books as offline content. The three Qur’an PDFs are bundled; the other listed books are attributed references, not full-text books in this build.

## Privacy and network scope

- Qur’an text, study guides, reading position, notes, settings and assessment recordings remain on the device.
- No user account, cloud database, cloud backup, telemetry or analytics SDK is used.
- The only network-dependent feature is recitation streaming. Streaming hosts receive ordinary network and playback requests needed to deliver audio; local notes and recordings are not sent.
- No audio is downloaded for offline storage.

## Known limitations

- Qur’an Reading currently supports on-device recording, playback and manual review. Automatic live Tajweed detection and live red mistake-highlighting are not implemented.
- Prayer-time, Qibla and Hijri items are currently study guides; interactive offline calculators are not yet implemented.
- The SoundCloud playlists require internet and the official SoundCloud player.
- No physical-device playback test has been completed in this build environment.

## Build

Requires JDK 17, Android SDK, Gradle 8.9, Android Gradle Plugin 8.7.3 and Kotlin 2.0.21.

```bash
gradle --no-daemon :app:assembleRelease
```

Release signing material and local Gradle properties are required locally. Never commit signing keys or passwords.
