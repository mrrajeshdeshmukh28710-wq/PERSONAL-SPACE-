# PERSONAL SPACE — Android Main App Project (Starter)

This is the Android Studio source project for the first main-app foundation.

## Current screens and prototype interactions
- Premium dark dashboard
- Photos, Videos, Documents, Contacts, Audio, Private Vault, Notes, Passwords category screens
- AI assistant screen placeholder
- Settings with English, Marathi and Hindi selection
- Demo PIN entry UI

## Not yet implemented — do not treat as production-ready
- Actual file/media import and management
- Real encrypted vault and secure password storage
- Biometric authentication flow
- AI service connection
- Cloud backup, restore, cross-device sync and sharing permissions
- Complete localization and accessibility
- Security review and release signing

The PIN in this starter is demo-only. Do not put real passwords, private documents, or sensitive information in this build.

## Build an installable test APK using a phone
This repository includes a GitHub Actions workflow for a cloud build:
1. Create a GitHub repository.
2. Upload the contents of this folder, including `.github/workflows/android.yml`.
3. Open the repository's Actions tab.
4. Run **Build PERSONAL SPACE APK**.
5. Download the `PERSONAL-SPACE-debug-apk` artifact from the completed run.
6. Extract `app-debug.apk` and install it on your Android device.

This produces a debug/testing APK, not a signed Play Store release. A successful build and device testing are still required.
