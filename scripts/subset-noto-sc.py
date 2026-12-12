#!/usr/bin/env python3
"""Subset res/font/noto_sans_sc_regular.ttf to glyphs used by the app strings.

Keeps ASCII printable + characters appearing in values / values-zh string XMLs.
Requires fontTools (`pip install fonttools`).

Usage:
  python scripts/subset-noto-sc.py
"""
from __future__ import annotations

import re
import subprocess
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
FONT = ROOT / "Common/src/main/res/font/noto_sans_sc_regular.ttf"
OUT = FONT  # in-place replace after writing to a temp path
TEXT_OUT = ROOT / "scripts/dist/noto_sc_glyphs.txt"
STRING_DIRS = [
    ROOT / "Common/src/main/res/values",
    ROOT / "Common/src/main/res/values-zh",
]


def collect_chars() -> str:
    chars = set(chr(c) for c in range(0x20, 0x7F))  # printable ASCII
    # Common punctuation / UI used outside strings
    chars.update("·•→←↑↓↔℃‰—–…“”‘’「」『』【】（）")
    tag_re = re.compile(r"<[^>]+>")
    for directory in STRING_DIRS:
        if not directory.is_dir():
            continue
        for xml_path in directory.glob("*.xml"):
            try:
                tree = ET.parse(xml_path)
            except ET.ParseError:
                text = xml_path.read_text(encoding="utf-8", errors="ignore")
                chars.update(tag_re.sub("", text))
                continue
            for elem in tree.iter():
                if elem.text:
                    chars.update(elem.text)
                if elem.tail:
                    chars.update(elem.tail)
                for value in elem.attrib.values():
                    chars.update(value)
    # Drop control chars that fontTools rejects as empty
    return "".join(sorted(c for c in chars if ord(c) >= 0x20))


def main() -> int:
    if not FONT.is_file():
        print(f"missing font: {FONT}", file=sys.stderr)
        return 1
    glyphs = collect_chars()
    TEXT_OUT.parent.mkdir(parents=True, exist_ok=True)
    TEXT_OUT.write_text(glyphs, encoding="utf-8")
    tmp = FONT.with_suffix(".subset.ttf")
    before = FONT.stat().st_size
    cmd = [
        sys.executable,
        "-m",
        "fontTools.subset",
        str(FONT),
        f"--text-file={TEXT_OUT}",
        "--layout-features=*",
        "--glyph-names",
        "--symbol-cmap",
        "--legacy-cmap",
        "--notdef-glyph",
        "--notdef-outline",
        "--recommended-glyphs",
        "--name-IDs=*",
        "--name-legacy",
        "--name-languages=*",
        f"--output-file={tmp}",
    ]
    print("running:", " ".join(cmd))
    subprocess.check_call(cmd)
    after = tmp.stat().st_size
    tmp.replace(FONT)
    print(f"subset {FONT.name}: {before:,} -> {after:,} bytes ({after / before:.0%})")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
