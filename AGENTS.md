# Clock mu88

## Branches and upstream updates

- `origin` is `mu88/Clock`; upstream is `BlackyHawky/Clock`. Keep `main` an unmodified upstream mirror and `main-mu88` the fork's default branch.
- For an upstream update, sync the mirror explicitly with `gh repo sync mu88/Clock --branch main`. Select a published, non-prerelease upstream tag and merge that tag into the fork, preserving upstream history. Do not release an older version than the fork already ships.
- Work in a dedicated `feature/ai-*` worktree branched from the latest `origin/main-mu88`. Keep one review commit for fork-only changes; preserve imported upstream commits and review the branch diff for upstream updates. Share the review link in chat after CI passes, and push to `main-mu88` only after explicit approval. Never force-push either main branch.
- Keep fork changes small. Prefer the existing alarm scheduler, playback and build configuration over parallel implementations.

## Builds and releases

- [.github/workflows/build-release.yml](.github/workflows/build-release.yml) is the source of truth for build, test and signing behavior. Run the JVM tests in CI. If fork or upstream changes affect alarm scheduling or delivery, provide a signed test APK and wait for the user's confirmation of alarm delivery, skipped occurrences, and behavior after reboot on a real device before publishing a stable release.
- A push to `main-mu88` produces a signed APK artifact without publishing a release. Approval to push to `main-mu88` does not authorize publication. Publish a GitHub prerelease for Obtainium only after explicit approval by running the workflow on `main-mu88` with `publish_prerelease` enabled.
- Publish a stable release only after explicit approval. Tag the reviewed, CI-verified commit on `main-mu88` that contains the selected stable upstream tag. The numeric fork tag must match both that upstream tag and the APK's Gradle version. Link to the exact upstream release in the fork release notes.
- Preserve the upstream `versionName` and `versionCode`, the fork's release app ID `com.best.deskclock.mu88`, and its existing APK signing key so installed copies can update.
