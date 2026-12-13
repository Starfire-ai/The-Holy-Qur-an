# Project status — version 1.4.0

## Implemented in the current source snapshot
- Five-tab application structure: Home, Qur’an, Recitation, Learning, Library.
- English Sher Ali and Asante Twi offline reading editions are configured.
- Continuous vertical PDF reader, lazy page rendering, pinch zoom, and saved reading position.
- Surah/Juz navigation entry points.
- Library Source Books index lists 24 recovered PDFs, page counts, and text/OCR/indexing status.
- The selected Sher Ali edition remains distinct from the alternate Zafrulla Khan translation.
- No Android INTERNET permission in the manifest.

## Source recovery status
- 24 PDFs recovered from the supplied `Quran essentials.zip` and `Mm.zip` archives.
- Text extraction completed for 13 source materials; extraction quality and page-level references still require verification.
- Scanned Qaida/Talim materials and some Tajweed references still require OCR or verification.
- Two nested archive files inside `Incomplete.zip` could not be opened and are not counted as recovered books.
- Source PDFs are not yet packaged in the APK. The new Library index is a recovery/status catalogue, not a claim that all books are readable in-app.
- The History curriculum remains unfilled until a suitable historical source is identified and checked.

## Not yet complete
- Full source-text integration into the Learning sections.
- Recitation audio catalogue and playback assets.
- Recording-based Qur’an reading assessment with mistake review.
- Physical-device runtime and performance testing.

## Content and privacy constraints
- The Android app must remain independently usable offline.
- Supabase is optional infrastructure for future online-only administrative tasks; it must not become a runtime requirement for core reading or learning.
- Do not upload signing credentials, private keys, user recordings, or private reading history.
- The selected Qur’an translation and its footnotes must remain unchanged.
