# FindNext Android reconstruction

The rebuild branch contains a reconstructed Android Studio project. The main branch preserves the original recovery snapshot. Only app/src/main is compiled. Kotlin, Java, AllClasses, Snapshots and resources at the repository root are historical references.

## Build

Use JDK 21, Android SDK platform 36 and Build Tools 35.0.0. Set ANDROID_HOME to your SDK, then run:

    ./gradlew :app:assembleDebug

Use gradlew.bat on Windows. The output is app/build/outputs/apk/debug/app-debug.apk. The debug package com.neartrack.familygps.rebuild can coexist with the installed FindNext app. It uses separate storage and a debug signing key.

## What works locally

The recovered flow covers the splash, language picker, two onboarding pages, profile and navigation. The language choice affects the selector only. Profile changes and saved addresses stay on the device. The map requests foreground permission on demand and supports approximate location. Without Mapbox, FindNext displays an OpenStreetMap basemap. Tiles are fetched over HTTPS and cached. Map requests reveal the viewed area to the tile provider. Address searches use the Android geocoder.

## Map and family controls

The main actions open Circle and sharing details. The Family tab lists members and recent shared positions. Circle manages accounts, membership and invitations. Explore links to profile, language, place alerts, pinning and sharing.

Pin location opens a map picker. Enter coordinates, search for an address, use the phone location or drag the map. Name the point and save. The most recent manually saved pin stays on the device. Saving another replaces it. Open the saved result to remove it. Alert areas and address bookmarks remain independent. Source attribution and tile policy are at https://operations.osmfoundation.org/policies/tiles/.

Foreground sharing requires a configured Firebase project, a signed-in account and a circle. Before testing with anyone, enforce member-only reads and owner-only writes and deletes on findnextCircles/{circleId}/locations/{uid}. Validate the device name, point and server timestamp. Only use a development project with restrictive rules. The app never deploys rules. The service writes one latest location per user. Updates run only on the active dashboard, including its sharing details. Sign-out is disabled while sharing. Stop Sharing opens details before confirmation. Stopping requests deletion and hides stale results after two minutes. Force-stopping the app or losing connectivity can leave a record on the server. Configure server-side expiration before production use.

## Place alerts

Open Places, select Add area and enter a name and latitude, longitude or use the current position. Choose a radius from 150 to 1,000 metres. Check the pin in your maps app before selecting Set up alerts. The address bookmarks lower on the screen are independent of these areas.

Each area starts disabled. Enabling alerts requires Google Play services, precise location, background access and notifications. On Android 11 and later, choose Allow all the time in the app location settings, return to FindNext and confirm Turn on alerts. No test notification is generated on registration. Notifications can be delayed or missed if location services are unavailable.

Android monitors the boundaries for this device. FindNext stores the name, coordinates, radius, enabled state and most recent event locally. It does not send these alerts to family members. Removing an area clears its event. Turning off an area does not revoke Android permissions. Revoke permissions in system settings if no longer needed.

Run ./gradlew :app:testDebugUnitTest for validation and event tests. For device verification, use an emulator with Google Play services, start outside a test area, enable alerts, simulate entry then departure, and check the latest event and notification. Disable the area and repeat to confirm it stays silent. Test permission denial, reboot and deletion separately.

## Optional services

For a development Firebase project, register the rebuild package and put its google-services.json in app/. The file is ignored by Git. Enable email and password sign-in. FamilyAccountContent uses Firestore collections findnextMemberships and findnextCircles with a members subcollection. Use a test project with reviewed access rules. The original Firestore rules were not recovered. Do not enable open database access.

Mapbox reads a public token from Firebase Remote Config under mapbox_token. Account creation, family membership, QR scanning and remote map loading require external services and have not been verified against a backend.

## Missing functionality

This is a partial reconstruction. The continuous background sharing service, the phone tracker and several Explore tools from the later APK are not restored. See RECOVERY.md for provenance of the reference files.
