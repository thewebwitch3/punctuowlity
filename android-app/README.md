# PunctuOwlity Android application

This updated Android application packages the existing web interface locally and uses Android WebView to render the same page layouts, styles, animations and interactions. It is an Android Gradle application, not a link to the hosted website. The original native source remains under [`../Original/android-app`](../Original/android-app).

The native adapter connects the shared UI to the existing SQLite account and event database, password hashing, session checks, SMS permission and alarm scheduling. Only bundled pages can execute JavaScript in the WebView; Google Fonts subresources are allowed for the existing typography. Offline fonts fall back to the stylesheet defaults.

## Build

Open this `android-app` directory in Android Studio, install Android SDK 35, synchronize Gradle and run the `app` configuration on a device or emulator. The original repository does not include Gradle wrapper scripts or the wrapper JAR, so use Android Studio's Gradle distribution or generate a wrapper with a compatible local Gradle installation.

## Validation status

Bundled styles match the web version byte for byte. JavaScript syntax and local asset references were checked. Native compilation, runtime permissions, SMS delivery, WebView interaction fidelity and device testing require an Android SDK and device/emulator and have not been verified here. The original source and existing SQLite schema are retained. Test with a backup of any important device data before installing an upgrade.

## Security and APK build integration

Merged from the supplied Android APK Sonar Security Fixes archive. The supplied README contained only its title; changes were determined by file comparison.

- Explicitly disallow cleartext HTTP traffic while retaining the local HTTPS WebView interface and existing HTTPS font access.
- Enable Gradle dependency locking; restore the Gradle 8.11.1 wrapper configuration, dependency lock/checksum generation workflow, structural validator, Event unit tests, APK build/signature/checksum/report workflow, and Play Store artwork.
- Preserve the newer database ownership checks, authentication expiry and throttling, password validation, scoped reminder handling, backup exclusions, current version (1.0.4), and web-derived design. The older native layouts and less restrictive Java code were not copied over.

The GitHub Actions workflows live only at the repository root. Keep the complete repository when building: Gradle assembles the shared web assets from the parent directory and overlays Android-specific files. Run the dependency-lock workflow manually to generate actual resolved lockfiles and verification metadata; inspect the generated dependency checksums against trusted sources before relying on them. The supplied archive contained neither generated lockfiles nor verification metadata, nor a wrapper JAR or scripts. CI has not been executed locally. No Sonar configuration or scan results were included in the supplied archive.
