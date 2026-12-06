# Fork build and APK delivery

This fork uses GitHub Actions to validate and package Android builds.

- Open the repository Actions tab and select the CI workflow.
- A successful CI run publishes an `apks` artifact containing the release APKs for the Android app and supported TV and Wear modules.
- Download the artifact ZIP from the run's Artifacts section. The repository source can be downloaded separately from the branch archive.
- Do not distribute an APK from a failed or incomplete run.

The fork removes the in-app updater. Install future builds manually from the APK package.
