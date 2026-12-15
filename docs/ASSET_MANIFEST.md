# Local build assets

The three Qur’an PDFs below are supplied source documents. They are included in the built APK but intentionally excluded from the public Git repository. To reproduce the build, place them in `app/src/main/assets/quran/source/` with the exact filenames below.

| File | Bytes | SHA-256 |
|---|---:|---|
| `Holy-Quran-Arabic-Only.pdf` | 17,022,430 | `f4e799baec3db8ee8b49b7e1f2b4deef30edca6b7df094cc66d7c7eb2f95e224` |
| `Holy-Quran-Asante-Twi.pdf` | 32,204,743 | `777a716abda2b811f7017bcfbeaa82f9611fc9416e55cd1de6c5a08456bcca1b` |
| `Holy-Quran-English-Sher-Ali.pdf` | 18,597,296 | `77f19bafbd239d6db9c600aa8fc4257453ba14cc46b97c6d49997472d1f84210` |

The recitation catalogue `app/src/main/assets/recitation/qari_tracks.json` is version-controlled. It contains 558 Alislam audio titles and stream URLs only; it contains no audio files.
