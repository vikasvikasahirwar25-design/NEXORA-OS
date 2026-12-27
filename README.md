# NEXORA OS Version 2

- `web/`: installable offline-capable PWA.
- `android/`: Android app shell with opt-in Usage Access screen-time reporting.
- `.github/workflows/build-apk.yml`: cloud APK build workflow.

## Build APK using GitHub from your phone
1. Create a GitHub repository.
2. Upload the contents of this project folder, preserving `.github`, `android`, and `web` at repository root.
3. Open Actions and run **Build NEXORA OS APK** (or let the push workflow run).
4. Open the successful run and download artifact `NEXORA-OS-debug-apk`.
5. Extract the artifact ZIP and install `app-debug.apk`.
6. Open NEXORA OS > Phone tab > Enable usage access. Select NEXORA OS in Android Settings and allow access; return and tap Refresh.

## Install the web edition
Host the contents of `web/` on an HTTPS static host. Open the URL in Chrome and choose Install app / Add to Home screen. Open it online once before using offline.

## Privacy and limitations
Usage Access is opt-in. The Android edition reads app foreground-time summaries locally; it does not block apps, read messages, capture keystrokes or upload usage data. The web edition cannot inspect other apps. The APK is an unsigned debug build for personal testing, not a Play Store release. Dashboard data stays in browser/WebView local storage; export a backup from Review before clearing app data.
