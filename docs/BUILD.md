# Build, test and lint

Requires JDK 17 or newer and the Android SDK (set `sdk.dir` in `local.properties`, Android Studio does this).

```
./gradlew assembleDebug          # debug APK in app/build/outputs/apk/debug
./gradlew testDebugUnitTest      # JVM unit tests
./gradlew lintDebug              # Android lint, report in app/build/reports
```

Before building, copy `app/google-services.json.example` to `app/google-services.json` (or use your own file).
On Windows use `gradlew.bat`.
