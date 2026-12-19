<!--
File: README.md
Document Title: PunctuOwlity
Author: Alysha Pursley
Date: December 2026
-->

<div align="center">

<img src="assets/punctuowlity-logo.png" alt="PunctuOwlity owl logo" width="512px" height="auto">

<h1>PunctuOwlity: Event Tracking 🦉</h1>

<p>
   <a href="../../stargazers"><img src="https://img.shields.io/github/stars/thewebwitch3/punctuowlity?style=for-the-badge&amp;label=Stars" alt="Stars"></a>
   <a href="../../forks"><img src="https://img.shields.io/github/forks/thewebwitch3/punctuowlity?style=for-the-badge&amp;label=Forks" alt="Forks"></a>
   <a href="../../issues"><img src="https://img.shields.io/github/issues/thewebwitch3/punctuowlity?style=for-the-badge&amp;label=Issues" alt="Issues"></a>
   <a href="../../commits/main"><img src="https://img.shields.io/github/last-commit/thewebwitch3/punctuowlity?style=for-the-badge&amp;label=Last%20Commit" alt="Last Commit"></a>
   <a href="../../"><img src="https://img.shields.io/github/repo-size/thewebwitch3/punctuowlity?style=for-the-badge&amp;label=Repo%20Size" alt="Repo Size"></a>
   <a href="../../"><img src="https://img.shields.io/github/languages/top/thewebwitch3/punctuowlity?style=for-the-badge&amp;label=Top%20Language" alt="Top Language"></a>
</p>

<p>
   <img src="https://img.shields.io/badge/Java-007396?style=for-the-badge&amp;logo=openjdk&amp;logoColor=white" alt="Java">
   <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&amp;logo=android&amp;logoColor=white" alt="Android">
   <img src="https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&amp;logo=sqlite&amp;logoColor=white" alt="SQLite">
   <img src="https://img.shields.io/badge/HTML5-E34F26?style=for-the-badge&amp;logo=html5&amp;logoColor=white" alt="HTML5">
   <img src="https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge&amp;logo=css3&amp;logoColor=white" alt="CSS3">
   <img src="https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&amp;logo=javascript&amp;logoColor=black" alt="JavaScript">
   <img src="https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&amp;logo=gradle&amp;logoColor=white" alt="Gradle">
   <img src="https://img.shields.io/badge/GitHub%20Actions-2088FF?style=for-the-badge&amp;logo=githubactions&amp;logoColor=white" alt="GitHub Actions">
</p>

<p><strong>A native Android event-tracking application built with Java and SQLite. It features account creation, login, data storage, event management, and SMS reminders. A responsive, interactive browser demo allows visitors to explore its interface and experience its core functionality without an Android device or emulator.</strong></p>

<p><a href="https://thewebwitch3.github.io/punctuowlity/">Open the live project</a> · <a href="../../">View the repository</a> · <a href="../../issues/new/choose">Report an issue or request an addition</a></p>

</div>

---

## Table of Contents 📖

- [Project Overview 🔎](#project-overview)
  - [Purpose 🎯](#purpose)
  - [Design Style and Inspiration 🎨](#design-style-and-inspiration)
  - [Main Color Palette 🌈](#main-color-palette)
  - [Preview Screenshots 🖼️](#preview-screenshots)
- [Key Features ✨](#key-features)
- [Tech Stack 🛠️](#tech-stack)
- [Live Demo 🚀](#live-demo)
- [Installation 📦](#installation)
  - [Local Use 💻](#local-use)
  - [GitHub Pages Deployment 🌐](#github-pages-deployment)
  - [Android Installation and APK Build 📱](#android-installation)
- [Usage 🧭](#usage)
- [Project Structure 🗂️](#project-structure)
  - [Pages Included 📄](#pages-included)
  - [Core Files and Architecture 🧩](#core-files-and-architecture)
  - [File and Folder Structure 🌳](#file-and-folder-structure)
- [Event and Reminder Model ⏰](#event-and-reminder-model)
- [Customization Guide 🎨](#customization-guide)
- [Accessibility and Browser Compatibility ♿](#accessibility-and-browser-compatibility)
- [Repository Relationship 🔗](#repository-relationship)
- [Security and Build Verification 🔐](#security-and-build-verification)
- [Project Scope and Limitations 📌](#project-scope-and-limitations)
- [Possible Future Enhancements 💡](#possible-future-enhancements)
- [Contributing 🤝](#contributing)
  - [Reporting Issues 🐛](#reporting-issues)
  - [Requesting Additions 📝](#requesting-additions)
- [License 📜](#license)
- [Important Links 🔗](#important-links)
- [Attribution ℹ️](#attribution)

---

<a id="project-overview"></a>

<details open>
<summary><h2><strong>Project Overview 🔎</strong></h2></summary>

**PunctuOwlity** is a personal event-tracking application that brings upcoming dates, appointments, birthdays, trips and reminders into one organized interface. The repository contains the root-level browser application, the updated Android mobile application, and the preserved original Android implementation.

I developed the project around a simple workflow: create an account, record an event, find it by month or category, and decide whether a reminder is appropriate. The current Android application shares the web interface without depending on the hosted website. Native Java services handle device-local accounts, SQLite records and SMS scheduling, while the browser uses its own local data and browser capabilities.

The project also includes four technical articles and a case study documenting design decisions, implementation details and platform trade-offs.

</details>


<a id="purpose"></a>

<details open>
<summary><h3><strong>Purpose 🎯</strong></h3></summary>

I created **PunctuOwlity** to make keeping track of personal commitments less cumbersome. Instead of requiring a full calendar or scheduling service, the application focuses on recording essential event information, finding upcoming commitments, and making reminder preferences explicit. I also wanted the project to demonstrate how an Android application can evolve into a browser-accessible experience while preserving platform-specific capabilities and maintaining a consistent visual identity.

</details>


<a id="design-style-and-inspiration"></a>

<details open>
<summary><h3><strong>Design Style and Inspiration 🎨</strong></h3></summary>

The owl identity combines a playful visual personality with a practical event-management interface. Pale blue surfaces, navy outlines, coral and turquoise accents, decorative serif typography and a dark event-card area distinguish the application from a conventional calendar dashboard.

The publications extend that visual language into a book-inspired reading experience: dimensional covers, oversized animated section numbers, offset shadows, angled color bands, scroll-linked motion and reading-progress controls. The interface uses Aref Ruqaa, Berkshire Swash and Cormorant Upright, with Cormorant Infant and Inter in the shared editorial design. The Android app packages the same styles and animations rather than maintaining an independent visual theme.

</details>


<a id="main-color-palette"></a>

<details open>
<summary><h3><strong>Main Color Palette 🌈</strong></h3></summary>

The palette below comes from [`styles/base.css`](styles/base.css) and [`styles/pages/articles.css`](styles/pages/articles.css). The two navy values belong to different layers of the existing design.

| Swatch | Hex | CSS token / color | Specific use in the interface |
| --- | --- | --- | --- |
| ![#000050](https://img.shields.io/badge/-%20-000050?style=flat-square) | `#000050` | `--navy` | Operational interface text and primary outlines. |
| ![#F1575D](https://img.shields.io/badge/-%20-F1575D?style=flat-square) | `#F1575D` | `--coral / --w-coral` | Coral accents, publication bands and section-number shadows. |
| ![#2FC7C9](https://img.shields.io/badge/-%20-2FC7C9?style=flat-square) | `#2FC7C9` | `--turquoise / --w-teal` | Turquoise accents, reading progress and section bands. |
| ![#C7D8EA](https://img.shields.io/badge/-%20-C7D8EA?style=flat-square) | `#C7D8EA` | `--page / --w-page` | Pale blue page canvas. |
| ![#2F3653](https://img.shields.io/badge/-%20-2F3653?style=flat-square) | `#2F3653` | `--events-background / --w-slate` | Dark event-list and publication-card backgrounds. |
| ![#FFFFFF](https://img.shields.io/badge/-%20-FFFFFF?style=flat-square) | `#FFFFFF` | `--white` | Cards, paper surfaces and light section numbers. |
| ![#4F4F4F](https://img.shields.io/badge/-%20-4F4F4F?style=flat-square) | `#4F4F4F` | `--grid` | Defined neutral grid token in the base palette. |
| ![#03B0A3](https://img.shields.io/badge/-%20-03B0A3?style=flat-square) | `#03B0A3` | `--success` | Success-state icons. |
| ![#990000](https://img.shields.io/badge/-%20-990000?style=flat-square) | `#990000` | `--danger` | Error-state icons. |
| ![#272727](https://img.shields.io/badge/-%20-272727?style=flat-square) | `#272727` | `--toast-background` | Toast feedback background. |
| ![#8E8E8E](https://img.shields.io/badge/-%20-8E8E8E?style=flat-square) | `#8E8E8E` | `--field-border` | Form-field borders. |
| ![#0B0B5E](https://img.shields.io/badge/-%20-0B0B5E?style=flat-square) | `#0B0B5E` | `--w-navy` | Editorial outlines, book spine, text and dark section bands. |
| ![#4AA3C4](https://img.shields.io/badge/-%20-4AA3C4?style=flat-square) | `#4AA3C4` | `--w-sky` | Pacific blue section bands and accents. |
| ![#A63A42](https://img.shields.io/badge/-%20-A63A42?style=flat-square) | `#A63A42` | `--w-coral-ink` | Editorial unread indicators and hover emphasis. |
| ![#0F6F73](https://img.shields.io/badge/-%20-0F6F73?style=flat-square) | `#0F6F73` | `--w-teal-ink` | Editorial metadata, active tabs and read-state indicators. |
| ![#EEF1F9](https://img.shields.io/badge/-%20-EEF1F9?style=flat-square) | `#EEF1F9` | `--w-panel` | Defined light editorial panel token. |
| ![#EDF7FB](https://img.shields.io/badge/-%20-EDF7FB?style=flat-square) | `#EDF7FB` | `--w-pill` | Pale editorial paper layers and button hover surfaces. |

**Publication section colors**

| Background | Number | Shadow |
| --- | --- | --- |
| Turquoise | White | Coral |
| Coral | Editorial navy | Turquoise |
| Pacific blue | Coral | Editorial navy |
| Editorial navy | Pacific blue | White |

</details>


<a id="preview-screenshots"></a>

<details open>
<summary><h3><strong>Preview Screenshots 🖼️</strong></h3></summary>

The following current-source browser captures illustrate event-card hierarchy and the responsive publication interface. They use illustrative records and are not historical Android device captures. See the [visual evidence notes](assets/evidence/README.md) for capture details.

#### 🖼️ Screenshot Gallery

<div align="center">

<a href="assets/evidence/current-event-grid.webp"><img src="assets/evidence/current-event-grid.webp" alt="Event grid and event card hierarchy" width="75%"></a>

<a href="assets/evidence/current-articles-desktop.webp"><img src="assets/evidence/current-articles-desktop.webp" alt="Desktop article index" width="68%"></a>
<a href="assets/evidence/current-articles-mobile.webp"><img src="assets/evidence/current-articles-mobile.webp" alt="Phone-width article index" width="25%"></a>

<a href="assets/evidence/current-reminder-preferences.webp"><img src="assets/evidence/current-reminder-preferences.webp" alt="Browser reminder preferences and consent interface" width="55%"></a>

</div>

</details>

---

<a id="key-features"></a>

<details open>
<summary><h2><strong>Key Features ✨</strong></h2></summary>

- **Create and sign in to device-local or browser-local accounts**
- **Create, edit and delete personal events with dates, times and categories**
- **Browse events by month, search by title and filter by category**
- **Manage account information and reminder preferences**
- **Schedule native Android SMS reminders with consent and permission checks**
- **Store browser reminder preferences without sending SMS**
- **Explore four technical articles and a comprehensive case study with interactive reading progress**
- **Share responsive styles, animated covers and navigation across web and Android**
- **Build an installable Android debug APK using GitHub Actions**
- **Preserve the original Android implementation separately**

</details>

---

<a id="tech-stack"></a>

<details open>
<summary><h2><strong>Tech Stack 🛠️</strong></h2></summary>

| Technology | Role |
| --- | --- |
| HTML5, CSS3, JavaScript | Root-level browser interface, event management and publications |
| Web Crypto API | Browser PBKDF2 password derivation |
| Local Storage and Session Storage | Browser-local accounts, events, preferences and session state |
| Java / Android SDK | Native application, account validation, persistence and reminder services |
| Android WebView | Locally packaged shared interface and native bridge |
| SQLite | Native Android account and event database |
| AlarmManager / SMS APIs | Native reminder scheduling and delivery |
| Gradle 8.11.1 / JDK 17 | Android build environment; app source targets Java 11 compatibility |
| AndroidX / Material Components | Android UI and supporting libraries |
| JUnit / Python | Event unit tests and structural validation |
| GitHub Actions / GitHub Pages | APK builds, dependency maintenance and static site hosting |

</details>

---

<a id="live-demo"></a>

<details open>
<summary><h2><strong>Live Demo 🚀</strong></h2></summary>

Open the [published web application](https://thewebwitch3.github.io/punctuowlity/) when GitHub Pages is enabled for the repository. The browser application is independent of the Android APK and does not require a server-side application backend.

The [Android build workflow](../../actions/workflows/android-build.yml) produces the installable debug APK; see Installation below. The APK is a build artifact, not a Google Play production release.

</details>

---

<a id="installation"></a>

<details open>
<summary><h2><strong>Installation 📦</strong></h2></summary>

The web project runs directly from the repository root. Android compilation requires the complete repository because the Android build packages the shared root assets.

</details>


<a id="local-use"></a>

<details open>
<summary><h3><strong>Local Use 💻</strong></h3></summary>

1. Clone or download the complete repository.
2. Open a terminal at the repository root.
3. Run `python -m http.server 8000` (or `python3 -m http.server 8000`).
4. Open `http://localhost:8000/` in a browser.

Use localhost or HTTPS so the Web Crypto API is available. No npm installation or backend server is needed.

</details>


<a id="github-pages-deployment"></a>

<details open>
<summary><h3><strong>GitHub Pages Deployment 🌐</strong></h3></summary>

Enable **Settings → Pages → Deploy from a branch → main → / (root)**. Keep `index.html`, `.nojekyll`, `assets/`, `pages/`, `scripts/` and `styles/` at their existing locations. Internal links use relative paths. GitHub Pages does not compile or execute the Android source.

</details>


<a id="android-installation"></a>

<details open>
<summary><h3><strong>Android Installation and APK Build 📱</strong></h3></summary>

**GitHub Actions (no local Android SDK required)**

1. Open the repository's Actions tab.
2. If dependency lockfiles or verification metadata are absent, run **Generate Gradle Dependency Locks** on `main`. Review the generated checksums against trusted sources and retain the committed files. Branch protection may require a separate review or commit.
3. Run **PunctuOwlity Android Build** on `main`, or open its successful automatic run.
4. Download `PunctuOwlity-verified-debug-apk` under Artifacts (30-day retention).
5. Extract the archive and install `app/build/outputs/apk/debug/app-debug.apk` on an Android device. Allow installation from that source if prompted.

**Local Android build**

Open `android-app/` in Android Studio with JDK 17, Android SDK 35 and Gradle 8.11.1. Keep the parent web project intact. The repository contains wrapper configuration but not the wrapper scripts or JAR; use a compatible installed Gradle distribution. From `android-app/`, run:

```bash
gradle testDebugUnitTest
gradle assembleDebug
```

The APK output is `android-app/app/build/outputs/apk/debug/app-debug.apk` relative to the repository root. Version 1.0.4 (version code 5) targets Android 15 / API 35 and declares Android 5.0 / API 21 as its minimum. Test on actual devices before relying on compatibility or reminder delivery.

</details>

---

<a id="usage"></a>

<details open>
<summary><h2><strong>Usage 🧭</strong></h2></summary>

Open the homepage, proceed to sign in or create an account, and choose a reminder preference. From the event dashboard, use the month controls, category filters and search field to locate events. Add an event with its title, date, time and category (General, Birthday, Appointment or Trip); use the card actions to edit or delete it. Account settings allow profile and preference management.

In Android, SMS delivery requires consent, permission, a valid recipient and a scheduled eligible event. The browser does not send SMS or guarantee background reminders. Articles and the case study can be explored independently through their reading navigation, progress indicators and section-completion controls.

</details>

---

<a id="project-structure"></a>

<details open>
<summary><h2><strong>Project Structure 🗂️</strong></h2></summary>

The web application lives at the root, with the Android application in `android-app/` and historical source in `Original/android-app/`. Shared assets are packaged during Android compilation rather than copied into a second maintained web project.

</details>


<a id="pages-included"></a>

<details open>
<summary><h3><strong>Pages Included 📄</strong></h3></summary>

| Page / Area | Purpose |
| --- | --- |
| `index.html` | Public project homepage and application entry. |
| `404.html` | Custom not-found page. |
| `pages/index.html` | Sign-in interface. |
| `pages/signup.html` | Account creation form. |
| `pages/events.html` | Monthly event dashboard, search, categories and card actions. |
| `pages/add-event.html` | Add/edit form with date, time, category and reminder controls. |
| `pages/account.html` | Account settings and profile management. |
| `pages/sms.html` | Browser reminder preferences; Android overrides this with native SMS consent. |
| `pages/articles.html` | Searchable, interactive publication index. |
| `pages/article-product-planning-and-design.html` | Product planning and design (9 sections). |
| `pages/article-early-design-and-feature-decisions.html` | Early design and feature decisions (9 sections). |
| `pages/article-responsive-conversion.html` | Android-to-web adaptation (9 sections). |
| `pages/article-useful-reminders.html` | Reminder implementation (8 sections). |
| `pages/case-study.html` | Full project case study (12 sections). |
| `pages/article-product-vision.html` | Compatibility redirect to the planning article. |
| `pages/article-early-decisions.html` | Compatibility redirect to the early-design article. |
| `pages/privacy.html` | Privacy and data handling notice. |
| `pages/terms.html` | Terms of use. |
| `pages/licenses.html` | Licenses and attribution. |

</details>


<a id="core-files-and-architecture"></a>

<details open>
<summary><h3><strong>Core Files and Architecture 🧩</strong></h3></summary>

**Stylesheets**

| File | Specific responsibility |
| --- | --- |
| `styles/base.css` | Typography, design tokens, focus and basic layout. |
| `styles/components/article-card.css` | Article preview styling. |
| `styles/components/buttons.css` | Shared buttons and actions. |
| `styles/components/content.css` | Content layouts. |
| `styles/components/event-card.css` | Event card layout and actions. |
| `styles/components/feedback.css` | Validation and toast presentation. |
| `styles/components/forms.css` | Reusable field styling. |
| `styles/components/icons.css` | Icon dimensions and states. |
| `styles/components/logo.css` | Logo presentation. |
| `styles/components/menu.css` | Dropdown and menu icon styling. |
| `styles/components/topbar.css` | Shared navigation header. |
| `styles/pages/account.css` | Account settings layout. |
| `styles/pages/add-event.css` | Event form and picker styling. |
| `styles/pages/articles.css` | Editorial layout, animated covers, section colors and reading controls. |
| `styles/pages/events.css` | Event dashboard and responsive grid. |
| `styles/pages/index.css` | Entry and sign-in layouts. |
| `styles/pages/legal.css` | Legal-page styling. |
| `styles/pages/signup.css` | Account creation layout. |
| `styles/pages/sms.css` | Reminder preference layout. |
| `styles/shared.css` | Imports common styles and font families. |

**JavaScript components, core and page controllers**

| File | Specific responsibility |
| --- | --- |
| `scripts/components/article-card.js` | Article metadata and reusable summary cards. |
| `scripts/components/content-nav.js` | Navigation among publications and project content. |
| `scripts/components/event-card.js` | Event-card construction and actions. |
| `scripts/components/feedback.js` | Toast and validation feedback. |
| `scripts/components/icons.js` | Reusable SVG icon creation. |
| `scripts/components/menu.js` | Shared dropdown and interaction handling. |
| `scripts/components/password-toggle.js` | Password visibility controls. |
| `scripts/components/topbar.js` | Shared header and back navigation. |
| `scripts/core/account-storage.js` | Browser-local account persistence. |
| `scripts/core/bootstrap.js` | Shared initialization and page dispatch. |
| `scripts/core/core.js` | Event normalization, account ownership, storage keys and session helpers. |
| `scripts/core/password-security.js` | PBKDF2-SHA256 credential hashing and legacy migration. |
| `scripts/pages/account-page.js` | Account settings validation and persistence. |
| `scripts/pages/event-form-page.js` | Event creation/editing and validation. |
| `scripts/pages/events-page.js` | Monthly filtering, search, sorting and event actions. |
| `scripts/pages/login-page.js` | Credential verification and session initialization. |
| `scripts/pages/signup-page.js` | New-account validation and hashed credential storage. |
| `scripts/pages/sms-page.js` | Browser reminder preference and permission handling. |
| `scripts/pages/writing-page.js` | Publication filtering, scroll effects, section navigation and reading progress. |

**Android Java source**

| File | Specific responsibility |
| --- | --- |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/AccountActivity.java` | Native account settings activity. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/AddEventActivity.java` | Native event editing activity. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/DatabaseHelper.java` | SQLite schema, account validation and owner-scoped event operations. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/Event.java` | Native event data model. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/LoginActivity.java` | Native login activity and entry routing. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/MainActivity.java` | Android event-list activity. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/NativeBridge.java` | Exposes account, event and preference operations to trusted bundled JavaScript. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/PasswordHasher.java` | Native PBKDF2 password derivation and legacy migration. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/ProjectContentActivity.java` | Hosts the locally bundled WebView and restricts navigation/resource access. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/ReminderScheduler.java` | Schedules and cancels Android reminder alarms. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/SignupActivity.java` | Native signup activity. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/SmsPermissionActivity.java` | Native SMS permission and preference activity. |
| `android-app/app/src/main/java/com/alyshapursley/punctuowlity/SmsReminderReceiver.java` | Revalidates eligible reminders before attempting SMS delivery. |

**Build, validation and project documentation**

| File / Area | Specific responsibility |
| --- | --- |
| `android-app/app/build.gradle` | Configures Android SDKs, dependencies and shared asset packaging. |
| `android-app/app/src/main/web-overrides/` | Platform-specific HTML and JavaScript overlaid on shared root assets. |
| `android-app/app/src/main/AndroidManifest.xml` | Permissions, activities, receiver and application security configuration. |
| `android-app/gradle/libs.versions.toml` | Gradle dependency version catalog. |
| `android-app/scripts/validate_android_project.py` | Checks Android structure and resources. |
| `android-app/app/src/test/` | JUnit event-model tests. |
| `.github/workflows/android-build.yml` | Validates, tests, builds and verifies the debug APK. |
| `.github/workflows/dependency-locks.yml` | Generates dependency locks and checksum metadata. |
| `Original/android-app/` | Preserved historical native source. |
| `RELEASE-REVIEW.md` | Source-review history and outstanding runtime checks. |

</details>


<a id="file-and-folder-structure"></a>

<details open>
<summary><h3><strong>File and Folder Structure 🌳</strong></h3></summary>

```text
punctuowlity/
├── .github/
│   └── workflows/
│       ├── android-build.yml
│       └── dependency-locks.yml
├── android-app/
│   ├── app/
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── java/
│   │   │   │   ├── res/
│   │   │   │   ├── web-overrides/
│   │   │   │   ├── AndroidManifest.xml
│   │   │   │   └── ic_launcher_applogo-playstore.png
│   │   │   └── test/
│   │   ├── build.gradle
│   │   └── proguard-rules.pro
│   ├── gradle/
│   │   ├── wrapper/
│   │   │   └── gradle-wrapper.properties
│   │   └── libs.versions.toml
│   ├── scripts/
│   │   └── validate_android_project.py
│   ├── build.gradle
│   ├── gradle.properties
│   ├── README.md
│   └── settings.gradle
├── assets/
│   ├── evidence/
│   │   ├── current-articles-desktop.webp
│   │   ├── current-articles-mobile.webp
│   │   ├── current-event-grid.webp
│   │   ├── current-reminder-preferences.webp
│   │   ├── platform-architecture.svg
│   │   └── README.md
│   ├── icons.svg
│   ├── phone-events.webp
│   ├── phone-login.webp
│   ├── phone-signup.webp
│   └── punctuowlity-logo.png
├── licenses/
│   └── PROPRIETARY-LICENSE.txt
├── Original/
│   └── android-app/
├── pages/
│   ├── account.html
│   ├── add-event.html
│   ├── article-early-decisions.html
│   ├── article-early-design-and-feature-decisions.html
│   ├── article-product-planning-and-design.html
│   ├── article-product-vision.html
│   ├── article-responsive-conversion.html
│   ├── article-useful-reminders.html
│   ├── articles.html
│   ├── case-study.html
│   ├── events.html
│   ├── index.html
│   ├── licenses.html
│   ├── privacy.html
│   ├── signup.html
│   ├── sms.html
│   └── terms.html
├── scripts/
│   ├── components/
│   │   ├── article-card.js
│   │   ├── content-nav.js
│   │   ├── event-card.js
│   │   ├── feedback.js
│   │   ├── icons.js
│   │   ├── menu.js
│   │   ├── password-toggle.js
│   │   └── topbar.js
│   ├── core/
│   │   ├── account-storage.js
│   │   ├── bootstrap.js
│   │   ├── core.js
│   │   └── password-security.js
│   └── pages/
│       ├── account-page.js
│       ├── event-form-page.js
│       ├── events-page.js
│       ├── login-page.js
│       ├── signup-page.js
│       ├── sms-page.js
│       └── writing-page.js
├── styles/
│   ├── components/
│   │   ├── article-card.css
│   │   ├── buttons.css
│   │   ├── content.css
│   │   ├── event-card.css
│   │   ├── feedback.css
│   │   ├── forms.css
│   │   ├── icons.css
│   │   ├── logo.css
│   │   ├── menu.css
│   │   └── topbar.css
│   ├── pages/
│   │   ├── account.css
│   │   ├── add-event.css
│   │   ├── articles.css
│   │   ├── events.css
│   │   ├── index.css
│   │   ├── legal.css
│   │   ├── signup.css
│   │   └── sms.css
│   ├── base.css
│   └── shared.css
├── .gitignore
├── .nojekyll
├── 404.html
├── index.html
├── LICENSE.txt
├── README.md
├── RELEASE-REVIEW.md
└── THIRD_PARTY_NOTICES.md
```

The tree reflects the supplied root-level source ZIP; deep Android resource, Java, override, test and original-source directories are abbreviated for readability. Generated build outputs and dependency files created later by GitHub Actions are not part of this source snapshot.

</details>

---

<a id="event-and-reminder-model"></a>

<details open>
<summary><h2><strong>Event and Reminder Model ⏰</strong></h2></summary>

Events are stored with a date, time, title, category, owner and reminder state. The browser normalizes records, scopes them to the signed-in account and filters the selected month before sorting by date, time and title. Android persists its records in SQLite and routes shared interface actions through the native bridge.

A native reminder is scheduled or canceled as event settings change. The receiver rechecks the current event, ownership, preference and permissions before attempting delivery. Browser preferences are independent and may request browser notification permission; they are not an SMS gateway.

<div align="center">
<a href="assets/evidence/platform-architecture.svg"><img src="assets/evidence/platform-architecture.svg" alt="Shared interface with separate browser and Android persistence and reminder services" width="90%"></a>
</div>

</details>

---

<a id="customization-guide"></a>

<details open>
<summary><h2><strong>Customization Guide 🎨</strong></h2></summary>

Update shared visual tokens in `styles/base.css` and editorial tokens in `styles/pages/articles.css`. Keep reusable components in `scripts/components/`, storage and validation in `scripts/core/`, and page behavior in `scripts/pages/`. Preserve existing section IDs and progress keys when editing publications.

Android builds copy shared root assets through the `prepareWebAssets` Gradle task. For platform-specific behavior, modify the corresponding files in `android-app/app/src/main/web-overrides/` and the native Java layer. Rebuild the APK after changes; changing the hosted website does not automatically change an installed Android application. Test web and Android interactions separately.

</details>

---

<a id="accessibility-and-browser-compatibility"></a>

<details open>
<summary><h2><strong>Accessibility and Browser Compatibility ♿</strong></h2></summary>

The current interface includes visible focus indicators, accessible labels, keyboard-oriented controls, minimum touch-target sizing, responsive layout and reduced-motion styling. The publication review tested offline Chromium rendering at 390px and 1280px. This is not equivalent to a complete hosted-browser or native-device test. Check Safari, Chrome, Firefox, Edge and Android WebView on actual devices, particularly date/time pickers, motion, menu focus and reading progress. No WCAG certification is claimed.

</details>

---

<a id="repository-relationship"></a>

<details open>
<summary><h2><strong>Repository Relationship 🔗</strong></h2></summary>

This repository contains **one project with three source areas**:

- **Repository root:** current static web implementation and shared design assets.
- **`android-app/`:** current installable Android application with native Java services and locally bundled shared web interface.
- **`Original/android-app/`:** preserved original Android implementation for historical reference.

The current web and Android interfaces share source files, but use different storage and reminder runtimes. Accounts and event data do not synchronize between platforms. The original source is not the target of the root Android build workflow.

</details>

---

<a id="security-and-build-verification"></a>

<details open>
<summary><h2><strong>Security and Build Verification 🔐</strong></h2></summary>

The browser derives salted PBKDF2-SHA256 password hashes through Web Crypto. Android uses its own salted PBKDF2 implementation (`PBKDF2WithHmacSHA1` in the current source). Session expiry, login throttling, event ownership checks, Android backup exclusions, cleartext restrictions and WebView resource restrictions are included in the current implementation. Browser storage is not a protected server-side credential vault.

The root workflows validate resources, run unit tests, compile a debug APK, verify its signature and generate a SHA-256 checksum. The separate dependency workflow produces Gradle lockfiles and verification metadata. Keep reviewed generated files committed for reproducibility; no Sonar certification is claimed.

The separately supplied GitHub build artifact contains an APK reporting version 1.0.4, API 21 minimum and API 35 target. A successful build does not establish device behavior or delivery reliability. See [release review](RELEASE-REVIEW.md) for source-test history.

</details>

---

<a id="project-scope-and-limitations"></a>

<details open>
<summary><h2><strong>Project Scope and Limitations 📌</strong></h2></summary>

- **Local data:** Browser accounts and events are tied to browser storage; Android accounts and events use device-local SQLite. There is no cloud synchronization or server authentication.
- **Browser reminder limitations:** No SMS gateway, guaranteed background delivery or server scheduler is provided.
- **Native reminder limitations:** Scheduling is inexact and subject to permissions, session and ownership checks, power management and carrier conditions. Reboot rescheduling is not implemented.
- **Build scope:** The included workflow produces a debug-signed APK, not a signed Google Play production release.
- **External fonts:** HTTPS font requests require connectivity unless cached; fallback fonts are available.
- **Security boundaries:** Local authentication is not a substitute for a hardened server-side identity system. Dependency verification metadata requires independent checksum review.
- **Testing boundaries:** Native installation, upgrade compatibility, actual SMS delivery, hosted browser end-to-end flows and full accessibility testing remain device/runtime checks. The source archive does not include a Sonar report.

</details>

---

<a id="possible-future-enhancements"></a>

<details open>
<summary><h2><strong>Possible Future Enhancements 💡</strong></h2></summary>

- Expand automated event and account regression tests across both platforms.
- Add user-controlled local export and restore options.
- Evaluate reboot-safe reminder rescheduling and notification-based alternatives.
- Improve offline typography and cross-device accessibility testing.
- Add a documented production signing and release process if the app is distributed beyond development builds.

</details>

---

<a id="contributing"></a>

<details open>
<summary><h2><strong>Contributing 🤝</strong></h2></summary>

Bug reports and practical suggestions are welcome through [GitHub Issues](../../issues). The proprietary license does not grant general reuse or redistribution rights.

</details>


<a id="reporting-issues"></a>

<details open>
<summary><h3><strong>Reporting Issues 🐛</strong></h3></summary>

Include the relevant page or workflow, platform, browser or Android version, expected and actual behavior, and reproduction steps. For build problems, include the failing Actions step and relevant log excerpt; remove credentials and personal data.

</details>


<a id="requesting-additions"></a>

<details open>
<summary><h3><strong>Requesting Additions 📝</strong></h3></summary>

Explain the user problem the proposed feature addresses and how it fits event tracking, reminders or the shared interface. Identify any platform-specific requirements.

</details>

---

<a id="license"></a>

<details open>
<summary><h2><strong>License 📜</strong></h2></summary>

Copyright © 2026 Alysha Pursley. The project is governed by the proprietary [`LICENSE.txt`](LICENSE.txt). Public availability does not grant an open-source reuse license. Third-party materials retain their own licenses as described in [`THIRD_PARTY_NOTICES.md`](THIRD_PARTY_NOTICES.md).

</details>

---

<a id="important-links"></a>

<details open>
<summary><h2><strong>Important Links 🔗</strong></h2></summary>

- **Live Project:** [PunctuOwlity](https://thewebwitch3.github.io/punctuowlity/)
- **Repository:** [Repository root](../../)
- **Issues / Requests:** [GitHub Issues](../../issues)
- **Android Builds:** [GitHub Actions](../../actions/workflows/android-build.yml)
- **Dependency Locks:** [Dependency workflow](../../actions/workflows/dependency-locks.yml)
- **Android Documentation:** [`android-app/README.md`](android-app/README.md)
- **Release Review:** [`RELEASE-REVIEW.md`](RELEASE-REVIEW.md)

</details>

---

<a id="attribution"></a>

<details open>
<summary><h2><strong>Attribution ℹ️</strong></h2></summary>

The application, original project contributions, branding and publications are by Alysha Pursley. The project uses third-party Android libraries and fonts including Aboreto, Aref Ruqaa, Berkshire Swash, Cormorant Upright, Cormorant Infant and Inter. Consult [`THIRD_PARTY_NOTICES.md`](THIRD_PARTY_NOTICES.md) for applicable credits and license details.

</details>

---

<div align="center">

***Made with ❤️ and a bit of 🪄.***
<br>
**©️ 2026 Alysha Pursley (The Web Witch). All Rights Reserved.**

</div>
