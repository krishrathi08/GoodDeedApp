# Roadmap

Ideas that are not done yet, roughly in priority order.

- Persist post likes per user (right now only the counter is stored).
- Move images from Base64-in-Firestore to Firebase Storage (the dependency is already there).
- Add a repository layer between ViewModels and Firebase so the logic can be unit tested.
- Replace the fixed Bhopal location list with a geocoder or place picker.
- Use the Android photo picker instead of the `READ_EXTERNAL_STORAGE` permission.
- Turn on R8 minification and set up release signing.
- Remove the duplicate `Volunteers` / `notifications` routes in the organizer navigation.
- Add Compose UI tests and emulator-based screenshots for the README.
- Tighten and deploy Firestore security rules.
