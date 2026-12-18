# Project status — 1.7.0 release candidate

## Implemented
- Native Android Kotlin/Compose application, package `org.theholyquran.app`.
- Local Sher Ali English, Arabic-only and Asante Twi Qur’an PDF editions.
- Home daily verse, Surah/Juz browsing, continuous PDF reading, pinch zoom and saved reading position.
- Five-tab navigation: Home, Qur’an, Recitation, Learning and Library.
- Expanded Learning categories: Arabic Language, Qur’an Reading, History, Qur’an Study and Understanding, Hadith and Sunnah, Daily Islamic Practice.
- Learning catalogue contains 49 lesson entries across the six Learning categories. Twenty-two new source-attributed study guides have been added from inspected Alislam publications, alongside the existing 18-lesson Arabic reading sequence.
- New source lessons are wired into the Learning category lists and open through the existing topic-detail screen.
- Local recording, playback and a source-based manual review checklist for Qur’an reading assessment. The checklist covers letter sounds, tanwin, silent-letter examples and Arabic syllables/accent; its marks are stored locally and reset for a new recording.
- Recitation streaming: Feroz Alam and Aiman Almaliki through official Al Islam Audio SoundCloud playlists; Qari Muhammad Ashiq through Alislam-hosted MP3 files. Qari catalogue has 558 entries and contains URLs/titles only.
- `INTERNET` permission is present for the Recitation feature only. The old companion-audio provider/module is retired and no longer included in the app build.

## Not yet implemented or verified
- Automatic live recitation error detection and red word highlighting.
- Interactive offline prayer-time, Qibla and Hijri calculators; current entries are study guides.
- Full offline text of additional Hadith, Tafsir and history books. References and short study guides are present; full text requires source verification and rights review.
- Complete page-by-page extraction of the 13 learning PDFs. The Message of the Holy Qur’an has been inspected selectively. Volumes 4 and 5 have only had their title/contents and selected index pages inspected; full commentary extraction remains outstanding.
- Version 1.7.0 release APK built successfully after the manual-review checklist was added (versionCode 27), signed with the same certificate as the previous release and verified. Build manifest: `docs/BUILD_MANIFEST_v1.7.0.md`.
- GitHub Actions Android build-validation run #20 completed successfully for the source commit that includes the manual recitation-review checklist. This CI build validates compilation; the signed release build and PDF asset inspection were performed in the project build workspace.
- Physical-device installation, playback and UI testing. No Android device was connected during build verification.

## Network and privacy
All Qur’an editions, study guides, notes, reading position, settings and recordings remain local. No accounts, telemetry, analytics, cloud database or backup service is included. Recitation streaming makes normal audio requests to Alislam and SoundCloud; local user data is not transmitted.
