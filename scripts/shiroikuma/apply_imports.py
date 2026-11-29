#!/usr/bin/env python3
"""Point upstream's screens at the black-yellow drop-ins by their import lines alone.

The fork's pill buttons and role-coloured icons carry the names and parameters of the functions
they stand in for (apps/multiplatform/common/src/commonMain/kotlin/chat/simplex/common/ui/sk/
ShiroikumaWidgets.kt), so a file switches to them by an explicit import, which beats the star
import of androidx.compose.material:

  dev.icerock.moko.resources.compose.painterResource -> chat.simplex.common.ui.sk.painterResource
  a call of TextButton( / Button( / FloatingActionButton( / Icon(  -> import chat.simplex.common.ui.sk.<name>

Compose's own colour constants in upstream's screens become role-backed names the same way
(ui/theme/Color.kt: SkRed, SkStatusOk, SkOnMedia, SkScrim), so that they are settable roles:

  Color.Red -> SkRed    Color.Green -> SkStatusOk    Color.White -> SkOnMedia    Color.Black -> SkScrim

Left alone: the theme tables themselves (ui/theme), the wheel picker, the colours a message's own
formatting names (ChatModel's `red -> Color.Red`), colour arithmetic (`mixWith(Color.White`), the
QR code's bitmap black, the window's navigation bar, and the HTML span colours.

Upstream's notification accent `.setColor(0x88FFFF)` becomes the role NTF_ACCENT.

Idempotent. Run it after every rebase: when an import block conflicts, take upstream's side and
run this again. It prints the files it changed.
"""
import pathlib, re, sys

ROOT = pathlib.Path(__file__).resolve().parents[2] / "apps" / "multiplatform"
SK = "chat.simplex.common.ui.sk"
MOKO = "import dev.icerock.moko.resources.compose.painterResource"
DROPINS = ["TextButton", "Button", "FloatingActionButton", "Icon"]

THEME = "chat.simplex.common.ui.theme"
COLOURS = {"Red": "SkRed", "Green": "SkStatusOk", "White": "SkOnMedia", "Black": "SkScrim"}
# files whose constants are not a themed surface's colour
COLOUR_SKIP_FILES = {"QRCode.kt", "SimplexApp.kt", "Utils.android.kt", "ChatItemsMerger.kt"}
COLOUR_SKIP_DIRS = ("/ui/theme/", "/other/wheel-picker/", "/ui/sk/")
COLOUR_SKIP_LINE = re.compile(r"->\s*Color\.(Red|Green)\s*$|mixWith\(Color\.|^\s*//")


def colours(path, text):
    posix = path.as_posix()
    if path.name in COLOUR_SKIP_FILES or any(d in posix for d in COLOUR_SKIP_DIRS):
        return text
    used = set()
    out = []
    for line in text.split("\n"):
        # ChatModel maps a message's own formatting colour names: data, not a surface
        if not (COLOUR_SKIP_LINE.search(line) and "ChatModel.kt" in posix or "mixWith(Color." in line or line.lstrip().startswith("//")):
            for const, name in COLOURS.items():
                line, n = re.subn(r"(?<![\w.])Color\.%s\b" % const, name, line)
                if n:
                    used.add(name)
        out.append(line)
    new = "\n".join(out)
    if not used or re.search(r"^package %s\s*$" % re.escape(THEME), new, flags=re.M) or f"import {THEME}.*" in new:
        return new
    wanted = "".join(f"import {THEME}.{n}\n" for n in sorted(used) if f"import {THEME}.{n}\n" not in new)
    m = re.search(r"^import .*\n", new, flags=re.M)
    return new if m is None or not wanted else new[: m.start()] + wanted + new[m.start():]


changed = []
for path in sorted(ROOT.glob("*/src/**/*.kt")):
    if path.name == "ShiroikumaWidgets.kt":
        continue
    text = path.read_text(encoding="utf-8")
    new = text.replace(MOKO + "\n", f"import {SK}.painterResource\n")
    new = colours(path, new)
    # upstream's notification accent, a literal in six builders: a role
    new = new.replace(".setColor(0x88FFFF)", f".setColor({THEME}.SkRoles.argb({THEME}.SkRole.NTF_ACCENT))")
    code = "\n".join(l for l in new.splitlines() if not l.lstrip().startswith("//"))
    wanted = []
    for name in DROPINS:
        calls = re.search(r"(?<![\w.])%s\s*\(" % name, code)
        defines = re.search(r"\bfun\s+%s\s*\(" % name, code)
        ours = f"import {SK}.{name}\n"
        # a file that names Material's own explicitly keeps it: two explicit imports are ambiguous
        if f"import androidx.compose.material.{name}\n" in new:
            new = new.replace(ours, "")
            continue
        # the explicit import is needed beside `import ….ui.sk.*` too: two star imports are ambiguous
        if calls and not defines and ours not in new:
            wanted.append(ours)
    if wanted:
        m = re.search(r"^import .*\n", new, flags=re.M)
        if m is None:
            print(f"no import block in {path}", file=sys.stderr)
            continue
        new = new[: m.start()] + "".join(wanted) + new[m.start():]
    if new != text:
        path.write_text(new, encoding="utf-8")
        changed.append(path.relative_to(ROOT))

for p in changed:
    print(p)
print(f"{len(changed)} files changed")
