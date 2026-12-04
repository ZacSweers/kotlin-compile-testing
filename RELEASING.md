Releasing
=========

1. Add the release notes under `Unreleased` in `CHANGELOG.md` and commit them.
2. From a clean, up-to-date `main`, authenticate with `gh auth login` and run `./release.sh <version>`. You can also pass `--patch`, `--minor`, or `--major`.

The script dates the changelog entry, tags and publishes the release, then restores the previous snapshot version. It pushes both commits and the tag, then creates a GitHub Release with the changelog entry and GitHub’s generated notes.

The script credits GitHub users who authored commits since the previous stable release. It skips the repository owner and bot accounts, preserves existing contributor credits, and uses @mentions in the GitHub Release.
