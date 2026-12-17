#!/usr/bin/env python3
"""Sanity-check facedata text ↔ Lua parse contract without a band."""
from __future__ import annotations

import re
import sys
from pathlib import Path

SAMPLE = Path(__file__).resolve().parents[1] / "samples" / "cgm.txt"


def parse(text: str) -> dict:
    d: dict = {}
    numbers = {
        "v", "time", "mgdl", "low", "high", "mgdlUnits", "bat", "span", "staleAfter"
    }
    for key, value in re.findall(r"([%\w]+)=([^\n]*)", text):
        d[key] = float(value) if key in numbers and value != "" else value
    readings = []
    for t, v in re.findall(r"(\d+):(\d+)", d.get("points") or ""):
        readings.append((int(t), int(v)))
    d["readings"] = readings
    return d


def main() -> int:
    text = SAMPLE.read_text(encoding="utf-8")
    d = parse(text)
    assert int(d["v"]) == 1, d
    assert d.get("val"), d
    assert len(d["readings"]) >= 2, d
    assert d["readings"][0][0] < d["readings"][-1][0], d
    print(f"ok: val={d['val']} points={len(d['readings'])} trend={d.get('trend')}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
