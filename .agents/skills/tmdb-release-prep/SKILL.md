---
name: tmdb-release-prep
description: Prepare a TMDb Compose Android release by drafting English release notes from Git history and, when requested, updating the GitHub Actions release body and Gradle versionName. Use for release preparation in the TMDb-Compose repository.
---

# Prepare a TMDb Compose release

1. Check the working tree, target version, and release tags. Use the previous release tag reachable from the target branch as the baseline. If preparing notes for a version already tagged, compare it with the preceding release. Inspect both the commit range and its diffs. Include relevant pending changes only if they are intended for this release.
2. Write concise English Markdown under `## What's new`. Describe user-visible changes in app terminology. Mention substantive dependency updates when they are part of the release. Leave IDE metadata out of the release notes.
3. For notes-only requests, return the draft in chat. When asked to prepare the release files, replace only the `body` of the **Create Release** step in `.github/workflows/tmdb_actions.yml` and set `versionName` in `app/build.gradle.kts` to the requested version without the `v` prefix. Preserve `versionCode` unless the user requests an increment. Preserve the existing tag trigger, GitHub Release setup, APK path, and Firebase distribution step.
4. Parse the workflow as YAML, confirm the **Create Release** step contains the intended notes, and run `git diff --check`. For a version bump, run `./gradlew :app:assembleDebug --console=plain` and verify the version name in the generated APK or Gradle output metadata. Report the checks actually completed.

Release preparation ends with the draft or the verified local edits. Commit, tag, push, and publish only when the user requests the respective action. This workflow publishes on a tag push.
