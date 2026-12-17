> **Partial recovery** — This repository does not build as-is. See [recovery notes](RECOVERY.md) for the source history and missing files. The APK is kept offline and the embedded Google API key has been redacted. The original README follows.

# FindNext

Native Android app built with Kotlin, Jetpack Compose and Material 3. The Android application ID is `com.neartrack.familygps`, which matches the supplied Firebase configuration. The Kotlin namespace is `com.findnext.app`.

## Run locally

Open the extracted `FindNext` folder in Android Studio. Use JDK 17 or newer, install Android SDK Platform 35, sync Gradle and run the `app` configuration. The debug build supports Android 6.0 and newer. On Windows, run `gradlew.bat :app:assembleDebug` to build from the command line. On macOS and Linux, run `./gradlew :app:assembleDebug`.

## Firebase setup

1. In the same Firebase project as `app/google-services.json`, enable **Authentication → Sign-in method → Email/Password**. The Family tab supports account creation, sign-in, password reset and sign-out.
2. Create the default Cloud Firestore database if needed. Add the `findnextMemberships` and `findnextCircles` rules from `firestore.rules`. If the project already has rules, merge the functions and match blocks into the existing rules instead of replacing unrelated rules. Check for broad wildcard grants that could also match these collections. Publish the merged rules.
3. In **Remote Config → Parameters**, publish a string parameter named `mapbox_token` with a Mapbox public token starting with `pk.`. The app fetches and activates the parameter on startup, reuses the last activated value and falls back to the demo map if no public token is available. Remote Config uses its normal fetch cache, so edits can take time to reach an existing install.

The app uses Firestore for one family circle per account. Create a circle from the Family tab and share its invite code. A second signed-in account can enter the code to join. Members can view the circle roster. The rules make memberships immutable and restrict roster reads to members. The code is reusable, so share it with intended members only.

The primary Map tab loads Mapbox around the device location after the user grants foreground location permission. It takes one location fix, draws one blue marker, and updates on request via the recenter button. The app accepts approximate location and uses a wider zoom for it. The location fix is held in memory and is used on the primary Map tab only. Live GPS sharing, Street View, nearby places and geofence alerts remain demo features. The on-device profile name and role are uploaded when joining or creating a circle. Profile edits and the language selection remain local to the device.
