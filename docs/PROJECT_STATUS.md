# Project status — version 1.3.2

## Implemented in the current source snapshot
- Five-tab application structure: Home, Qur'an, Recitation, Learning, Library.
- English Sher Ali and Asante Twi offline reading editions are configured.
- Continuous vertical PDF reader, lazy page rendering, pinch zoom, and saved reading position.
- Surah/Juz navigation entry points.
- No Android INTERNET permission in the manifest.

## Not yet complete
- Integration of the source-book material into the Learning sections.
- Recitation audio catalogue and playback assets.
- Recording-based Qur'an reading assessment with mistake review.
- Physical-device runtime and performance testing.

## Content and privacy constraints
- The Android app must remain independently usable offline.
- Supabase is optional infrastructure for future online-only administrative tasks; it must not become a runtime requirement for core reading or learning.
- Do not upload signing credentials, private keys, user recordings, or private reading history.
- Source PDFs are not included in this repository snapshot; the current build workspace has local PDF assets.
