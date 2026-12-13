# Project status — version 1.4.1

## Implemented in the current source snapshot
- Five-tab application structure: Home, Qur’an, Recitation, Learning, Library.
- Offline English Sher Ali, Arabic-only and Asante Twi reading editions.
- Arabic-only edition is the 608-page Yassarnal Qur’an style PDF from Alislam Digital Library.
- The packaged Arabic-only PDF was checked byte-for-byte against the recovered user-uploaded `Holy-Quran-Arabic (1).pdf` (SHA-256: `f4e799baec3db8ee8b49b7e1f2b4deef30edca6b7df094cc66d7c7eb2f95e224`).
- Continuous vertical PDF reader, lazy page rendering, pinch zoom, and saved reading position.
- Surah/Juz navigation entry points.
- Library Source Books index lists 24 recovered PDFs, page counts, and text/OCR/indexing status.
- Library includes a curated register of official Alislam online reference resources researched for this build.
- No Android INTERNET permission in the manifest.

## Source recovery and online research status
- 24 PDFs recovered from the supplied `Quran essentials.zip` and `Mm.zip` archives.
- Text extraction completed for 13 source materials; extraction quality and page-level references still require verification.
- Scanned Qaida/Talim materials and some Tajweed references still require OCR or verification.
- Two nested archive files inside `Incomplete.zip` could not be opened and are not counted as recovered books.
- Online research used official Alislam digital-library, Qur’an search, and multimedia resources as primary references. The in-app online-reference register is a bibliography, not a claim that all online material has been copied into the APK.
- Copyright-protected online books are not republished wholesale without distribution permission. The app remains offline and includes only materials selected for local inclusion.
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
- The selected Sher Ali translation and its footnotes must remain unchanged.
