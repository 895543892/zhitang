#!/usr/bin/env python3
"""Fail if module build.gradle files embed Maven coordinates with inline versions.

Dependabot only updates gradle/libs.versions.toml. Inline "group:artifact:1.2.3"
strings drift and become a second source of truth. Allowed: project(), files(),
libs.* aliases, and commented lines.
"""

from __future__ import annotations

import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]

# Quoted Maven coordinate whose third component starts with a digit (or $var).
COORD = re.compile(
    r"""['"]([A-Za-z0-9._-]+:[A-Za-z0-9._-]+(?:;[^=]+=[^'"]+)?:[0-9$][^'"]*)['"]"""
)

SKIP_DIR_PARTS = {
    "tools",
    "archive",
    "build",
    ".gradle",
    "node_modules",
}


def should_scan(path: Path) -> bool:
    parts = set(path.parts)
    if parts & SKIP_DIR_PARTS:
        return False
    name = path.name
    return name in ("build.gradle", "build.gradle.kts")


def main() -> int:
    offenders: list[str] = []
    for path in sorted(ROOT.rglob("build.gradle*")):
        if not should_scan(path):
            continue
        text = path.read_text(encoding="utf-8")
        for lineno, line in enumerate(text.splitlines(), 1):
            stripped = line.lstrip()
            if stripped.startswith("//") or stripped.startswith("#") or stripped.startswith("*"):
                continue
            for match in COORD.finditer(line):
                coord = match.group(1)
                offenders.append(f"{path.relative_to(ROOT)}:{lineno}: {coord}")

    if offenders:
        print("Inline dependency versions found — move them to gradle/libs.versions.toml:")
        for item in offenders:
            print(f"  {item}")
        return 1

    print("OK: no inline Maven versions in module build.gradle files")
    return 0


if __name__ == "__main__":
    sys.exit(main())
