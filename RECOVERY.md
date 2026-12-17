# FindNext recovery

This folder contains partial source and a copy of the installed version 1.2 (version code 3). The original project and Git history remain missing. The files come from different revisions. This folder will not build as-is.

## Start here

- Kotlin/MainActivity.kt contains the app entry point and navigation from an earlier session. Kotlin contains recovered source text, including partial additions in MapboxMap.kt and FamilyCircle.kt. Later edits may be missing.
- Snapshots contains 14 historical Kotlin excerpts from December 12 and 14. Some overlap or include unrelated terminal output. The app build script and manifest here predate the installed build.
- The root Gradle files and README came from Android Studio's cache. The README describes the original project.
- FindNext.apk is the installed application package. Keep it private. SHA-256 is BA8E09145D48FBFBC18E6AEB93018F3B2A218199CC9A6D80FCA55B4256618BBE.
- resources contains decoded APK resources and the merged AndroidManifest.xml.
- Java contains three decompiled entry points. AllClasses/sources contains simple-mode Java output including libraries. Look in a2 for app logic such as family sharing. Obfuscation removed many names. Decompiled code can contain errors and missing methods.

To rebuild, reconcile the Kotlin revisions, restore missing screens and resources, and recover the original Firebase configuration, rules and signing material from separate backups. Keep the installed app until a replacement has been verified.
JADX reported 25 errors during the simple-mode pass.
