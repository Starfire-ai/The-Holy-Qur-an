# Companion offline audio library

THE HOLY QUR'AN uses a separately installable companion package (org.theholyquran.audiolibrary) for long-form recitations. Both APKs are signed with the same release certificate. A signature-protected, read-only ContentProvider exposes the catalogue and packaged audio to the main app. Playback is local and offline; no streaming, runtime downloading, internet permission or manual file importing is used.

## Alislam reciters

The app's reciter selector is restricted to the three reciters listed in Alislam's Digital Library:

1. Maulana Feroz Alam — 30 parts with English translation.
2. Aiman Almaliki — 30 recitation-only parts.
3. Qari Muhammad Ashiq — 558 chapter/Ruku audio tracks from the English audio library.

## Encoding and storage

- Feroz Alam and Aiman Almaliki recordings are mono AAC at 32 kbps / 24 kHz.
- Qari Muhammad Ashiq's tracks use verified mono AAC where duration matched the official source; the remaining tracks retain Alislam's original low-bitrate MP3 files.
- The complete referenced audio library is approximately 2.09 GiB. The main APK remains targeted at 20–70 MB; the companion package carries the recordings.

## Installation

Install the main app and companion audio package. Open Recitation, choose one of the three Alislam reciters, search the track list if needed, select a track and play offline.

## Verification status

- Catalogue contains 618 tracks: 30 Feroz Alam, 30 Aiman Almaliki and 558 Qari Muhammad AshiֻǱ˞