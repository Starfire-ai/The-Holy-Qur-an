# Build manifest — THE HOLY QUR’AN 1.7.0

- Package: `org.theholyquran.app`
- Version name: `1.7.0`
- Version code: `27`
- Build variant: Release
- Build result: `BUILD SUCCESSFUL`
- APK path in build workspace: `app/build/outputs/apk/release/app-release.apk`
- APK size: 70,675,816 bytes
- APK SHA-256: `2f57d94e0bb37c50ab4d2adb6b1e86ba9f01efba269be3a46ac906f626c9eacf`
- APK signing: verified with APK Signature Scheme v2; one signer.
- Signing certificate SHA-256: `a65a849968e2dd66c7a88641ed26629bf6bd6cdc550458e439a05a71c762d710`
- Signing certificate matches the certificate on the previous release APK found in the project workspace.

## Included Qur’an editions

| Asset | Bytes |
|---|---:|
| `Holy-Quran-English-Sher-Ali.pdf` | 18,597,296 |
| `Holy-Quran-Arabic-Only.pdf` | 17,022,430 |
| `Holy-Quran-Asante-Twi.pdf` | 32,204,743 |

The three asset sizes match the project source register. The APK also includes the 67,357-byte Qari track catalogue. Recitation MP3 files are not bundled; approved recitations stream from the selected Alislam sources.

## Manual recitation review checklist

The release includes a locally saved manual review checklist based on the verified Qa‘idah material: letter sounds (p. 6), tanwin (p. 41), silent-letter examples (p. 45), and correct Arabic syllables/accent (Qaida Tartil-ul-Qur’an, p. 2). The checklist is not an automatic recitation scorer; live error detection and red word highlighting remain unimplemented.

## Build and test status

- GitHub Actions Android build-validation run #20 for commit `045dde4e2ea026dc0ad50693746b9681da5479ac` (including the manual recitation-review checklist): success.
- Local signed release build after the 1.7.0 version bump: success.
- APK signature verification: success.
- Package/version and required asset inspection: success.
- Physical-device installation and playback testing: not performed; no Android device was connected to the build session.
- Automatic live recitation-error detection and red word highlighting remain unimplemented.

This manifest records a verified build artifact, not a claim that the app has passed real-device acceptance testing.
