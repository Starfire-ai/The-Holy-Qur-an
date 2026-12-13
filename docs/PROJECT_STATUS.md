# Project status — version 1.4.8

## Current release

- Main application package: org.theholyquran.app, version 1.4.8, version code 24.
- Companion audio package: org.theholyquran.audiolibrary, version 1.0.2, version code 3.
- Main APK size: 70,653,932 bytes (67.4 MiB).
- Companion audio APK size: 2,252,400,372 bytes (2.10 GiB).
- Both APKs are signed with the same release certificate and passed APK signature verification.
- The main app and companion package request no Android INTERNET permission.
- Archive integrity test passed for the companion APK.

## Implemented

- Five-tab application structure: Home, Qur’an, Recitation, Learning and Library.
- Offline English Sher Ali, Arabic-only and Asante Twi reading editions.
- Continuous vertical PDF reader using a lazy vertical list, pinch zoom and saved reading position.
- Surah/Juz navigation entry points.
- Home daily verse and grouped Settings sections.
- Attributed, source-based learning guides using Alislam Digital Library and supplied reference material.
- Recitation selector restricted to the three Alislam Digital Library reciters:
  1. Maulana Feroz Alam — 30 parts with English translation.
  2. Aiman Almaliki — 30 recitation-only parts.
  3. Qari Muhammad Ashiq — 558 chapter/Ruku audio tracks from the English audio library.
- Companion catalogue contains 618 verified tracks. The app reads it through a signature-protected local ContentProvider and plays local assets without streaming, network access or manual importing.
- Recitation track list is searchable and lazy-rendered.
- Qur’an Reading supports local microphone recording, playback review and on-device notes. Recordings remain in private local storage.
- Library source index records recovered user-supplied reference PDFs and their extraction/OCR status.

## Audio packaging

- Feroz Alam and Aiman Almaliki recordings are mono AAC at 32 kbps / 24 kHz.
- Qari Muhammad Ashiq tracks use verified mono AAC where the duration matched the official source; the remaining tracks use Alislam’s original low-bitrate MP3 files.
- Referenced audio assets total approximately 2.09 GiB.
- Large audio binaries are intentionally excluded from this GitHub source repository. The populated catalogue and audio files are included in the release companion APK, not in the source checkout. The source repository contains an empty catalogue placeholder.

## Source recovery and research

- 24 PDFs recovered from the supplied Quran essentials and Mm archives.
- Text extraction completed for 13 materials; extraction quality and page-level references are not yet fully verified.
- Scanned Qaida/Talim materials and some Tajweed references still require OCR or verification before detailed content can be integrated.
- Two nested archive files inside Incomplete.zip could not be opened and are not counted as recovered sources.
- Online research prioritised the official Alislam Digital Library.
- The in-app reference register is a bibliography, not a claim that all online material has been copied into the APK.
- Copyright-protected books are not republished wholesale without distribution permission; concise attributed study guides are used instead.

## Not yet complete / not yet tested

- Live on-device recitation mistake detection and red word-highlighting are not implemented. Current assessment supports recording, playback and manual review only.
- Physical-device installation and playback testing on a Galaxy A06 remain outstanding; no physical Android device was attached to the build environment.
- Full OCR and page-level verification of all scanned source books remains ongoing.

## Privacy and content constraints

- The Android app must remain independently usable offline.
- No accounts, network calls, telemetry, cloud sync or remote runtime services.
- Recordings, notes and reading position remain on the device.
- Supabase is not a runtime requirement.
- Do not upload signing credentials, private keys, user recordings or private reading history.
- The selected Sher Ali translation and its footnotes must remain unchanged.
