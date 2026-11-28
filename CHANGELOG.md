# Changelog

All notable changes to this project are documented here. Format based on
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [Unreleased]

## [1.0.0] - 2026-12-01

First tagged release. Includes everything below plus the original app.

### Security
- Maps API key moved out of `AndroidManifest.xml` into `local.properties`.
- `google-services.json` is no longer tracked; an example file is provided.
- `allowBackup` is now `false`.

### Changed
- Removed unused room dependency, empty `MainActivity1.java`, 23 unused drawables, tracked `.idea` files.
- Fixed the `com.yourpackage.signup` package and aligned directory names with packages.
- `LocationUtils` is now a data list, and "Shahpura Park" can match.

### Added
- Unit tests, Android lint config, GitHub Actions CI, Dependabot.
- README, docs (architecture, Firestore model, roadmap), LICENSE, SECURITY, CONTRIBUTING, issue and PR templates, CODEOWNERS.
