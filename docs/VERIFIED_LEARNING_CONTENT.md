# Verified learning-content extraction log

Updated: 18 December 2026

This file records source material that has actually been inspected and mapped into the app. It is not a claim that all registered PDFs have been fully extracted.

## Verified source A: Introduction to the Study of the Holy Quran

- Author: Hazrat Mirza Bashir-ud-Din Mahmud Ahmad (Khalifatul Masih II).
- Publisher: Islam International Publications Limited.
- Edition inspected: 2016.
- Official source: https://files.alislam.cloud/pdf/Introduction-Study-Holy-Quran.pdf
- PDF length reported by the source: 346 pages.

### Inspected sections and app lesson mapping

| Book section | Printed page range | App lesson | Content basis |
|---|---:|---|---|
| A Word from the Author and General Introduction | iii–4 | The Purpose of Studying the Qur’an | Author’s explanation of the role of translation and commentary, including language, context, prophecies and engagement with other religious teachings. |
| Need of the Qur’an | 5–7 onward | The Qur’an and Earlier Scriptures | The author’s argument about religious diversity, unity and the oneness of God. This is explicitly labelled as the author’s Ahmadiyya perspective. |
| The Compilation of the Qur’an; devices adopted to safeguard the text | 259–268 | Compilation and Preservation of the Qur’an | The account of recording during the Prophet’s lifetime, memorisation and recitation, collection under Abu Bakr with Zayd bin Thabit, and standard copies associated with ‘Uthman. |
| Arrangement of Chapters and Verses | 269–271 | Arrangement of Surahs and Verses | The author’s argument about continuity between adjacent Surahs, including Al-Fatihah and Al-Baqarah. |
| Islamic Form of Government | 288–290 | Qur’anic Guidance in Public and Social Life | The author’s discussion of government as a trust, integrity, accountability and fair dealing. |

These are original concise learning summaries, not reproductions of the book. Page references are printed book pages. The book’s claims and historical interpretations must remain attributed to its author; do not silently convert them into independent editorial assertions.

## Verified source B: Dictionary of the Holy Qur’an

- Editor: Malik Ghulam Farid.
- Publisher: Islam International Publications Limited.
- Edition inspected: 2006.
- Official source: https://files.alislam.cloud/pdf/Dictionary-Quran.pdf
- PDF length reported by the source: 880 pages.

### Inspected sections and app lesson mapping

| Book section | Reference | App lesson | Content basis |
|---|---|---|---|
| Foreword | PDF pages 2–3 | Using the Dictionary of the Holy Qur’an | The editor describes a dictionary covering more than 1,400 Arabic roots and Qur’anic derivatives, with verse references; the work also functions as a concordance. |
| Entry Alif | Printed p. 1; PDF p. 34 | Using the Dictionary of the Holy Qur’an | The entry illustrates that a written form may have different grammatical functions and meanings in context. |

The dictionary lesson teaches users to inspect roots, forms, contextual senses and verse occurrences rather than relying on a single English gloss.

## Verified source C: The Holy Quran with English Translation and Commentary, Volume 1

- Commentary author: Hazrat Mirza Bashir-ud-Din Mahmud Ahmad (Khalifatul Masih II); publisher's note explains the editorial basis and compilation.
- Publisher: Islam International Publications Limited.
- Edition inspected: 2018.
- Official source: https://files.alislam.cloud/pdf/Five-Volume-Commentary-Vol-1.pdf
- PDF length reported by the source: 817 pages.
- Volume coverage: Al-Fatihah and Al-Baqarah.

### Inspected sections and app lesson mapping

| Book section | Printed page range | App lesson | Content basis |
|---|---:|---|---|
| Chapter 1: Al-Fatihah — names and significance; subject matter; relation to the rest of the Qur’an | 1–4 | Al-Fatihah: An Introduction to the Qur’an | The commentary explains the chapter’s names, its role as prayer and opening, and its summary of major Qur’anic themes. |
| Bismillah commentary | 6–9 | Bismillah: Beginning in the Name of Allah | The commentary’s explanation of approaching Qur’anic study with pure motives and seeking God’s help, alongside its arguments about the formula’s place in Qur’anic structure. |
| Connection with Al-Fatihah (Al-Baqarah introduction) | 29 onward | Arrangement of Surahs and Verses (cross-reference) | The commentary links Al-Baqarah’s opening with Al-Fatihah’s prayer for guidance. This cross-reference supports, but does not replace, the lesson sourced to the Introduction to the Study of the Holy Quran. |

The two new lessons summarize the commentary’s explanations and are explicitly attributed to it. They must not be presented as the literal translation of the Qur’an.

## Current verified integration

The app's `LearningCatalog.kt` now contains eight source-attributed lessons derived from the inspected sections above. These lessons are short paraphrased study guides with named authors and page references. They do not reproduce substantial copyrighted passages.

Latest commits:
- Source-derived Qur’an study lessons: https://github.com/Starfire-ai/The-Holy-Qur-an/commit/d50c587b29b51774079ccfe019b4b61e226d9f0f
- Qur’anic Arabic dictionary lesson: https://github.com/Starfire-ai/The-Holy-Qur-an/commit/c7552e261c6b489b4b29d8d7283d44be4292b14c
- Al-Fatihah commentary lessons: https://github.com/Starfire-ai/The-Holy-Qur-an/commit/fd96029f1a54c75014c7267cfed63b59e0142c0f

## Not yet verified

- Full page-by-page extraction of either book.
- The remaining 11 learning PDFs in the source register.
- The previously reported 550 pages of partial extraction; those counts have not been independently audited.
- Automatic live recitation error detection and red word highlighting.
- A release build or physical-device test after these latest lesson changes.

## Extraction rules for the remaining books

1. Prefer the official Alislam publication or the exact edition listed in the source register.
2. Record title, author/editor, publisher, edition, PDF page and printed page separately.
3. Extract headings, lesson structure, examples, references and key concepts before drafting app lessons.
4. Paraphrase concisely and attribute each lesson to its source. Do not copy substantial copyrighted passages into the APK without permission.
5. Keep Qur’an text, translation, commentary, Hadith, editor notes and modern explanations distinct.
6. Mark inaccessible, scanned or OCR-corrupted pages as unresolved; never count them as extracted.
