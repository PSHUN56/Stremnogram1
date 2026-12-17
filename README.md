# StremnoGram (prototype)

A dark-themed Android demo messenger UI built with Kotlin and Jetpack Compose.

## What works
- Local demo chat list, contacts, profile tab
- Local-only sample conversation
- Demo gift form (title, number, quantity, comment)
- Demo gifts appear in the local conversation

## Not implemented
- Real Telegram messaging/login/API integration
- Automatic live profile synchronization for @faxusa
- Real Telegram gifts or payments
- Impersonation or changing another Telegram account's identity

## Build APK from a phone
1. Create a GitHub account if needed.
2. Create a new public or private repository named `StremnoGram`.
3. Upload the contents of this ZIP to the repository (not the ZIP file itself).
4. Open the repository's **Actions** tab.
5. Select **Build StremnoGram APK** and tap **Run workflow** (or push to `main`).
6. When the workflow finishes, open the run and download the `StremnoGram-debug-apk` artifact.
7. Extract the downloaded artifact and install `app-debug.apk` on Android. Android may ask permission to install apps from your browser/files app.

This is an unsigned debug APK for testing, not a Play Store release.
