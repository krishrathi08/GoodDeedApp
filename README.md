# GoodDeedApp

[![CI](https://github.com/krishrathi08/GoodDeedApp/actions/workflows/ci.yml/badge.svg)](https://github.com/krishrathi08/GoodDeedApp/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)
![Platform](https://img.shields.io/badge/platform-Android-3DDC84)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF)

> Small actions. Big impact. An Android app that connects volunteers with local volunteering events and helps organizers run them.

**Demo recording:** [Google Drive folder](https://drive.google.com/drive/folders/1rUudIcpFUZ_sa3A1MDbGKtQ7T7L6bvj6?usp=sharing)

## About

GoodDeedApp has two sides. **Volunteers** discover and join events, share posts with the community, and earn
badges as they help. **Organizers** create events, see who registered, and keep volunteers informed from a
dashboard. It is built with Jetpack Compose and Firebase.

## Features

### Volunteers
- Sign up and sign in with email and password
- Browse upcoming events, see suggested events, and view event details on a map
- Register for events and track hours, events attended and NGOs helped
- Community feed with posts, likes and comments
- Badges for milestones, and an editable profile

### Organizers
- Separate sign-up with organization details
- Create, edit and delete events
- See registered volunteers per event
- Notifications when volunteers register or tag an event
- Post updates to the community feed

## Getting started

**Requirements:** Android Studio (Koala or newer), JDK 17+, an emulator or device on Android 7.0+ (API 24).

```
git clone https://github.com/krishrathi08/GoodDeedApp.git
cd GoodDeedApp
```

1. Create a Firebase project and put its `google-services.json` in `app/`.
   See [docs/FIREBASE_SETUP.md](docs/FIREBASE_SETUP.md). For a build that only compiles, copy
   `app/google-services.json.example` instead.
2. Copy `local.properties.example` into `local.properties` and set `MAPS_API_KEY`.
3. Open the project in Android Studio, let Gradle sync, and run the `app` configuration.

### Configuration

| Name | Where | Required | Purpose |
|---|---|---|---|
| `google-services.json` | `app/` (git-ignored) | Yes, to run | Firebase project config (Auth, Firestore) |
| `MAPS_API_KEY` | `local.properties` (git-ignored) | No | Google Maps SDK for Android key. Maps are blank without it |
| `appVersionName` | `-PappVersionName=1.2.3` or `gradle.properties` | No | Overrides `versionName` (default `1.0.0`) |

### Build, test, lint

```
./gradlew testDebugUnitTest lintDebug assembleDebug
```

More in [docs/BUILD.md](docs/BUILD.md).

## Architecture

Single `:app` module. Compose screens, ViewModels exposing `StateFlow`, Firebase Auth and Firestore as the
backend, no DI layer. Two navigation graphs, one per user type, chosen from the `userType` field of the profile.

```
app/src/main/java/eu/tutorials/gooddeedproject/
  auth/        AuthViewModel
  data/        UserDataStore (Preferences DataStore)
  signin/ signup/   entry screens
  home/        volunteer screens and ViewModels
  organizer/   organizer screens and ViewModel
  models/      UserProfile, Badge
  utils/       image and location helpers
  ui/theme/    Material 3 theme
```

Details: [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), [docs/FIRESTORE.md](docs/FIRESTORE.md).

## Tech stack

Kotlin, Jetpack Compose, Material 3, Navigation Compose, ViewModel + StateFlow, Firebase Authentication,
Cloud Firestore, Maps Compose, Coil, DataStore. CI runs unit tests, Android lint and a debug build on GitHub Actions.

## Roadmap

See [docs/ROADMAP.md](docs/ROADMAP.md).

## Contributing and security

Pull requests are welcome, see [CONTRIBUTING.md](CONTRIBUTING.md). Report vulnerabilities as described in
[SECURITY.md](SECURITY.md).

## License

[MIT](LICENSE) (c) Krish Rathi
