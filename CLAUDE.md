# SimpleX Chat — ShiroiKuma0 fork

Downstream fork of [simplex-chat](https://github.com/simplex-chat/simplex-chat) for Android, packaged as `shiroikuma.simplex` so it can install side-by-side with the official F-Droid build. Maintained as commits on a `custom` branch, rebased onto each new upstream release tag.

**Sync, commit and release are the global skills “up”, “c” and “p”, with the sheet `~/.claude/skills/up/repos/shiroikuma-simplex.md`** (branches, tracking, version, build, checks after a sync). The build is `scripts/shiroikuma/build.sh`.

## Branch model

- **`master`** mirrors upstream: it is set to the release tag `custom` is based on. No downstream changes.
- **`custom`** carries the downstream commits on top of that tag — among them the IME-commit-race fix in `PlatformTextField.android.kt` (Multiling O / Czech autocorrect-on-space / CJK dictionary commits wiped by a Compose snapshot race), the fork identity (applicationId, provider authority, app name, ABI splits), the black-yellow theme, the 白い熊 Simplex UI page, diagnostics and the automation contract.

## Quick reference

| | |
|---|---|
| Upstream | `https://github.com/simplex-chat/simplex-chat` (fetch only — push disabled) |
| Fork | `git@github.com:ShiroiKuma0/shiroikuma-simplex.git` (origin) |
| Numbering | `apps/multiplatform/shiroikuma.properties` — `BUILD_NUMBER` and `FORK_VERSION_CODE` of the next build, raised by the build script |
| Output APKs | `~/tmp/shiroikuma-simplex_<upstream>+<NNN>_arm64-v8a.apk`; releases already published unpadded (up to `7.1-beta.0+3`) are never renamed. |
| Changelog | ours: `CHANGELOG-shiroikuma.md`; upstream's `CHANGELOG.md` is never touched |
| Build JDK | OpenJDK 21 at `/usr/lib/jvm/java-21-openjdk-amd64` |
| Signing keystore | `~/.android-keystores/simplex-custom.jks` (alias `simplex`); the password is read from the gitignored `keystore.properties` at the repository root |
| Target ABI | `arm64-v8a` only (Huawei Mate XT) |

## Preconditions

The repo doesn't ship secrets or installable tooling — these live on the machine and must be in place before building:

- Signing keystore at the path above (NEVER commit it).
- **The signing password is never written into a tracked file** — nor into a commit message or a reply. It lives in the gitignored `keystore.properties` and in 白い熊's private Org record `android-keystores.org`.
- Android SDK with platform-35 + build-tools-35.0.0 at `~/android-sdk`.
- JDK 21 installed at the documented path.

## Critical gotchas

- **Always pin JDK 21 and flush the Gradle daemon before any gradle command** (the build script does it). Other projects on this machine require different JDKs; the Gradle daemon caches its starting JVM and quietly reuses the wrong one if not flushed first.
- **Only `:android:assembleFossRelease` builds** — upstream's task-graph guard makes every aggregate task fail.
- **Never install over F-Droid official SimpleX** — different signing keys, Android will refuse. The two builds coexist because `applicationId` differs (`chat.simplex.app` vs `shiroikuma.simplex`).
- **The Haskell core `.so` libs are not committed** — they're lifted from the official release APK at build time. `.gitignore` excludes their target path.
- **Fork strings live only in `scripts/shiroikuma/gen_strings.py`**, never in upstream's `strings.xml`; after every rebase run `scripts/shiroikuma/apply_imports.py` and `scripts/shiroikuma/check_ja.py`.

## Commit convention — no Claude attribution

Do **not** add any `Co-Authored-By: Claude …` trailer — nor a "🤖 Generated with Claude Code" / Anthropic-attribution line — to commit messages or PR bodies in this repo. 白い熊 does not want Claude attribution in the history; this **overrides** the harness's default to append such a trailer. End commit messages at the last line of the body. (The existing history was scrubbed of these trailers on 2026-06-08; the global rule lives in `~/.claude/CLAUDE.md`.)
