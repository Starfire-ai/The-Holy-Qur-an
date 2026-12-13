# Project status — version 1.4.2

## Implemented in the current source snapshot
- Five-tab application structure: Home, Qur’an, Recitation, Learning, Library.
- Offline English Sher Ali, Arabic-only and Asante Twi reading editions.
- Arabic-only edition is the 608-page Yassarnal Qur’an style PDF from Alislam Digital Library. The packaged PDF was checked byte-for-byte against the recovered user-uploaded PDF (SHA-256: `f4e799baec3db8ee8b49b7e1f2b4deef30edca6b7df094cc66d7c7eb2f95e224`).
- Continuous vertical PDF reader using a lazy vertical list, pinch zoom, and saved reading position.
- Surah/Juz navigation entry points.
- Home rotates a Sher Ali daily verse through Al-Fatihah; Settings is grouped into Personalisation, Reading & Recitation, Learning, Notifications, and App Information.
- Learning includes attributed guides for Qur’anic script, basic Arabic grammar, Qaida sequence, pronunciation practice, stopping/waqf, nunation rules, Qur’anic history, Surah themes, subject study, and commentary.
- Alislam Digital Library is prioritised for source selection. Qaida Tartil-ul-Qur’an and Talim-ul-Qur’an are primary recitation sources; supplied Q Read 2 is supplementary only.
- Recitation contains ten named reciter slots. Users can import their own local audio files and play them offline; no audio is bundled or streamed.
- Qur’an Reading includes local microphone recording, playback review and on-device review notes. Recordings remain in the app’s private local storage.
- Library Source Books index records the 24 recovered user-supplied PDFs and indicates which are not packaged as full books.
- Selected official Alislam sources are recorded in the in-app reference register.
- No Android INTERNET permission in the manifest. RECORD_AUDIO is requested only for local recitation recording. Release APK signature verifies.

## Source recovery and online research
- 24 PDFs recovered from the supplied `Quran essentials.zip` and `Mm.zip` archives.
- Text extraction completed for 13 materials; extraction quality and page-level references are not yet fully verified.
- Scanned Qaida/Talim materials and some Tajweed references still require OCR or verification before their detailed content can be integrated.
- Two nested archive files inside `Incomplete.zip` could not be opened and are not counted as recovered sources.
- Online research prioritised the official Alislam Digital Library, including Qur’an editions, commentary, Qaida, Talim-ul-Qur’an, script instruction, dictionary, and early Islamic history.
- The in-app reference register is a bibliography, not a claim that all online material has been copied into the APK.
- Copyright-protected books are not republished wholesale without distribution permission. Concise attributed study guides are included instead; the app remains offline.

## Not yet complete
- Full OCR and verification of all scanned source books, followed by further source-based lesson integration.
- User-supplied recitation audio files must be imported into the ten reciter slots.
- Live on-device recitation mistake detection and red word-highlighting are not implemented. Current assessment supports recording, playback and manual review only.
- Physical-device runtime and performance testing; no Galaxy A06 test has been performed.

## Content and privacy constraints
- The Android app must remain independently usable offline.
- No accounts, network calls, telemetry, cloud sync, or remote services in the app.
- Recordings, notes and imported audio references remain on the device.
- Supabase is not a runtime requirement for reading or learning.
- Do not upload signing credentials, private keys, user recordings, or private reading history.
- The selected Sher Ali translation and its footnotes must remain unchanged.
