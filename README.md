# FindNext Android reconstruction

The rebuild branch contains a reconstructed Android Studio project. The main branch preserves the original recovery snapshot. Only app/src/main is compiled. Kotlin, Java, AllClasses, Snapshots and resources at the repository root are historical references.

## Build

Use JDK 21, Android SDK platform 36 and Build Tools 35.0.0. Set ANDROID_HOME to your SDK, then run:

    ./gradlew :app:assembleDebug

Use gradlew.bat on Windows. The output is app/build/outputs/apk/debug/app-debug.apk. The debug package com.neartrack.familygps.rebuild can coexist with the installed FindNext app. It uses separate storage and a debug signing key.

## What works locally

The recovered flow covers the splash, language picker, two onboarding pages, profile and navigation. The language choice affects the selector only. Profile changes and saved addresses stay on the device. The map requests foreground permission on demand and supports approximate location. Without Mapbox, the user can send the displayed coordinates to an external maps app.

## Optional services

For a development Firebase project, register the rebuild package and put its google-services.json in app/. The file is ignored by Git. Enable email and password sign-in. FamilyAccountContent uses Firestore collections findnextMemberships and findnextCircles with a members subcollection. Use a test project with reviewed access rules. The original Firestore rules were not recovered. Do not enable open database access.

Mapbox reads a public token from Firebase Remote Config under mapbox_token. Account creation, family membership, QR scanning and remote map loading require external services and have not been verified against a backend.

## Missing functionality

This is a partial reconstruction. Live sharing, background services, geofence alerts, the phone tracker and all Explore tools from the later APK are not restored. Saved places are local bookmarks. See RECOVERY.md for provenance of the reference files.
