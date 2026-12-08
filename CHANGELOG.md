# Changelog

This file carries **both histories**: the 白い熊 SimpleX fork's releases first, then the upstream
SimpleX Chat release history unchanged below.

---

# 白い熊 SimpleX — fork releases

## 白い熊 SimpleX 7.1.7+001 — 2026-12-08

Built on upstream **v7.1.7** (from v7.1.6).

**From upstream 7.1.7**
- The SimpleX name screen says where names are registered, with a link to simplex.domains, and no longer shows the countdown to the sale.
- When StrongBox fails to create the key, Android falls back to the default keystore.
- The core hides the symbols of its bundled zstd; the core libraries are taken from the official 7.1.7 release.

**Japanese**
- The one string upstream added is translated (“名前の登録先：”). The Japanese translation stays complete.

**Fixes & behavior**
- No change of the fork's own against 7.1.6+001: the black-yellow look, the rebuilt UI page, “App language”, the IME fix and the automation contract carry over unchanged.

## 白い熊 SimpleX 7.1.6+001 — 2026-12-02

Built on upstream **v7.1.6** (from v7.1.5).

**From upstream 7.1.6**
- The core loads on Android 8 again.
- SimpleX names use “.simplex” by default.
- A name that is not registered now offers a link to simplex.domains, where it can be looked up and registered.
- Core 7.1.6.0 (simplexmq 7.1.1.1); the core libraries are taken from the official 7.1.6 release.

**Japanese**
- The three strings upstream added for unregistered names are translated: the “name not registered” note, “simplex.domains を開く” and “名前を登録する方法”. The Japanese translation stays complete.

**Fixes & behavior**
- No change of the fork's own against 7.1.5+003: the black-yellow look, the rebuilt UI page, “App language”, the IME fix and the automation contract carry over unchanged.

**Packaging**
- The signing key and certificate are unchanged, so this build installs over every earlier one. The keystore password is no longer written in the repository; the build reads it from a file outside it.

## 白い熊 SimpleX 7.1.5+003 — 2026-11-29

Built on upstream **v7.1.5**.

**Fixes & behavior**
- **The app starts again.** 7.1.5+002 crashed at launch, on a black screen: SimpleX parses its theme files while its preferences are still being set up, the new colour roles asked for those preferences at that moment, and the set-up called itself until the app died. A role now answers with its default until the preferences exist.
- Nothing else changed against 7.1.5+002, whose notes below describe the black-yellow look, the rebuilt UI page, “App language” and the complete Japanese translation. **Use this build instead of 7.1.5+002.**

## 白い熊 SimpleX 7.1.5+002 — 2026-11-29

Built on upstream **v7.1.5** (from v7.1.0-beta.9: the 7.1 final and its five point releases, among them the core loading on Android 8 and the security-audit note in “What's new”). The intermediate builds 7.1.4+001 and 7.1.5+001 were never released.

**The black-yellow look, applied in full**
- **Every colour is a settable role of its own.** About 75 roles — a button's frame, label and ground; a dialog's ground, frame, title and text; a switch's outline and dot, on and off; a menu's ground, frame, row frame, label, divider and each icon colour; selection marks; section cards; the page's own parts — each shown as a swatch row in the section of the item it colours, with ↺ to put it back. A role follows the four foundation colours until it is set apart.
- **SimpleX's own screens follow too.** Every entry of the app's colour scheme, its named colours (SimpleX blue and green, the warning orange and yellow, indigo), the red of errors and deleting, the connected-status dot, text over pictures and video, scrims and the notification accent are roles in a “Screens” section. The connected-status dot is heavy green by default instead of pure green.
- **Every button is an outlined pill, never filled:** the main action of a block has a 3 dp frame and a bold label, every other action 1.25 dp; one that deletes lends its red to frame and label. Bare-text buttons are gone, dialog buttons included. Floating buttons are outlined rings.
- **Every switch is the outlined switch:** an outlined track with a solid dot, right and accent when on, left and an opaque darker yellow when off.
- **Every menu row is a full-width pill** with its icon inside at the left, coloured by what the row does (call and connect green, message blue, a person light blue, copy and share orange, block rose, delete red), a › where the row opens something, and a clear 1 dp divider between groups. This covers all 34 pop-up and long-press menus.
- **Dialogs** have their own ground, frame, title and text colours; the rows of a button-list dialog are full-width pills.
- **List rows:** the icon of every row that can be pressed is coloured by what the row does.
- Check boxes and radio buttons stay selection marks, in roles of their own.
- The window is black before the app draws (it was dark grey).

**The 白い熊 Simplex UI page, rebuilt**
- **A chip index on top:** one small chip per section, each with its section's icon. A tap unfolds the section and scrolls to it; a long press drags the chip, the chips reorder live under the finger and the sections follow.
- **Every section folds** and starts folded; order and fold state are remembered and travel in the export.
- **Section icons in seven colours, each with one meaning** — the base, controls, words, the frame, reaching out, warning, a brief flash — the same icon and colour on heading and chip. The seven are settable.
- Rows are only as tall as their content, every row has an icon sized by its label, explanations are in dim gold behind a thin left rule, and action rows are pills that hug their label.
- **Maintenance:** “Reset section order” and “Reset all colours”.

**App language — the first section**
- A “Language: …” pill opens a picker: 日本語 and English as two pills that never scroll, and under them one framed box that scrolls, with “System default” first and the rest by their own names — each with its flag, its country and its tag.
- **The list is short:** Japanese, English, and only the languages in which SimpleX is translated to four fifths or more — Arabic, Catalan, Czech, German, Spanish, Persian, French, Hungarian, Indonesian, Italian, Latvian, Dutch, Polish, Portuguese (Portugal), Romanian, Russian, Turkish, Ukrainian, Vietnamese, Chinese simplified and traditional. The dropdown on the Appearance screen offers the same list. A language chosen earlier that is no longer listed stays in force.

**Japanese — complete**
- Every string of the fork is translated: the UI page, the role names, Diagnostics, the Export / Import panel and the notifications.
- The 353 SimpleX strings that upstream's Japanese translation lacked are translated as well, so no screen shows English between Japanese lines.

**Packaging**
- The APK also carries the Portuguese (Portugal), traditional Chinese and Latvian translations that upstream ships in its sources but leaves out of the package.
- Two scripts keep the fork in step after a rebase: `scripts/shiroikuma/apply_imports.py` points upstream's screens at the fork's buttons, icons and colour roles by their import lines, and `scripts/shiroikuma/check_ja.py` compares the string key sets.

**Not themed**
- Toasts are drawn by the system. The call screen's off-white over video and the QR code keep fixed colours.

## 白い熊 SimpleX 7.1-beta.9+008 — 2026-11-13

Built on upstream **v7.1.0-beta.9**.

**Calls — one tap instead of two**
- **A tap on the call button in a chat starts an audio call at once.** It used to open a menu asking audio or video first.
- **A long press on the call button opens that audio/video menu.** A video call is started from there.

**UI & theming**
- **The audio/video menu items are outlined pills:** never filled, a thin accent frame, label and icon in the accent colour, both the same width.
- The menu is only as wide as its pills instead of spanning 250 dp.

## 白い熊 SimpleX 7.1-beta.9+007 — 2026-11-08

Built on upstream **v7.1.0-beta.9**.

**Fixes & behavior — staying alive on EMUI**
- **Keep-alive door for an external watchdog.** EMUI was found killing the app with no exit record and dropping its WorkManager job, so the in-app 15-minute watchdog never ran (the app lay dead from 08:51 to 14:12, missing a call and a message). A new exported broadcast, `shiroikuma.simplex.action.KEEP_ALIVE`, lets a watchdog app such as 白い熊 自由作業盤 wake it.
  - It starts the background service only when the app's own settings want it running.
  - It has no permission and no token.
  - It answers `OFF`, `ALIVE`, `STARTED` or `ERROR:<reason>`, both as the ordered-broadcast result and to the caller's `reply_action` in `reply_package` with `reply_id`.

**Diagnostics — a new section on the 白い熊 Simplex UI page**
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

**Chat list**
- **Who wrote last:** the preview begins with a yellow **↗** when the last message is yours and a grey **↙** when it was received. Chat events carry no arrow.
- **Delivery status at a glance:** when the last message is yours, its tick sits beside the time. It is the same glyph, size, thickness and colours as in the bubble, drawn by the same code.

**UI**
- Switches on the 白い熊 Simplex UI page are drawn in the accent colour when on, instead of Material grey.
- **Every row you tap to do something is now a full-width outlined pill**, with its explanation beneath:
  - **›** marks a row that opens something.
  - A thick frame and bold label mark the main action of a section.
  - The pills are Reset to default, Add font, and Diagnostics Export, Share and Purge (Purge in red).
  - Regenerate (automation token) became a small pill instead of bare text.

`7.1-beta.9+003` to `+006` were intermediate builds and were never published.

## 白い熊 SimpleX 7.1-beta.9+002 — 2026-11-02

Built on upstream **v7.1.0-beta.9** (rebased from v7.1.0-beta.0: 424 upstream commits, among them upstream's supporter-badge store, the terminal chat layout for bot chats, reworked bubble insets and the moko-resources 0.27.1 upgrade). Every fork feature carries over, and so does the IME-commit-race fix — the bug is still present upstream.

**Removed — donation and badge pitches**
- **Chat list:** the blue “Support SimpleX / Get badge + better files” banner is gone, together with everything sharing its banner slot — the paid-badge renewal reminders and the crowdfunding “get stake” banner (also removed from the onboarding cards).
- **Settings:** no “Support SimpleX” badge row, no “Support the project” section (contribute / rate / star on GitHub), no crowdfunding “Invest” section.
- **Large-file alert:** states the maximum file size only — no “Support SimpleX” button, no “you need a supporter badge” wording.
- **Links removed** from message info (“Support SimpleX to send larger files that stay available longer”), What's New (“get a badge”) and the alert shown when tapping a contact's badge (the factual note that the contact supports SimpleX stays).

**Rebase onto the new upstream layout**
- **Delivery ticks:** upstream's new tall status icon for sent/received is replaced by the fork's configurable tick (size, thickness, colour, glyph); the space reserved beside the message text scales with the tick size through upstream's new spacing helper.
- **Message bubbles:** bubble background, border and per-direction text colour, and the sender name + avatar under received bubbles, re-applied onto upstream's rewritten bubble layout; the border is not drawn in upstream's new terminal layout, where bubbles have no background.
- **Call icons:** the scaled (default 2×) call icons re-applied inside upstream's new meta wrapper.
- The 白い熊 Simplex UI page adopts the wildcard resource import that moko-resources 0.27.1 requires.

`7.1-beta.9+001` (the bare rebase, without the purge) was an intermediate build and was never published.

## 白い熊 SimpleX 7.1-beta.0+007 — 2026-11-02

Built on upstream **v7.1.0-beta.0**.

**Fixes & behavior — background notifications**
- **The background service now restarts after the system stops it.** Upstream's restart paths — `START_STICKY`, the `onDestroy` broadcast to `AutoRestartReceiver`, the periodic `ServiceStartWorker`, the boot and app-update receivers — all end in one worker that started the service only when the saved state was `STARTED`. But `onDestroy` saves `STOPPED` on every destruction, the system (EMUI) stopping the service included, so after such a stop every restart attempt found `STOPPED` and did nothing: messages arrived only once the app was opened again. The worker now decides from the settings — service mode chosen and allowed by the battery exemption, chat not stopped, onboarding complete, database usable.
- **Watchdog every 15 minutes** (was every 3 hours; 15 minutes is WorkManager's minimum): if the service should be running and is not, it is started.
- **Every process start brings the service up**, whatever started the process — alarm, worker, broadcast, boot, content provider — and re-schedules the watchdog.
- A `START_STICKY` restart by the system (null intent) now marks the service as wanted again.
- The restart alarm set when the app is swiped from recents now carries the `START` action (without it the restarted service ignored the request) and is a `getForegroundService` pending intent, as Android 8+ requires for a foreground service.
- A refused `startForegroundService` (e.g. `ForegroundServiceStartNotAllowedException`) is caught and recorded instead of being lost.

**Diagnostics**
- **Service trace file**: process start, service create / start / destroy, task removal, every receiver and every watchdog run are logged with timestamps to `Android/data/shiroikuma.simplex/files/service-trace.log` (capped at 256 KB with one rotated copy), readable with `adb shell cat` — EMUI's logcat keeps only ERROR lines.

## 白い熊 SimpleX 7.1-beta.0+006 — 2026-09-14

Built on upstream **v7.1.0-beta.0**.

**UI**
- **Every alert dialog now has a yellow border.** On the black-yellow theme a dialog's surface is the same colour as the dimmed screen behind it, so a dialog such as the background-service notice (「通知の常時受信」) floated as bare text with no visible edge at all. All thirteen dialog builders — the eight in the shared alert manager, which every delete-message, leave-group, clear-chat, contact-request, time-picker and similar dialog in the app funnels through, and the five Android service notices (background service, battery optimisation, system-restricted, restricted-in-call, service disabled), which build their dialogs directly — now draw the same 2 dp accent border, in the dialog's 25 dp rounded shape, that the export/import result dialogs already had.
- **Every pop-up menu has the same border**: the long-press message menu and the reaction picker, the chat-list item menus, the chat-view toolbar menus, member, tag and server menus, the attachment menu in the message box, and the drop-down pickers on settings rows. The border is drawn in the popup's own rounded shape and lands exactly on its clipped edge.
- The border colour is the **accent**, so it follows whatever accent is set on the 白い熊 Simplex UI page rather than being hard-coded yellow.

`7.1-beta.0+005` was an intermediate build carrying only the dialog half; it was never published.

## 白い熊 SimpleX 7.1-beta.0+004 — 2026-09-05

Built on upstream **v7.1.0-beta.0**.

**No functional change from `7.1-beta.0+3`** — the application code is identical. This build exists to adopt the family-wide build-counter format.

**Versioning**
- The build counter is now **zero-padded to three digits** in the version name, and therefore in the APK filename and in this tag: `7.1-beta.0+004` rather than `7.1-beta.0+3`. Unpadded counters sort lexicographically wrong — `+10` lands before `+3` — which buries the newest build in the middle of a directory listing, of the phone's file manager, and of the release list. The version *code* is unchanged in form and keeps the plain integer (`3690004`): the padding is text, the code is arithmetic.
- Everything already released keeps its name. `7.1-beta.0+1` and `7.1-beta.0+3` are not renamed or retagged, so padded names will sort before those older ones until they age out.

## 白い熊 SimpleX 7.1-beta.0+3 — 2026-09-04

Built on upstream **v7.1.0-beta.0**.

**保存復元 automation — contract v2**
- **The authorization token is now optional, and off by default.** Automation ships enabled instead of closed, and 「Use authorization token?」 is an extra a caller may be asked for rather than the gate. A pasted secret cannot survive a wipe, which is exactly the situation this feature exists to recover from. A token sent to the app when it is not asking for one is **ignored, never refused** — callers keep sending tokens configured long ago, and refusing them would turn one switch into half a backup batch mysteriously failing. Both checks now live in a single function so "disabled" and "bad token" cannot drift apart.
- **A data door: this app can be backed up *with its data* and restored onto a wiped phone.** A content provider exposes `describe` / `export` / `import` / `cancel`. The archive moves through a **file descriptor the caller opens** rather than a path, so the backup stays inside the caller's own encryption and integrity checks instead of landing beside them; long transfers run in a foreground service and report progress as they go.
- **The door identifies its caller instead of trusting a secret**: an exact package name (never a prefix — a name can be claimed while the real package is absent, which is precisely the clean-phone case), the uid the kernel reports, and a **pinned signing certificate**. `import` is reachable **only** here and never by broadcast, because an import overwrites the app's data.
- Capability discovery is published in the manifest, so a companion app can tell whether this app can be backed up **without waking it** — a frozen app cannot be asked anything.

**Fixes**
- **Every automation reply this fork sent was being discarded silently.** The manifest declared a `<queries>` element that named no package, and on Android 11+ package visibility is what makes a targeted broadcast resolve at all — so the export ran, wrote its archive correctly, and was never heard by the app that asked for it. Both callers are now named. The same visibility also gates the identity checks the new data door performs.
- **A restore could report success over settings that were never written.** Preferences are persisted through a library whose default is an asynchronous write, and the caller force-stops this app the moment it hears success — so an import now flushes synchronously *before* replying.
- **A repeated backup request could kill the app.** Once a service has been started in the foreground it must say so whatever it then decides; a request carrying an already-handled job id returned early without doing that, which the platform punishes by killing the process.
- **A slow backup could be mistaken for a dead app.** Progress was only sent when the export had something new to report, but the destination is a descriptor the *caller* drains — a single write can block for as long as the reader is slow. Progress now also beats on a timer, independently of the work.

## 白い熊 SimpleX 7.1-beta.0+1 — 2026-08-14

Built on upstream **v7.1.0-beta.0**.

**Packaging**
- Upstream split the Android app into `google` (Play Billing, bundle-only) and `foss` (APK, default) product flavors in 7.1, and added a task-graph guard that rejects a release APK containing Play Billing. This build is the **`foss`** variant — no Play dependencies — assembled via `:android:assembleFossRelease`; the build tooling and the README build instructions were updated to match.

**Rebase**
- All 25 downstream commits replayed onto `v7.1.0-beta.0`. The IME-commit-race fix is **still required**: upstream did not touch `PlatformTextField.android.kt` between 7.0.0 and 7.1.0-beta.0, and the stale-snapshot `setText` that wipes IME commits is present verbatim.

## 白い熊 SimpleX 7.0+2 — 2026-07-29

Built on upstream **v7.0.0**.

**保存復元 headless export**
- The automation contract now *states which categories should start ticked*, so a caller no longer has to guess a sensible default selection.
- A running export can be **cancelled from outside**. The archive is written under a temporary name and only claims its real filename once complete, so a cancelled run leaves the backup directory exactly as it found it — never a half-written file that looks finished.
- The cancel check runs between the copy buffers of the chat-database stream, not merely between categories, so aborting a multi-gigabyte export takes effect in milliseconds instead of playing out to the end.

## 白い熊 SimpleX 7.0-beta.6+12 — 2026-07-29

Built on upstream **v7.0.0-beta.6**.

**UI**
- Untinted surfaces: stock lifts "raised" dark surfaces by mixing text color into the background, which on a black/yellow theme comes out olive-green. Every surface is now pure black, separated by a rounded yellow border instead — profile sheet, settings cards, app bars, one-hand chooser.
- The muted color carrying timestamps, delivery dots, date headers and toolbar icons changed from translucent yellow (`#99ffff00`, effectively `#999900` over black) to opaque `#FFFF00`.
- The **bottom** bar is 50% taller than stock — and only the bottom one — with its avatar and new-chat button scaled to match, for one-handed use on a foldable.
- Long-press shortcuts into the UI page fire at 250 ms instead of the platform default, without making message menus trigger accidentally.
- **Private notes** is hidden from the chat list unless explicitly switched on.
- **Delivery tick glyphs**: each indicator's *shape* is now selectable — single, double or triple tick, dot, tick in a circle, up arrow, clock, exclamation mark, or hidden. The picker previews every option at the configured size, color and thickness, drawn by the same code the chat footer uses. Delivered defaults to a **dot** rather than a second tick, with a dot-size multiplier (1–5 in tenths).

## 白い熊 SimpleX 7.0-beta.6+3 — 2026-07-25

Built on upstream **v7.0.0-beta.6**.

**保存復元 headless state export (automation contract)**
- The full UI export now runs **headlessly** on a token-gated broadcast, so an automation task can back the app up without touching the phone. The token lives on the UI page, is copied with a tap, and is regenerable; the feature is off by default and nothing responds until the switch is on.
- The app writes exactly one ZIP wherever the caller names, reports progress in real counts (`区分 3/8 — Chat bubbles`, or `512 MB / 4.2 GB` while streaming the chat database), and replies with the written path and its exact size.
- Categories are selectable by id, down to sub-options such as the font files alone.
- Replies are always sent as a fresh broadcast with `FLAG_INCLUDE_STOPPED_PACKAGES`, because EMUI drops Binders and severs the ordered-result channel.
- `MANAGE_EXTERNAL_STORAGE` is declared so the contract's absolute `path` extra works.
- Export filenames moved to the family convention `shiroikuma-simplex_<timestamp>.zip`; the previous `shiroikuma-simplex-ui_` prefix is still recognised on import.

## 白い熊 SimpleX 7.0-beta.5+3 — 2026-07-24

Built on upstream **v7.0.0-beta.5**.

**Export / Import**
- **Accounts** became an export/import category: the archive embeds the full SimpleX chat-database archive — all profiles, contacts and messages — making one export a complete portable backup. Importing it replaces the database after an explicit confirmation.

## 白い熊 SimpleX 7.0-beta.5+2 — 2026-07-24

Built on upstream **v7.0.0-beta.5**.

**The 白い熊 Simplex UI page**
- A single settings page — first item in Settings, also reachable by long-pressing the cog, the avatar, the chat menu or the new-chat button — collecting every appearance control in one place: global background/text/accent/secondary colors applied after theme resolution, an external `.ttf`/`.otf` font replacing Inter app-wide with a size slider, chat-list name color and avatar roundness, per-direction bubble background/text/border colors with border width, corner roundness, tail toggle and sender-row sizing, date-header styling, and call-icon scale. Every control has a live preview; colors are picked in an RGBA slider editor with one-tap recent-color presets.
- Styled kxkb-fashion: bold yellow headings underlined exactly as wide as their text, sections split by hairline rules.

**Export / Import**
- Pick an export directory once and the page shows your latest export whenever it opens. Export writes a ZIP (manifest + one JSON per category + your font files) one-tap into that directory; import restores any selection of categories — App colors, Font, Chat list, Chat bubbles, Chat view, Delivery ticks — from any exported archive, with a restart-now option to apply everything.

## 白い熊 SimpleX 7.0-beta.2+1 — 2026-07-03

Built on upstream **v7.0.0-beta.2**. First published fork release.

**The reason the fork exists — dictionary keyboards actually work**
- Stock SimpleX for Android has a Compose snapshot race in its message field: when an IME *commits* text — tapping a suggestion, autocorrect-on-space, selecting a CJK candidate — the app's state sync fires with a value captured before the commit, decides the `EditText` has diverged, and calls `setText` with the stale text, **wiping the keyboard's commit**. Dictionary-based keyboards (Multiling O and friends) constantly lose words as a result.
- The fix re-reads the fresh compose state *inside* the `AndroidView` update lambda, so the divergence check sees what the IME just wrote; adds a composing-region guard so an active multi-step composition is never destroyed by `setText`; and declares `TYPE_TEXT_FLAG_AUTO_CORRECT` on the input type. Android analogue of upstream's iOS-only fix in PR #4045 — the bug is still present upstream.

**Delivery ticks**
- Sent/delivered indicators are scalable from 1× to 15×, with configurable stroke thickness and an individual color each. They are redrawn as true vector strokes on a Canvas, so they stay crisp at any size instead of plateauing at the stock icon's intrinsic resolution.

**Identity & packaging**
- `applicationId` `shiroikuma.simplex` and a matching FileProvider authority, so the fork installs **side-by-side** with official SimpleX Chat from F-Droid. The Kotlin/Java namespace stays `chat.simplex.app`.
- App name `白い熊 SimpleX`; launcher icon restyled into the fork's black/yellow scheme — the SimpleX hashmark traced in yellow on black, faithful to upstream's geometry.
- APKs are `arm64-v8a` only, versioned `<upstream>+<build>` with version codes (`upstream code × 10000 + build`) that always sort above the corresponding upstream build.
- Issue templates de-branded to point at this fork rather than upstream.

---

# Release History

## v6.5

30 April, 2026

Public channels - speak freely!
- Reliability: many relays per channel.
- Ownership: you can run your own relays.
- Security: owners hold channel keys.
- Privacy: for owners and subscribers.

Easier to invite your friends: we made connecting simpler for new users.

Safe web links:
- opt-in to send link previews.
- use SOCKS proxy for previews (if enabled).
- prevent hyperlink phishing.
- remove link tracking.

Non-profit governance: to make SimpleX Network last.

Read more on April 30 at 20:00 UTC: https://simplex.chat/blog/20260430-simplex-channels-v6-5-consortium-crowdfunding-freedom-of-speech.html

## v6.4

15 July, 2025

- Connect faster: message instantly once you tap Connect.
- Review group members: chat with new members before they join.
- Chat with admins: send your private feedback to group owners.
- New group role: Moderator - can remove messages and block members.
- Improved message delivery - less traffic on mobile networks.

Read about the new UX for making connections in the blog post: https://simplex.chat/blog/20250703-simplex-network-protocol-extension-for-securely-connecting-people.html

## v6.3

7 March, 2025

Better groups.
- Mention members and get notified when mentioned.
- Send private reports to moderators.
- Delete, block and change role for multiple members at once (Android and desktop only).
- Faster sending messages and faster deletion.

Better chat navigation
- Organize chats into lists to keep track of what's important.
- Jump to found and forwarded messages.

Better privacy and security.
- Private media file names.
- Message expiration in chats.

Read more on March 8: https://simplex.chat/blog/20250308-simplex-chat-v6-3-new-user-experience-safety-in-public-groups.html

## v6.2

7 December, 2024

- SimpleX Chat and Flux (https://runonflux.com) made an agreement to include servers operated by Flux into the app – to improve metadata privacy.
- Business chats – your customers' privacy.
- Improved user experience of chats:
  - Open chat on the first unread message.
  - Jump to quoted messages anywhere in the conversation.
  - See who reacted to messages.
- Improved iOS push notifications.

Read more on December 10: https://simplex.chat/blog/20241210-simplex-network-v6-2-servers-by-flux-business-chats.html

## v6.1

12 October, 2024

Better security:
- SimpleX protocols reviewed by Trail of Bits.
- security improvements (don't worry, there is nothing critical there).

Better calls:
- you can switch audio and video during the call
- share the screen from desktop app.

Better iOS notifications:
- improved delivery, reduced traffic usage.
- more improvements are coming soon!

Better user experience:
- switch chat profile for 1-time invitations.
- customizable message shape.
- better message dates.
- forward up to 20 messages at once.
- delete or moderate up to 200 messages.

The protocols review by Trail of Bits and release announcement will be published on October 14 afternoon here: https://simplex.chat/blog/20241014-simplex-network-v6-1-security-review-better-calls-user-experience.html

## v6.0

11 August, 2024

New chat experience:
- connect to your friends faster.
- archive contacts to chat later.
- delete up to 20 messages at once.
- increase font size.
- new chat themes on iOS - same as on Android and desktop in the previous version.
- reachable chat toolbar - use the app with one hand.

New media options:
- share from other apps (iOS).
- play from the chat list.
- blur for better privacy.

Private routing: it protects your IP address and connections and is now enabled by default.

Connection and servers information: to control your network status and usage.

Read more on 8/14: https://simplex.chat/blog/20240814-simplex-chat-vision-funding-v6-private-routing-new-user-experience.html

## v5.8

3 June, 2024

- private message routing to protect IP addresses (opt-in in this version).
- protect IP address when receiving files.
- chat themes with wallpapers - set themes for all chats app-wide, per chat profile and per conversation - Android and desktop apps.
- some groups permissions can now be granted to admins only.
- improved message and file delivery with reduced battery usage.
- Persian interface language - Android and desktop apps.

Read more: https://simplex.chat/blog/20240604-simplex-chat-v5.8-private-message-routing-chat-themes.html

## v5.7

26 April, 2024

- quantum resistant end-to-end encryption – will be enabled for all direct chats!
- forward and save messages and files, without revealing the source.
- improved calls: in-call sounds when connecting calls, better support for bluetooth headphones.
- customizable shapes of profile images - from square to circle.
- more reliable network connection.

Lithuanian UI language in Android and desktop apps - thanks to our users!

Read more: https://simplex.chat/blog/20240426-simplex-legally-binding-transparency-v5-7-better-user-experience.html

## v5.6

21 March, 2024

1. **Quantum resistant end-to-end encryption** in direct chats (BETA).
   It can be enabled for the new contacts by *Post-quantum E2EE* toggle in dev tools, and for the existing contacts - both users need to tap *Allow PQ encryption* in contact information page (and the toggle in dev tools should be enable for this button to be available).
   Once quantum resistant shared secret is agreed, there will be a message indicating it - it takes about 2-3 messages from each side to be sent in turns before it gets enabled.
   Read more about end-to-end encryption in SimpleX Chat here: https://simplex.chat/blog/20240314-simplex-chat-v5-6-quantum-resistance-signal-double-ratchet-algorithm.html

2. **App data migration**.
   As suggested by one of SimpleX Chat users in our [users group](simplex:/contact#/?v=1-4&smp=smp%3A%2F%2FPQUV2eL0t7OStZOoAsPEV2QYWt4-xilbakvGUGOItUo%3D%40smp6.simplex.im%2Fos8FftfoV8zjb2T89fUEjJtF7y64p5av%23%2F%3Fv%3D1-2%26dh%3DMCowBQYDK2VuAyEAQqMgh0fw2lPhjn3PDIEfAKA_E0-gf8Hr8zzhYnDivRs%253D%26srv%3Dbylepyau3ty4czmn77q4fglvperknl4bi2eb2fdy2bh4jxtf32kf73yd.onion&data=%7B%22type%22%3A%22group%22%2C%22groupLinkId%22%3A%22lBPiveK2mjfUH43SN77R0w%3D%3D%22%7D), you can now migrate all data from one device to a new app installation by uploading it to the configured XFTP relays and then scanning QR code from the new device – choose *Migrate to another device* from the app settings and *Migrate from another device* on the first screen after installing the app.

3. **Use the app during the audio and video calls**.
  Now you can continue using the app, with small video if it's a video call.

Also in this version:
- admins can block a member for all other members.
- much faster leaving and deleting groups.
- filtering chats no longer includes muted chats with unread messages.
- reduced memory usage when sending large files.
- desktop: scrollbars in all views with the scrolling - finally!
- iOS:
  - fixed rendering glitches with messages and context menus.
  - added Hungarian interface language.

The blog post with the announcement is coming on 3/23/2024.

## v5.5

23 January, 2024

- private notes - with encrypted files and media.
- paste link to connect - search bar now accepts invitation links.
- optional recent history in groups.
- improved message delivery - with reduced battery usage.
- reveal secrets in messages by tapping them.
- all files in local app storage are encrypted by default.
- allow deleting the last visible user profile.
- do not share contact address in member profile.
- many fixes!

Also, we added Hungarian (Android only) and Turkish interface - thanks to the users and Weblate (https://github.com/simplex-chat/simplex-chat/tree/stable#help-translating-simplex-chat).

## v5.4

25 November, 2023

- Link mobile and desktop apps via secure quantum-resistant protocol.
- Better groups:
  - Faster to join and more reliable.
  - Create groups with incognito profile.
  - Block group members to hide their messages.
  - Prohibit files and media in a group.
- Better calls:
  - Connect faster and more stable (still far from great).
  - Screen sharing in video calls in desktop app.
- Other improvements:
  - profile names now allow spaces.
  - when you delete contacts, they are optionally notified.
  - previously used and your own SimpleX links are recognised by the app.
  - many fixes and improvements.

## v5.3

22 September, 2023

All apps (Android, iOS, desktop):
- encrypt local files in app storage (except videos).
- improved groups:
  - delivery receipts (up to 20 members).
  - send direct messages to members even after contact is deleted.
  - faster and more stable.
- simplified incognito mode.
- new privacy settings: show last messages & save draft.
- faster app loading.
- reduced memory usage by 40%.
- fixed bug preventing group members connecting (it will only help the new connections).
- iOS app fixes:
  - playing videos on full screen.
  - screen reader for messages.
  - fixed most background crashes.

Also, 6 new interface languages added by the users: Arabic*, Bulgarian, Finnish, Hebrew*, Thai and Ukrainian!

\* Android and desktop only

## v5.2

22 July, 2023

- message delivery receipts – with opt out per contact!
- filter favorite and unread chats.
- keep your connections working after restoring from backup.
- share your address with group members via your chat profile.
- improved disappearing messages.
- a bit more usable groups.
- chat preference to prohibit message reactions.
- restart and shutdown buttons.
- more stable message delivery.

Read more: https://simplex.chat/blog/20230722-simplex-chat-v5-2-message-delivery-receipts.html

## v5.1

22 May, 2023

Mobile apps:
- message reactions 🚀
- self-destruct passcode
- improved messages:
  - voice messages up to 5 minutes.
  - custom time to disappear - can be set just for one message.
  - message editing history.
- setting to disable audio/video calls per contact.
- welcome message visible in group profile.

Android only:
- new design and custom themes for Android - you can share them!
- configurable SOCKS proxy port.
- improved calls on lock screen.
- fixes for sending files.
- locale-dependent formatting of time and date.

Also, the users have added Japanese and Portuguese (Brazil) interfaces (the latter is available on Android only) - huge thanks!

## v5.0

20 April, 2023

- send videos and files up to 1gb - the recipient must have at least version 4.6.1.
- you can self-host XFTP servers and configure the app to use your servers.
- passcode as an alternative to system/device authentication.
- support for IPv6 server addresses.
- configurable SOCKS proxy host and port in Android app.

Also we added Polish interface language – [thanks to the users and Weblate](https://github.com/simplex-chat/simplex-chat#help-translating-simplex-chat).

See more details in this post: https://simplex.chat/blog/20230422-simplex-chat-vision-funding-v5-videos-files-passcode.html

## v4.6

25 March, 2023

Mobile apps:

- hidden chat profiles – you can protect them with a password!
- audio/video calls:
  - iOS: completely re-implemented using WebRTC native library and iOS CallKit. Calls now work when the app is in background, and can be answered when the app is fully stopped.
  - Android: added support for bluetooth headphones, volume control in video calls, proximity sensor turns off screen in audio calls.
- group moderation. Admins now can delete member messages and disable members (by assigning "observer" role).
- group welcome message to show to the new users when they join.
- reduced battery usage, particularly when sending messages to large groups.
- Chinese and Spanish interface.

Android app now supports Android 8+ (API 26+), and also supports 32 bit/ARMv7a devices via a separate APK. If you don't know which APK you need, try simplex.apk first. You can check your device CPU in z-cpu app.

Terminal / CLI app:

- hidden profiles are supported.
- improved help, with all supported commands included.

## v4.5

3 February, 2023

- multiple chat profiles: use different names, avatars and transport isolation.
- transport isolation: separate transport connections are used for each chat profile (default) or for each connection (BETA – enable dev tools to make this option available in Network & Servers.)
- message draft: the last message text and any attachments are now preserved when you leave the conversation (while the app is running).
- private filenames: to protect your timezone, image and voice message files now use UTC time.

## v4.4

31 December, 2022

- disappearing messages - with mutual agreement!
- live messages – they update for all recipients as you type them, every few seconds.
- connection security code verification, for contacts and group members – protect from MITM attack (e.g. invitation link substitution).
- performance improvements - faster UI loading, faster group deletion, etc.

Mobile apps:
- French language support in the UI!

iOS app:
- send animated images and "stickers" (e.g., from GIF and PNG files and from 3rd party keyboards)

## v4.3

4 December, 2022

Mobile apps:
- instant voice messages!
- irreversible deletion of sent messages on recipients devices (depends on chat preferences)
- an option to hide the app screen in the recent apps, and also prevent the screenshots on Android
- add SMP servers by scanning QR code, support for server passwords (with the new version 4.0 of SMP server)
- improved privacy and security of SimpleX invitation links in the app

## v4.2

6 November, 2022

- fixed issues from security audit!
- group links - group admins can create the links for new members to join
- auto-accept contact requests + configure to accept incognito and welcome message
- change group member role
- mark chat as unread
- on Android:
  - support for image/gif/sticker keyboards
  - fix keyboard bug with backspace

Beta features (enable Developer tools):
- manually switch contact or member to another address / server
- receive files faster (enable in Privacy settings)

## v4.1

13 October, 2022

Changes:
- automatic message deletion (set TTL per-chat or globally)
- change group member roles
- send multiple images at once
- connection aliases and information view
- share text and files from other apps into SimpleX (Android)
- image gallery (Android)
- scroll to quoted message (Android)
- German translations
- improved connection stability and performance

## v4.0

24 September, 2022

Changes:

Local database encryption with passphrase on iOS, Android, Linux, Mac!

Mobile apps:
- configurable WebRTC ICE servers - see https://github.com/simplex-chat/simplex-chat/blob/stable/docs/WEBRTC.md
- improved stability of establishing direct and group connections, files transfers and message reception.
- support for animated images on Android
- German language UI
- deleting files and media

Terminal app:
- disable messages and notifications per contact / group

For developers:
- [TypeScript SDK for integrating with SimpleX Chat](#typescript-sdk-for-integrating-with-simplex-chat) (e.g., chat bots or chat assistants).

## v3.2

20 August, 2022

Changes:
- use .onion addresses of the servers (if available) when Tor is used – it is based on a separate setting on iOS.
- endless scrolling and search in chats
- UI improvements
- reduced Android APK size (from 200 to 46Mb)

## v3.1

6 August, 2022

Mobile apps:
- secret chat groups!
- support accessing SimpleX messaging servers via Orbot (both iOS and Android)
- new app icons
- advanced network settings
- improved battery usage and traffic

Terminal app:
- support SOCKS5 proxy
- `/info` command to show information and servers for contacts and group members: use `/info <name>` for contact and `/info #<group> <name>` for member information.

## v3.0

9 July, 2022

Changes:

Chat core:
- support for push notifications on iOS
- support for database export/import in mobile clients

Terminal client:
- automatically accept contact requests and sending reply message with `/auto_accept on` and `/auto_accept on <message>` coomands

Mobile clients:
- instant push notifications for iOS (the sending clients have to be upgraded too for notifications to work),
- e2e encrypted WebRTC audio/video calls,
- export and import of chat database, allowing to move the chat profile to another device,
- improved privacy and performance of the protocol.

Please see [this post](https://github.com/simplex-chat/simplex-chat/blob/stable/blog/20220711-simplex-chat-v3-released-ios-notifications-audio-video-calls-database-export-import-protocol-improvements.md) for more details.

## v2.2

1 June, 2022

Changes:
- WebRTC calls integrated with CallKit (iOS)
- call notifications and alerts (Android)
- local authentication / app lock (both platforms)
- call settings and invitation timeouts
- privacy settings: auto-accepting images, link previews
- paste image from clipboard (iOS)
- SMP servers settings page (iOS)

## v2.1

21 May, 2022

New commands for terminal users:
- /clear - delete all messages in a conversation
- /image - send file as image for mobile clients
- /fforward - forward file to another conversation
- /image_forward - forward image to another conversation

## v2.0

11 May, 2022

For terminal users:
- /tail command to show the last messages from a given chat or from all chats

## v1.6

16 April, 2022

Changes:
- Improved stability of network connection.
- The new protocol to exchange files, in preparation to support images, files and groups in mobile apps. It makes sending files to groups much more efficient, and allows attaching files to the text messages. This version is backwards and forwards compatible, so you can exchange the files with the previous version. It will not be possible to receive the files sent from the next version (1.7) in the previous version (1.5) - please upgrade.
- **Up arrow** key in the terminal can be used to edit the last message you sent.
- CLI option to execute a single command / send one message, e.g. to use in CI to notify about the build completion, or for any other scenario.
- Library support + [chat bot examples](https://github.com/simplex-chat/simplex-chat/tree/stable/apps) to create SimpleX Chat chat bots.

## v1.5

3 April, 2022

Edit, delete and reply to messages, in the mobile apps and from the terminal.

## v1.4

26 March, 2022

Changes:
- message edit and delete in mobile apps
- profile images
- TCP keep-alive replacing SMP protocol pings (improved connection stability)
- bug fixes for chat scrolling and empty chat views

## v1.3

26 February, 2022

Changes:
- markdown support in messages (both platforms)
- user addresses (Android)
- group member names shown in messages
- display name validation
- asynchronous message processing (improved performance)
- search in chats
- Android app UI redesign (welcome page, help view, dark mode fixes)

## v1.2

14 February, 2022

Changes:
- message sent/unread status indicators (iOS)
- search in chats
- auto-accept contact requests option
- deduplicate contact requests
- iOS public beta launch
- connection stability fixes

## v1.1

2 February, 2022

- TLS 1.3 support.
- Terminal app is now also a backend for our new mobile app - public access to our new iOS app via TestFlight is coming soon!
- The code base now includes an iOS app preview.

## v1.0

12 January, 2022

### The most private and secure chat and application platform

We are building a new platform for distributed Internet applications where privacy of the messages _and_ the network matter. [SimpleX Chat](https://github.com/simplex-chat/simplex-chat) is our first application, a messaging application built on the SimpleX platform.

### What is SimpleX?

There is currently no messaging application other than SimpleX Chat that guarantees metadata privacy - who is communicating with whom and when. SimpleX is designed to not use any permanent users identities to protect meta-data privacy. See [SimpleX overview](https://github.com/simplex-chat/simplexmq/blob/master/protocol/overview-tjr.md) for more details.

### SimpleX protocol changes

Best possible E2E encryption - the only messenger using two-layer E2E encryption, with one layer using double ratchet protocol that provides forward secrecy and break-in recovery, and additional encryption layer providing meta-data protection. See more details about encryption algorithms in [SimpleXMQ change log](https://github.com/simplex-chat/simplexmq/blob/master/CHANGELOG.md#100).

Performance and space efficiency improvements - protocol overhead is reduced from circa 15% to 3.7% thanks to binary encoding, and performance is substantially improved due to more efficient cryptographic algorithms.

Shorter invitation and contact links due to switching from long RSA to much shorter Curve448/25519 keys - for example, you can connect to the team via [team's SimpleX Chat contact address](https://simplex.chat/contact#/?v=1&smp=smp%3A%2F%2FPQUV2eL0t7OStZOoAsPEV2QYWt4-xilbakvGUGOItUo%3D%40smp6.simplex.im%2FK1rslx-m5bpXVIdMZg9NLUZ_8JBm8xTt%23MCowBQYDK2VuAyEALDeVe-sG8mRY22LsXlPgiwTNs9dbiLrNuA7f3ZMAJ2w%3D) (you need to use it in terminal app) or just by using `/simplex` command in the chat.

This [this post](https://github.com/simplex-chat/simplex-chat/blob/master/blog/20220112-simplex-chat-v1-released.md) for more information.

