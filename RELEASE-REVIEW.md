# Final source review

## Changes in this release

- Expanded Product Planning and Design from four to nine chapters and Early Design and Feature Decisions from three to nine chapters. Retained the nine responsive-conversion chapters, eight reminder chapters and twelve case-study chapters; updated case-study architecture and evidence to describe the current Android WebView implementation.
- Rebuilt publication jump links, chapter counts, reading-state keys and article index metadata from the actual chapter structure. Existing chapter identifiers remain intact.
- Removed reliance on historical screenshot assets in the current applications. Added source-derived diagrams and current-source Chromium captures. No historical native device screenshot was fabricated.
- Converted privacy, terms and license pages to the shared reading-page interface. Removed redundant demo banners from operational pages while retaining accurate legal disclosures and platform-specific reminder explanations.
- Moved the animated cover count badge away from the author line without removing the three-dimensional effect; preserved the four approved chapter colors.
- Corrected date/time display regular expressions in both versions and added a guarded picker-opening path. Actual touch behavior on Safari and Android WebView remains a device-test requirement.
- Corrected Android SMS preference screen copy and button labels to match native behavior. Prevented obsolete sample events from being inserted in newly created Android databases. Existing records were not deleted. The SMS receiver now rechecks the current event reminder flag and uses its current title before attempting delivery.
- Consolidated duplicate Content Security Policy metadata into one restrictive policy per applicable page, blocking inline script execution, frames, objects and arbitrary network connections; retained the existing HTTPS font sources. Corrected malformed metadata markup.
- Preserved the existing Android ownership checks, password hashing, session controls, dependency locking configuration, cleartext restrictions and backup exclusions. The preserved original source has not been edited.

## Checks performed

| Check | Result |
| --- | --- |
| Current JavaScript files (38) | Node syntax checks passed |
| Current HTML pages (38) | Local references, duplicate IDs and fragment references checked; no missing references found |
| Current stylesheets (40) | Top-level CSS parsing passed; web/Android stylesheet files match |
| Publication metadata | Jump, read and finish IDs match actual chapters; 35 article chapters plus 12 case-study chapters |
| Publication parity | Article index, four articles, case study and three policy pages match byte for byte across current web and Android |
| Current SVG and raster assets | XML and image decoding checks passed |
| Android project validator | Passed (manifest, structure, resource XML, string references) |
| XML and workflow YAML | Parsed successfully, including archived XML |
| Browser password and account logic | Node checks passed for PBKDF2 verification, wrong password, legacy recognition, malformed hashes, local account separation and session expiration |
| Reading UI | Offline Chromium checks at 390px and 1280px passed for nine reading/index/policy pages, chapter controls, article search, dropdown and absence of horizontal overflow; no page JavaScript errors observed in that harness |
| Original archive | All 70 original source files match the previous security-merged ZIP byte for byte |

The offline Chromium harness inlined local styles and scripts, supplied in-memory reading storage and disabled external fonts. It tested the actual reading markup and behavior but is not equivalent to a hosted HTTPS or native WebView session. Normal browser navigation was blocked by the test environment, so the full signup, login, event CRUD, notification and cross-page navigation sequence was not executed.

## Remaining release gates

- Run the included GitHub Android build workflow to compile, run Android unit tests, assemble and verify the debug APK. No SDK or Android emulator was available here; this source archive is not a built APK.
- Install on Android and verify first launch, signup/login, account separation, event create/edit/delete, date/time pickers, reminder permission acceptance and refusal, alarm delivery, navigation and animation performance. Check an upgrade against a backed-up existing database. Verify the responsive web version in a normal HTTPS session and on actual iOS Safari.
- Run the dependency-lock generation workflow if resolved lockfiles and verification metadata are absent; independently review the generated checksums. The older security archive contained no Sonar report or configuration, so no successful Sonar scan is claimed.
- Native SMS reminders are inexact and subject to valid session, ownership, permission, consent, operating-system scheduling and carrier conditions. Reboot rescheduling and guaranteed delivery are not implemented. Browser local storage is not server-side authentication or an encrypted credential vault.

These are documented limitations, not claims of production certification or complete runtime verification.

## Publication presentation follow-up

All current publications use section terminology in visible labels and reading controls. Existing chapter anchor IDs and progress keys remain unchanged for compatibility. Eight screenshots were cropped to feature-focused views without stretching; the Android and web copies match. Native Android runtime verification remains outstanding.

## Editorial evidence audit

Removed all five generic diagrams and unrelated account, menu, editor and reading-cover screenshots. Retained five distinct visuals (including the responsive comparison pair); recaptured the current section-labeled index and added a purpose-built architecture illustration based on the actual platform implementation. Product planning relies on its source evidence and acceptance criteria instead of a decorative image. Corrected stale figure references and Android layout description in the case study. All five publication files and visual assets match their Android counterparts; existing section counts and IDs are unchanged.

Repeat offline Chromium checks at 390px and 1280px passed for the index, all publications and policy pages: no horizontal overflow or page errors; reading controls, search and dropdown checks passed. Native Android runtime and hosted browser verification remain outstanding.

## Repository layout and deduplication

The web app now lives at repository root. Android build tasks generate the bundled `project-content` assets from the shared root files and 12 platform-specific overrides, preserving the previous asset contents except for updated source-path labels. Redundant nested CI workflows were removed; root CI paths now use `android-app/`. The original Android archive is retained as historical source, not as a second current app. Reconstruction was checked byte-for-byte; Gradle execution and APK generation remain unverified.
