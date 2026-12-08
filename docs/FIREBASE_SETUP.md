# Firebase and Maps setup

The app needs your own Firebase project and a Google Maps key. Neither is stored in the repo.

## 1. Firebase

1. Create a project in the [Firebase console](https://console.firebase.google.com).
2. Add an Android app with package name `eu.tutorials.gooddeedproject`.
3. Download `google-services.json` and put it in `app/` (it is git-ignored).
   `app/google-services.json.example` shows the expected shape and is enough for CI builds.
4. Enable **Authentication** with the Email/Password provider.
5. Create a **Cloud Firestore** database. Start from `firestore.rules.example` and tighten it.

## 2. Google Maps

1. Enable **Maps SDK for Android** in Google Cloud and create an API key.
2. Restrict it to the package `eu.tutorials.gooddeedproject` and your debug/release SHA-1.
3. Put it in `local.properties` (see `local.properties.example`):

```
MAPS_API_KEY=your-key
```

Without a key the app still builds and runs, but maps show blank.

## 3. Keys that were committed earlier

Older commits contain a Firebase key and a Maps key. They are client-side keys, but restrict
them by package name and SHA-1 in Google Cloud, or delete and recreate them.
