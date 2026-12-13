# PunctuOwlity: Event Tracking

PunctuOwlity is a personal event tracker by Alysha Pursley. The project includes an Android application and a static browser companion with a shared visual interface, separate local persistence, and platform-specific reminder behavior.

## Project structure

| Directory | Purpose |
| --- | --- |
| `./` | Browser application, articles, case study and policy pages |
| `android-app/` | Android Gradle application with bundled interface and native Java services |
| `Original/android-app/` | Preserved original Android source |
| `.github/workflows/` | Combined-repository APK build and dependency verification workflows |

## Run the web application

Serve the repository root over HTTPS or localhost. For local development, run `python -m http.server 8000` from the repository root and open `http://localhost:8000/`. Secure-context browser cryptography is used for password hashing. The browser application does not require a backend; browser accounts and records remain local to the browser profile and do not synchronize with Android accounts.

## Build the Android application

Open `android-app/` in Android Studio using Android SDK 35, JDK 17 and Gradle 8.11.1. Alternatively, push the complete repository to GitHub, select **Actions > PunctuOwlity Android Build > Run workflow**, and download the debug APK artifact from a successful run. The root workflows build the Android app from `android-app/`.

The Android interface is bundled with the app, and native Java services handle account validation, SQLite data, SMS permissions and scheduled reminders. The browser reminder feature does not send SMS. Reminders are not guaranteed delivery services. Device permission, session, power management and carrier conditions may affect delivery.

## Writing and design

| Publication | Sections |
| --- | ---: |
| Product Planning and Design | 9 |
| Early Design and Feature Decisions | 9 |
| Adapting the Android App for the Web | 9 |
| Implementing Event Reminders | 8 |
| Full case study | 12 |

Android builds package the root publication HTML, CSS, reading interactions and evidence images automatically; only platform-specific overrides are stored separately. The original chapter colors, animated covers, reading progress and shared menu style remain in place. Current-source screenshots and technical illustrations are identified in `assets/evidence/README.md`.

## Release validation

See [RELEASE-REVIEW.md](RELEASE-REVIEW.md) for completed checks, changes and outstanding device/build verification. The source is provided under [LICENSE.txt](LICENSE.txt); see [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for applicable third-party notices.
