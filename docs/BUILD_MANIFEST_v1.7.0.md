# Build manifest — THE HOLY QUR’AN 1.7.0

- Package: `org.theholyquran.app`
- Version name: `1.7.0`
- Version code: `27`
- Build variant: Release
- Build result: `BUILD SUCCESSFUL`
- APK path in build workspace: `app/build/outputs/apk/release/app-release.apk`
- APK size: 70,675,816 bytes
- APK SHA-256: `2ed738e8f315e2f6ee5d32f4439a26ab46a4b005f9953635f744cf3e9cf0b70d`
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

## Build and test status

- GitHub Actions Android build-validation run #17 for commit `183cd0b586be090a76dafa35717b7cf277116e65`: success.
- Local signed release build after the 1.7.0 version bump: success.
- APK signature verification: success.
- Package/version and required asset inspection: success.
- Physical-device installation and playback testing: not performed; no Android device was connected to the build session.
- Automatic live recitation-error detection and red word highlighting remain unimplemented.

This manifest records a verified build artifact, not a claim that the app has passed real-device acceptance testing.
