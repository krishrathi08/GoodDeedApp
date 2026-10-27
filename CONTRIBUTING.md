# Contributing

Thanks for helping out. This is a small project, so the process is light.

1. Fork the repo and create a branch from `master` (`feat/...`, `fix/...`, `docs/...`).
2. Set up the app following the README and `docs/FIREBASE_SETUP.md`.
3. Keep changes small and focused. Follow the existing Kotlin style (see `.editorconfig`).
4. Run before pushing:
   ```
   ./gradlew testDebugUnitTest lintDebug assembleDebug
   ```
5. Use short conventional commit messages: `feat:`, `fix:`, `docs:`, `test:`, `chore:`, `ci:`, `refactor:`.
6. Open a pull request and fill in the template.

Never commit secrets (`google-services.json`, `local.properties`, keys, keystores).
