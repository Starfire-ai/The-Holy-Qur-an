# Project status — 1.6.0 development build

## Implemented
- Native Android Kotlin/Compose application, package `org.theholyquran.app`.
- Local Sher Ali English, Arabic-only and Asante Twi Qur’an PDF editions.
- Home daily verse, Surah/Juz browsing, continuous PDF reading, pinch zoom and saved reading position.
- Five-tab navigation: Home, Qur’an, Recitation, Learning and Library.
- Expanded Learning categories: Arabic Language, Qur’an Reading, History, Qur’an Study and Understanding, Hadith and Sunnah, Daily Islamic Practice.
- Learning catalogue contains 48 lesson entries across the six Learning categories. Twenty-one new source-attributed study guides have been added from inspected Alislam publications, alongside the existing 18-lesson Arabic reading sequence.
- New source lessons are wired into the Learning category lists and open through the existing topic-detail screen.
- Local recording and manual review for Qur’an reading assessment.
- Recitation streaming: Feroz Alam and Aiman Almaliki through official Al Islam Audio SoundCloud playlists; Qari Muhammad Ashiq through Alislam-hosted MP3 files. Qari catalogue has 558 entries and contains URLs/titles only.
- `INTERNET` permission is present for the Recitation feature only. The old companion-audio provider/module is retired and no longer included in the app build.

## Not yet implemented or verified
- Automatic live recitation error detection and red word highlighting.
- Interactive offline prayer-time, Qibla and Hijri calculators; current entries are study guides.
- Full offline text of additional Hadith, Tafsir and history books. References and short study guides are present; full text requires source verification and rights review.
- Complete page-by-page extraction of the 13 learning PDFs. The Message of the Holy Qur’an has been inspected selectively. Volumes 4 and 5 have only had their title/contents and selected index pages inspected; full commentary extraction remains outstanding.
- A new release build after the latest learning-catalogue changes. The previous 1.6.0 APK predates these additions.
- GitHub Actions debug-build validation is configured. Its first attempt stopped at Android SDK setup because the runner requested the obsolete `tools` package; the workflow has been corrected to request platform-tools, Android 35 and build-tools 35.0.0, and is awaiting a fresh run.
- Physical-device playback and UI testing. Build success is not equivalent to device testing.

## Network and privacy
All Qur’an editions, study guides, notes, reading position, settings and recordings remain local. No accounts, telemetry, analytics, cloud database or backup service is included. Recitation streaming makes normal audio requests to Alislam and SoundCloud; local user data is not transmitted.
