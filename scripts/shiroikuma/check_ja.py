#!/usr/bin/env python3
"""Every translatable string of the app has its Japanese: compare the key sets.

Base keys come from every base/strings*.xml, Japanese ones from every ja/strings*.xml. A key
without Japanese, a placeholder that differs, or a key that ja/strings_sk_upstream.xml (the
fork's Japanese for strings upstream's own Japanese lacks) now shares with upstream's
ja/strings.xml — upstream has translated it since, so our line must go — fails the check.
Run it before a build is called done, and after every rebase.
"""
import pathlib, re, sys

ROOT = pathlib.Path(__file__).resolve().parents[2] / "apps/multiplatform/common/src/commonMain/moko-resources"
# a brand name, the same in every language
EXEMPT = {"app_name"}
ENTRY = re.compile(r'<string\s+name="([^"]+)"([^>]*)>(.*?)</string>', re.S)

def read(lang):
    out = {}
    for f in sorted((ROOT / lang).glob("strings*.xml")):
        for m in ENTRY.finditer(f.read_text(encoding="utf-8")):
            if 'translatable="false"' in m.group(2):
                continue
            out.setdefault(m.group(1), []).append((f.name, m.group(3)))
    return out

base, ja = read("base"), read("ja")
bad = 0
missing = sorted(set(base) - set(ja) - EXEMPT)
for k in missing:
    print(f"no Japanese: {k}"); bad += 1
for k, where in ja.items():
    if len(where) > 1:
        print(f"twice in ja ({', '.join(w[0] for w in where)}): {k}"); bad += 1
ph = lambda s: sorted(re.findall(r"%(?:\d+\$)?[sd]", s))
for k in set(base) & set(ja):
    if ph(base[k][0][1]) != ph(ja[k][0][1]):
        print(f"placeholders differ: {k}"); bad += 1
print(f"{len(base)} translatable keys, {len(set(base) & set(ja))} with Japanese, {bad} problems")
sys.exit(1 if bad else 0)
