# 白い熊 SimpleX — changelog

The fork’s own releases, newest on top. Upstream’s history is upstream’s `CHANGELOG.md`.

## 7.1.8+000 — 2026-12-12

Built on upstream **v7.1.8** (from v7.1.7).

### 白い熊 SimpleX

#### Japanese
- The string upstream added is translated (“登録を受け付けています。”), and the three it reworded follow the new wording: “SimpleX名を取得” without “(ベータ版)”, “登録は12月12日に始まります。”, and the message about a name that is registered but not added to a profile. The seven strings of the name sale countdown that upstream removed are gone from our Japanese too. The Japanese translation stays complete.

#### Fixes & behavior
- No change of the fork's own against 7.1.7+002: the black-yellow look, the UI page, the IME fix and the automation contract carry over unchanged.

### Upstream SimpleX Chat 7.1.8
- “What’s new” says when names registration opens: the SimpleX public names entry reads “Registration opens December 12.” and changes by itself to “Registration is open.” from 2026-12-12 18:00 UTC (#8525).
- “Get SimpleX name” is no longer marked “(BETA)”; the message about an unconfirmed name is reworded; the unused strings of the name sale countdown are removed.
- Desktop: no hang on Linux when a web font has no family (#8531) — nothing changes on Android.
- Version 7.1.8: Android 405, desktop 179, iOS 377.

Upstream’s release notes:

> New in v7.1-7.1.8:
>
> New security audit by Trail of Bits! The report and our comments about fixes will be published soon: https://simplex.chat/blog/20261121-simplex-chat-security-audit-trail-of-bits-security-process.html
>
> Please ask your contacts to upgrade.
>
> Supporter badges: larger files, available for longer.
>
> SimpleX public names: sale starts on December 12.
>
> Safer channels: add moderators and sign every message.
>
> Flat layout and markdown: enable in Appearance settings.

## 7.1.7+002 — 2026-12-08

Built on upstream **v7.1.7**, as 7.1.7+001. The app itself is unchanged; this build proves the fork’s new build and numbering.

### 白い熊 SimpleX

#### Packaging
- The version code is now a plain number kept in the repository (`apps/multiplatform/shiroikuma.properties`, version code 4030002 for this build), one higher with every build; it continues from 4030001, so every earlier build is upgraded in place. The signing key is unchanged.
- The build is one tracked script, `scripts/shiroikuma/build.sh`: it lifts the core libraries from upstream’s official release, builds, checks the baked version, signs with the password from a file kept out of the repository, and never overwrites an earlier APK.
- This changelog moved out of upstream’s `CHANGELOG.md` into its own file, `CHANGELOG-shiroikuma.md`; upstream’s file is upstream’s text again.
- The GitHub repository is now `ShiroiKuma0/shiroikuma-simplex` (formerly `simplex-chat`; the old address redirects). The copies of upstream’s branches and the old `shiroikuma-v*` snapshot tags are gone from it; every release tag stays.

### Upstream SimpleX Chat 7.1.7
- Nothing new against 7.1.7+001.

## 7.1.7+001 — 2026-12-08

Built on upstream **v7.1.7** (from v7.1.6).

### 白い熊 SimpleX

#### Japanese
- The one string upstream added is translated (“名前の登録先：”). The Japanese translation stays complete.

#### Fixes & behavior
- No change of the fork's own against 7.1.6+001: the black-yellow look, the rebuilt UI page, “App language”, the IME fix and the automation contract carry over unchanged.

### Upstream SimpleX Chat 7.1.7
- The SimpleX name screen says where names are registered, with a link to simplex.domains, and no longer shows the countdown to the sale.
- When StrongBox fails to create the key, Android falls back to the default keystore.
- The core hides the symbols of its bundled zstd; the core libraries are taken from the official 7.1.7 release.

## 7.1.6+001 — 2026-12-02

Built on upstream **v7.1.6** (from v7.1.5).

### 白い熊 SimpleX

#### Japanese
- The three strings upstream added for unregistered names are translated: the “name not registered” note, “simplex.domains を開く” and “名前を登録する方法”. The Japanese translation stays complete.

#### Fixes & behavior
- No change of the fork's own against 7.1.5+003: the black-yellow look, the rebuilt UI page, “App language”, the IME fix and the automation contract carry over unchanged.

#### Packaging
- The signing key and certificate are unchanged, so this build installs over every earlier one. The keystore password is no longer written in the repository; the build reads it from a file outside it.

### Upstream SimpleX Chat 7.1.6
- The core loads on Android 8 again.
- SimpleX names use “.simplex” by default.
- A name that is not registered now offers a link to simplex.domains, where it can be looked up and registered.
- Core 7.1.6.0 (simplexmq 7.1.1.1); the core libraries are taken from the official 7.1.6 release.

## 7.1.5+003 — 2026-11-29

Built on upstream **v7.1.5**.

### 白い熊 SimpleX

#### Fixes & behavior
- **The app starts again.** 7.1.5+002 crashed at launch, on a black screen: SimpleX parses its theme files while its preferences are still being set up, the new colour roles asked for those preferences at that moment, and the set-up called itself until the app died. A role now answers with its default until the preferences exist.
- Nothing else changed against 7.1.5+002, whose notes below describe the black-yellow look, the rebuilt UI page, “App language” and the complete Japanese translation. **Use this build instead of 7.1.5+002.**

## 7.1.5+002 — 2026-11-29

Built on upstream **v7.1.5** (from v7.1.0-beta.9: the 7.1 final and its five point releases, among them the core loading on Android 8 and the security-audit note in “What's new”). The intermediate builds 7.1.4+001 and 7.1.5+001 were never released.

### 白い熊 SimpleX

#### The black-yellow look, applied in full
- **Every colour is a settable role of its own.** About 75 roles — a button's frame, label and ground; a dialog's ground, frame, title and text; a switch's outline and dot, on and off; a menu's ground, frame, row frame, label, divider and each icon colour; selection marks; section cards; the page's own parts — each shown as a swatch row in the section of the item it colours, with ↺ to put it back. A role follows the four foundation colours until it is set apart.
- **SimpleX's own screens follow too.** Every entry of the app's colour scheme, its named colours (SimpleX blue and green, the warning orange and yellow, indigo), the red of errors and deleting, the connected-status dot, text over pictures and video, scrims and the notification accent are roles in a “Screens” section. The connected-status dot is heavy green by default instead of pure green.
- **Every button is an outlined pill, never filled:** the main action of a block has a 3 dp frame and a bold label, every other action 1.25 dp; one that deletes lends its red to frame and label. Bare-text buttons are gone, dialog buttons included. Floating buttons are outlined rings.
- **Every switch is the outlined switch:** an outlined track with a solid dot, right and accent when on, left and an opaque darker yellow when off.
- **Every menu row is a full-width pill** with its icon inside at the left, coloured by what the row does (call and connect green, message blue, a person light blue, copy and share orange, block rose, delete red), a › where the row opens something, and a clear 1 dp divider between groups. This covers all 34 pop-up and long-press menus.
- **Dialogs** have their own ground, frame, title and text colours; the rows of a button-list dialog are full-width pills.
- **List rows:** the icon of every row that can be pressed is coloured by what the row does.
- Check boxes and radio buttons stay selection marks, in roles of their own.
- The window is black before the app draws (it was dark grey).

#### The 白い熊 Simplex UI page, rebuilt
- **A chip index on top:** one small chip per section, each with its section's icon. A tap unfolds the section and scrolls to it; a long press drags the chip, the chips reorder live under the finger and the sections follow.
- **Every section folds** and starts folded; order and fold state are remembered and travel in the export.
- **Section icons in seven colours, each with one meaning** — the base, controls, words, the frame, reaching out, warning, a brief flash — the same icon and colour on heading and chip. The seven are settable.
- Rows are only as tall as their content, every row has an icon sized by its label, explanations are in dim gold behind a thin left rule, and action rows are pills that hug their label.
- **Maintenance:** “Reset section order” and “Reset all colours”.

#### App language — the first section
- A “Language: …” pill opens a picker: 日本語 and English as two pills that never scroll, and under them one framed box that scrolls, with “System default” first and the rest by their own names — each with its flag, its country and its tag.
- **The list is short:** Japanese, English, and only the languages in which SimpleX is translated to four fifths or more — Arabic, Catalan, Czech, German, Spanish, Persian, French, Hungarian, Indonesian, Italian, Latvian, Dutch, Polish, Portuguese (Portugal), Romanian, Russian, Turkish, Ukrainian, Vietnamese, Chinese simplified and traditional. The dropdown on the Appearance screen offers the same list. A language chosen earlier that is no longer listed stays in force.

#### Japanese — complete
- Every string of the fork is translated: the UI page, the role names, Diagnostics, the Export / Import panel and the notifications.
- The 353 SimpleX strings that upstream's Japanese translation lacked are translated as well, so no screen shows English between Japanese lines.

#### Packaging
- The APK also carries the Portuguese (Portugal), traditional Chinese and Latvian translations that upstream ships in its sources but leaves out of the package.
- Two scripts keep the fork in step after a rebase: `scripts/shiroikuma/apply_imports.py` points upstream's screens at the fork's buttons, icons and colour roles by their import lines, and `scripts/shiroikuma/check_ja.py` compares the string key sets.

#### Not themed
- Toasts are drawn by the system. The call screen's off-white over video and the QR code keep fixed colours.

## 7.1-beta.9+008 — 2026-11-13

Built on upstream **v7.1.0-beta.9**.

### 白い熊 SimpleX

#### Calls — one tap instead of two
- **A tap on the call button in a chat starts an audio call at once.** It used to open a menu asking audio or video first.
- **A long press on the call button opens that audio/video menu.** A video call is started from there.

#### UI & theming
- **The audio/video menu items are outlined pills:** never filled, a thin accent frame, label and icon in the accent colour, both the same width.
- The menu is only as wide as its pills instead of spanning 250 dp.

## 7.1-beta.9+007 — 2026-11-08

Built on upstream **v7.1.0-beta.9**.

### 白い熊 SimpleX

#### Fixes & behavior — staying alive on EMUI
- **Keep-alive door for an external watchdog.** EMUI was found killing the app with no exit record and dropping its WorkManager job, so the in-app 15-minute watchdog never ran (the app lay dead from 08:51 to 14:12, missing a call and a message). A new exported broadcast, `shiroikuma.simplex.action.KEEP_ALIVE`, lets a watchdog app such as 白い熊 自由作業盤 wake it.
  - It starts the background service only when the app's own settings want it running.
  - It has no permission and no token.
  - It answers `OFF`, `ALIVE`, `STARTED` or `ERROR:<reason>`, both as the ordered-broadcast result and to the caller's `reply_action` in `reply_package` with `reply_id`.

#### Diagnostics — a new section on the 白い熊 Simplex UI page
- **Four recordings, each behind its own switch and all off by default:**
  - **Service life-cycle:** process and service start and stop, every restart path, and each previous process's exit record — or the lack of one, which is itself the evidence of an EMUI kill.
  - **Device and power:** standby bucket, battery-optimisation exemption, background restriction, Doze, power save, and screen on/off.
  - **Connectivity and relays:** network changes and losses, whether the core accepted the new network, and relay subscription status.
  - **Messages and calls:** every received message and call with how late it arrived, and why a notification was or was not shown.
- **Files:** one `.txt` per kind per day in `Android/data/shiroikuma.simplex/files/diag/`, capped at 16 MB a day. They are never `.log`, because EMUI's nightly clean-up deletes `.log` files under `Android/data`. The old always-on `service-trace.log` is moved in on the first start.
- **Recording notification:** an ongoing notification shows while anything records. Its **Mark** action writes a numbered marker line; **Turn all off** stops every recording.
- **Recorded data:**
  - a stored summary: files, size and time span;
  - **Keep for** 0–30 days, where 0 keeps everything;
  - **Export** into a dated subdirectory of a directory you pick, first offered at `/sdcard/tmp`;
  - **Share** to another app;
  - **Purge**, behind a warning that lists every kind and day it will delete.

#### Chat list
- **Who wrote last:** the preview begins with a yellow **↗** when the last message is yours and a grey **↙** when it was received. Chat events carry no arrow.
- **Delivery status at a glance:** when the last message is yours, its tick sits beside the time. It is the same glyph, size, thickness and colours as in the bubble, drawn by the same code.

#### UI
- Switches on the 白い熊 Simplex UI page are drawn in the accent colour when on, instead of Material grey.
- **Every row you tap to do something is now a full-width outlined pill**, with its explanation beneath:
  - **›** marks a row that opens something.
  - A thick frame and bold label mark the main action of a section.
  - The pills are Reset to default, Add font, and Diagnostics Export, Share and Purge (Purge in red).
  - Regenerate (automation token) became a small pill instead of bare text.

`7.1-beta.9+003` to `+006` were intermediate builds and were never published.

## 7.1-beta.9+002 — 2026-11-02

Built on upstream **v7.1.0-beta.9** (rebased from v7.1.0-beta.0: 424 upstream commits, among them upstream's supporter-badge store, the terminal chat layout for bot chats, reworked bubble insets and the moko-resources 0.27.1 upgrade). Every fork feature carries over, and so does the IME-commit-race fix — the bug is still present upstream.

### 白い熊 SimpleX

#### Removed — donation and badge pitches
- **Chat list:** the blue “Support SimpleX / Get badge + better files” banner is gone, together with everything sharing its banner slot — the paid-badge renewal reminders and the crowdfunding “get stake” banner (also removed from the onboarding cards).
- **Settings:** no “Support SimpleX” badge row, no “Support the project” section (contribute / rate / star on GitHub), no crowdfunding “Invest” section.
- **Large-file alert:** states the maximum file size only — no “Support SimpleX” button, no “you need a supporter badge” wording.
- **Links removed** from message info (“Support SimpleX to send larger files that stay available longer”), What's New (“get a badge”) and the alert shown when tapping a contact's badge (the factual note that the contact supports SimpleX stays).

#### Rebase onto the new upstream layout
- **Delivery ticks:** upstream's new tall status icon for sent/received is replaced by the fork's configurable tick (size, thickness, colour, glyph); the space reserved beside the message text scales with the tick size through upstream's new spacing helper.
- **Message bubbles:** bubble background, border and per-direction text colour, and the sender name + avatar under received bubbles, re-applied onto upstream's rewritten bubble layout; the border is not drawn in upstream's new terminal layout, where bubbles have no background.
- **Call icons:** the scaled (default 2×) call icons re-applied inside upstream's new meta wrapper.
- The 白い熊 Simplex UI page adopts the wildcard resource import that moko-resources 0.27.1 requires.

`7.1-beta.9+001` (the bare rebase, without the purge) was an intermediate build and was never published.

## 7.1-beta.0+007 — 2026-11-02

Built on upstream **v7.1.0-beta.0**.

### 白い熊 SimpleX

#### Fixes & behavior — background notifications
- **The background service now restarts after the system stops it.** Upstream's restart paths — `START_STICKY`, the `onDestroy` broadcast to `AutoRestartReceiver`, the periodic `ServiceStartWorker`, the boot and app-update receivers — all end in one worker that started the service only when the saved state was `STARTED`. But `onDestroy` saves `STOPPED` on every destruction, the system (EMUI) stopping the service included, so after such a stop every restart attempt found `STOPPED` and did nothing: messages arrived only once the app was opened again. The worker now decides from the settings — service mode chosen and allowed by the battery exemption, chat not stopped, onboarding complete, database usable.
- **Watchdog every 15 minutes** (was every 3 hours; 15 minutes is WorkManager's minimum): if the service should be running and is not, it is started.
- **Every process start brings the service up**, whatever started the process — alarm, worker, broadcast, boot, content provider — and re-schedules the watchdog.
- A `START_STICKY` restart by the system (null intent) now marks the service as wanted again.
- The restart alarm set when the app is swiped from recents now carries the `START` action (without it the restarted service ignored the request) and is a `getForegroundService` pending intent, as Android 8+ requires for a foreground service.
- A refused `startForegroundService` (e.g. `ForegroundServiceStartNotAllowedException`) is caught and recorded instead of being lost.

#### Diagnostics
- **Service trace file**: process start, service create / start / destroy, task removal, every receiver and every watchdog run are logged with timestamps to `Android/data/shiroikuma.simplex/files/service-trace.log` (capped at 256 KB with one rotated copy), readable with `adb shell cat` — EMUI's logcat keeps only ERROR lines.

## 7.1-beta.0+006 — 2026-09-14

Built on upstream **v7.1.0-beta.0**.

### 白い熊 SimpleX

#### UI
- **Every alert dialog now has a yellow border.** On the black-yellow theme a dialog's surface is the same colour as the dimmed screen behind it, so a dialog such as the background-service notice (「通知の常時受信」) floated as bare text with no visible edge at all. All thirteen dialog builders — the eight in the shared alert manager, which every delete-message, leave-group, clear-chat, contact-request, time-picker and similar dialog in the app funnels through, and the five Android service notices (background service, battery optimisation, system-restricted, restricted-in-call, service disabled), which build their dialogs directly — now draw the same 2 dp accent border, in the dialog's 25 dp rounded shape, that the export/import result dialogs already had.
- **Every pop-up menu has the same border**: the long-press message menu and the reaction picker, the chat-list item menus, the chat-view toolbar menus, member, tag and server menus, the attachment menu in the message box, and the drop-down pickers on settings rows. The border is drawn in the popup's own rounded shape and lands exactly on its clipped edge.
- The border colour is the **accent**, so it follows whatever accent is set on the 白い熊 Simplex UI page rather than being hard-coded yellow.

`7.1-beta.0+005` was an intermediate build carrying only the dialog half; it was never published.

## 7.1-beta.0+004 — 2026-09-05

Built on upstream **v7.1.0-beta.0**.

**No functional change from `7.1-beta.0+3`** — the application code is identical. This build exists to adopt the family-wide build-counter format.

### 白い熊 SimpleX

#### Versioning
- The build counter is now **zero-padded to three digits** in the version name, and therefore in the APK filename and in this tag: `7.1-beta.0+004` rather than `7.1-beta.0+3`. Unpadded counters sort lexicographically wrong — `+10` lands before `+3` — which buries the newest build in the middle of a directory listing, of the phone's file manager, and of the release list. The version *code* is unchanged in form and keeps the plain integer (`3690004`): the padding is text, the code is arithmetic.
- Everything already released keeps its name. `7.1-beta.0+1` and `7.1-beta.0+3` are not renamed or retagged, so padded names will sort before those older ones until they age out.

## 7.1-beta.0+3 — 2026-09-04

Built on upstream **v7.1.0-beta.0**.

### 白い熊 SimpleX

#### 保存復元 automation — contract v2
- **The authorization token is now optional, and off by default.** Automation ships enabled instead of closed, and 「Use authorization token?」 is an extra a caller may be asked for rather than the gate. A pasted secret cannot survive a wipe, which is exactly the situation this feature exists to recover from. A token sent to the app when it is not asking for one is **ignored, never refused** — callers keep sending tokens configured long ago, and refusing them would turn one switch into half a backup batch mysteriously failing. Both checks now live in a single function so "disabled" and "bad token" cannot drift apart.
- **A data door: this app can be backed up *with its data* and restored onto a wiped phone.** A content provider exposes `describe` / `export` / `import` / `cancel`. The archive moves through a **file descriptor the caller opens** rather than a path, so the backup stays inside the caller's own encryption and integrity checks instead of landing beside them; long transfers run in a foreground service and report progress as they go.
- **The door identifies its caller instead of trusting a secret**: an exact package name (never a prefix — a name can be claimed while the real package is absent, which is precisely the clean-phone case), the uid the kernel reports, and a **pinned signing certificate**. `import` is reachable **only** here and never by broadcast, because an import overwrites the app's data.
- Capability discovery is published in the manifest, so a companion app can tell whether this app can be backed up **without waking it** — a frozen app cannot be asked anything.

#### Fixes
- **Every automation reply this fork sent was being discarded silently.** The manifest declared a `<queries>` element that named no package, and on Android 11+ package visibility is what makes a targeted broadcast resolve at all — so the export ran, wrote its archive correctly, and was never heard by the app that asked for it. Both callers are now named. The same visibility also gates the identity checks the new data door performs.
- **A restore could report success over settings that were never written.** Preferences are persisted through a library whose default is an asynchronous write, and the caller force-stops this app the moment it hears success — so an import now flushes synchronously *before* replying.
- **A repeated backup request could kill the app.** Once a service has been started in the foreground it must say so whatever it then decides; a request carrying an already-handled job id returned early without doing that, which the platform punishes by killing the process.
- **A slow backup could be mistaken for a dead app.** Progress was only sent when the export had something new to report, but the destination is a descriptor the *caller* drains — a single write can block for as long as the reader is slow. Progress now also beats on a timer, independently of the work.

## 7.1-beta.0+1 — 2026-08-14

Built on upstream **v7.1.0-beta.0**.

### 白い熊 SimpleX

#### Packaging
- Upstream split the Android app into `google` (Play Billing, bundle-only) and `foss` (APK, default) product flavors in 7.1, and added a task-graph guard that rejects a release APK containing Play Billing. This build is the **`foss`** variant — no Play dependencies — assembled via `:android:assembleFossRelease`; the build tooling and the README build instructions were updated to match.

#### Rebase
- All 25 downstream commits replayed onto `v7.1.0-beta.0`. The IME-commit-race fix is **still required**: upstream did not touch `PlatformTextField.android.kt` between 7.0.0 and 7.1.0-beta.0, and the stale-snapshot `setText` that wipes IME commits is present verbatim.

## 7.0+2 — 2026-07-29

Built on upstream **v7.0.0**.

### 白い熊 SimpleX

#### 保存復元 headless export
- The automation contract now *states which categories should start ticked*, so a caller no longer has to guess a sensible default selection.
- A running export can be **cancelled from outside**. The archive is written under a temporary name and only claims its real filename once complete, so a cancelled run leaves the backup directory exactly as it found it — never a half-written file that looks finished.
- The cancel check runs between the copy buffers of the chat-database stream, not merely between categories, so aborting a multi-gigabyte export takes effect in milliseconds instead of playing out to the end.

## 7.0-beta.6+12 — 2026-07-29

Built on upstream **v7.0.0-beta.6**.

### 白い熊 SimpleX

#### UI
- Untinted surfaces: stock lifts "raised" dark surfaces by mixing text color into the background, which on a black/yellow theme comes out olive-green. Every surface is now pure black, separated by a rounded yellow border instead — profile sheet, settings cards, app bars, one-hand chooser.
- The muted color carrying timestamps, delivery dots, date headers and toolbar icons changed from translucent yellow (`#99ffff00`, effectively `#999900` over black) to opaque `#FFFF00`.
- The **bottom** bar is 50% taller than stock — and only the bottom one — with its avatar and new-chat button scaled to match, for one-handed use on a foldable.
- Long-press shortcuts into the UI page fire at 250 ms instead of the platform default, without making message menus trigger accidentally.
- **Private notes** is hidden from the chat list unless explicitly switched on.
- **Delivery tick glyphs**: each indicator's *shape* is now selectable — single, double or triple tick, dot, tick in a circle, up arrow, clock, exclamation mark, or hidden. The picker previews every option at the configured size, color and thickness, drawn by the same code the chat footer uses. Delivered defaults to a **dot** rather than a second tick, with a dot-size multiplier (1–5 in tenths).

## 7.0-beta.6+3 — 2026-07-25

Built on upstream **v7.0.0-beta.6**.

### 白い熊 SimpleX

#### 保存復元 headless state export (automation contract)
- The full UI export now runs **headlessly** on a token-gated broadcast, so an automation task can back the app up without touching the phone. The token lives on the UI page, is copied with a tap, and is regenerable; the feature is off by default and nothing responds until the switch is on.
- The app writes exactly one ZIP wherever the caller names, reports progress in real counts (`区分 3/8 — Chat bubbles`, or `512 MB / 4.2 GB` while streaming the chat database), and replies with the written path and its exact size.
- Categories are selectable by id, down to sub-options such as the font files alone.
- Replies are always sent as a fresh broadcast with `FLAG_INCLUDE_STOPPED_PACKAGES`, because EMUI drops Binders and severs the ordered-result channel.
- `MANAGE_EXTERNAL_STORAGE` is declared so the contract's absolute `path` extra works.
- Export filenames moved to the family convention `shiroikuma-simplex_<timestamp>.zip`; the previous `shiroikuma-simplex-ui_` prefix is still recognised on import.

## 7.0-beta.5+3 — 2026-07-24

Built on upstream **v7.0.0-beta.5**.

### 白い熊 SimpleX

#### Export / Import
- **Accounts** became an export/import category: the archive embeds the full SimpleX chat-database archive — all profiles, contacts and messages — making one export a complete portable backup. Importing it replaces the database after an explicit confirmation.

## 7.0-beta.5+2 — 2026-07-24

Built on upstream **v7.0.0-beta.5**.

### 白い熊 SimpleX

#### The 白い熊 Simplex UI page
- A single settings page — first item in Settings, also reachable by long-pressing the cog, the avatar, the chat menu or the new-chat button — collecting every appearance control in one place: global background/text/accent/secondary colors applied after theme resolution, an external `.ttf`/`.otf` font replacing Inter app-wide with a size slider, chat-list name color and avatar roundness, per-direction bubble background/text/border colors with border width, corner roundness, tail toggle and sender-row sizing, date-header styling, and call-icon scale. Every control has a live preview; colors are picked in an RGBA slider editor with one-tap recent-color presets.
- Styled kxkb-fashion: bold yellow headings underlined exactly as wide as their text, sections split by hairline rules.

#### Export / Import
- Pick an export directory once and the page shows your latest export whenever it opens. Export writes a ZIP (manifest + one JSON per category + your font files) one-tap into that directory; import restores any selection of categories — App colors, Font, Chat list, Chat bubbles, Chat view, Delivery ticks — from any exported archive, with a restart-now option to apply everything.

## 7.0-beta.2+1 — 2026-07-03

Built on upstream **v7.0.0-beta.2**. First published fork release.

### 白い熊 SimpleX

#### The reason the fork exists — dictionary keyboards actually work
- Stock SimpleX for Android has a Compose snapshot race in its message field: when an IME *commits* text — tapping a suggestion, autocorrect-on-space, selecting a CJK candidate — the app's state sync fires with a value captured before the commit, decides the `EditText` has diverged, and calls `setText` with the stale text, **wiping the keyboard's commit**. Dictionary-based keyboards (Multiling O and friends) constantly lose words as a result.
- The fix re-reads the fresh compose state *inside* the `AndroidView` update lambda, so the divergence check sees what the IME just wrote; adds a composing-region guard so an active multi-step composition is never destroyed by `setText`; and declares `TYPE_TEXT_FLAG_AUTO_CORRECT` on the input type. Android analogue of upstream's iOS-only fix in PR #4045 — the bug is still present upstream.

#### Delivery ticks
- Sent/delivered indicators are scalable from 1× to 15×, with configurable stroke thickness and an individual color each. They are redrawn as true vector strokes on a Canvas, so they stay crisp at any size instead of plateauing at the stock icon's intrinsic resolution.

#### Identity & packaging
- `applicationId` `shiroikuma.simplex` and a matching FileProvider authority, so the fork installs **side-by-side** with official SimpleX Chat from F-Droid. The Kotlin/Java namespace stays `chat.simplex.app`.
- App name `白い熊 SimpleX`; launcher icon restyled into the fork's black/yellow scheme — the SimpleX hashmark traced in yellow on black, faithful to upstream's geometry.
- APKs are `arm64-v8a` only, versioned `<upstream>+<build>` with version codes (`upstream code × 10000 + build`) that always sort above the corresponding upstream build.
- Issue templates de-branded to point at this fork rather than upstream.
