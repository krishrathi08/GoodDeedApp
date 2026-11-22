# Security Policy

## Supported versions

Only the latest commit on `master` is supported.

## Reporting a vulnerability

Please do not open a public issue. Use GitHub's
[private vulnerability reporting](https://github.com/krishrathi08/GoodDeedApp/security/advisories/new)
for this repository, or contact the maintainer through the email on their GitHub profile.
You should get a reply within a week.

## Notes for contributors

- Never commit `google-services.json`, `local.properties`, keystores or API keys.
  Use `app/google-services.json.example` and `local.properties.example` as templates.
- Firestore security rules are not part of this repo. `firestore.rules.example` is only a starting point.
- Older history contains a Firebase key and a Maps key. They should be restricted by package name and SHA-1 or replaced;
  see `docs/FIREBASE_SETUP.md`.
