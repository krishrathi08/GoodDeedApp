# Architecture

Single-module Android app (`:app`), Jetpack Compose UI, ViewModels exposing `StateFlow`, Firebase as the backend.
There is no repository or DI layer: ViewModels talk to Firebase directly.

```
MainActivity (NavHost)
  |- selection, user_signup_step1/2, organizer_signup_step1/2, user_signin, organizer_signin
  |- MainScreen            (volunteer app, bottom navigation)
  |    Home, Explore (map), Community, Profile, CreatePost, AccountDetails, AllBadges, EventDetails
  '- MainOrganizerScreen   (organizer app, bottom navigation)
       Dashboard, Events, Volunteers, Profile, create/edit event, notifications, registered volunteers
```

## Packages (`eu.tutorials.gooddeedproject`)

| Package | Contents |
|---|---|
| (root) | `MainActivity`, `GoodDeedApplication` (Firebase init), `UserType` enum |
| `auth` | `AuthViewModel`: sign-in, sign-up state (saved in `SavedStateHandle`), current user profile |
| `data` | `UserDataStore`: remembers the last email with Preferences DataStore |
| `signin`, `signup` | Compose screens for the two user types |
| `home` | Volunteer screens and ViewModels (`EventsViewModel`, `CommunityViewModel`, `ProfileViewModel`, `BadgesViewModel`) |
| `organizer` | Organizer screens and `OrganizerViewModel` |
| `models` | `UserProfile`, `Badge` / `BadgeId` |
| `utils` | `uriToBase64` (profile and post images), `getLatLngForLocation` (event place to map pin) |
| `ui.theme` | Material 3 colours, typography, theme |

## Data flow

1. `AuthViewModel` listens to `FirebaseAuth`, then to the `users/{uid}` document, and `MainActivity` picks the
   volunteer or organizer navigation from `userType`.
2. ViewModels attach Firestore snapshot listeners (`events`, `users`, `posts`, `notifications`) and expose state.
3. Screens collect the flows with `collectAsState` and call ViewModel functions for writes.

## Known limits

- Images are stored as Base64 strings in Firestore documents (1 MiB limit per document).
- Map pins come from a fixed list of Bhopal places, not a geocoder.
- Badges are evaluated on the client.
- Organizer navigation registers `Volunteers` and `notifications` routes twice.
- No pagination on feeds, no offline cache beyond Firestore defaults.
