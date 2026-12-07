"""血糖单位、趋势和显示文案。Nightscout 接口里的血糖一律是 mg/dL。"""

from __future__ import annotations

import math
import time
from datetime import datetime

# 跟多数上传端 / Dexcom / 国内常用显示一致：直接除以 18 再保留一位小数。
# 用 18.0182 时，很多读数会比上传端低 0.1。
MGDL_PER_MMOL = 18.0

URGENT_LOW_MGDL = 54.0
VERY_HIGH_MGDL = 250.0

LEVEL_COLOR = {
    "urgent_low": "#FF375F",
    "low": "#FF5A7A",
    "in_range": "#3DDC97",
    "high": "#FFB020",
    "very_high": "#FF6A3D",
    "stale": "#9A9AA6",
    "empty": "#8E8E9A",
}

DIRECTION_ARROW = {
    "DoubleUp": "↑↑",
    "SingleUp": "↑",
    "FortyFiveUp": "↗",
    "Flat": "→",
    "FortyFiveDown": "↘",
    "SingleDown": "↓",
    "DoubleDown": "↓↓",
    "NOT COMPUTABLE": "·",
    "NONE": "·",
    "RateOutOfRange": "⚠",
}

DIRECTION_TEXT = {
    "DoubleUp": "快速上升",
    "SingleUp": "上升",
    "FortyFiveUp": "缓慢上升",
    "Flat": "平稳",
    "FortyFiveDown": "缓慢下降",
    "SingleDown": "下降",
    "DoubleDown": "快速下降",
    "NOT COMPUTABLE": "趋势未知",
    "NONE": "趋势未知",
    "RateOutOfRange": "变化过快",
}

TREND_TO_DIRECTION = {
    1: "DoubleUp",
    2: "SingleUp",
    3: "FortyFiveUp",
    4: "Flat",
    5: "FortyFiveDown",
    6: "SingleDown",
    7: "DoubleDown",
}

STALE_MS = 12 * 60 * 1000


def unit_label(unit: str) -> str:
    return "mmol/L" if unit == "mmol" else "mg/dL"


def round_half_up(value: float, digits: int = 1) -> float:
    """按 Nightscout / JavaScript Math.round 的方式取整。"""
    factor = 10**digits
    return math.floor(value * factor + 0.5) / factor


def to_display(mgdl: float, unit: str) -> float:
    if unit == "mmol":
        return round_half_up(mgdl / MGDL_PER_MMOL, 1)
    return round_half_up(mgdl, 0)


def from_display(value: float, unit: str) -> float:
    if unit == "mmol":
        return value * MGDL_PER_MMOL
    return value


def format_value(mgdl: float, unit: str) -> str:
    value = to_display(mgdl, unit)
    if unit == "mmol":
        return f"{value:.1f}"
    return f"{value:.0f}"


def format_delta(delta_mgdl: float, unit: str) -> str:
    value = to_display(delta_mgdl, unit)
    if unit == "mmol":
        return f"{value:+.1f}"
    return f"{value:+.0f}"


def default_thresholds(unit: str) -> tuple[float, float]:
    if unit == "mgdl":
        return 70.0, 180.0
    return 3.9, 10.0


def level_name(mgdl: float, low_mgdl: float, high_mgdl: float) -> str:
    if mgdl < low_mgdl:
        if mgdl < URGENT_LOW_MGDL:
            return "urgent_low"
        return "low"
    if mgdl > high_mgdl:
        if mgdl > VERY_HIGH_MGDL:
            return "very_high"
        return "high"
    return "in_range"


def direction_from_rate(mgdl_per_min: float) -> str:
    if mgdl_per_min >= 3:
        return "DoubleUp"
    if mgdl_per_min >= 2:
        return "SingleUp"
    if mgdl_per_min >= 1:
        return "FortyFiveUp"
    if mgdl_per_min > -1:
        return "Flat"
    if mgdl_per_min > -2:
        return "FortyFiveDown"
    if mgdl_per_min > -3:
        return "SingleDown"
    return "DoubleDown"


def arrow_for(direction: str | None) -> str:
    if not direction:
        return ""
    return DIRECTION_ARROW.get(direction, "·")


def text_for(direction: str | None) -> str:
    if not direction:
        return ""
    return DIRECTION_TEXT.get(direction, "")


def ago_text(ts_ms: int, now_ms: int | None = None) -> str:
    if now_ms is None:
        now_ms = int(time.time() * 1000)
    seconds = max(0, (now_ms - ts_ms) // 1000)
    if seconds < 45:
        return "刚刚"
    if seconds < 3600:
        return f"{seconds // 60} 分钟前"
    if seconds < 86400:
        hours = seconds // 3600
        minutes = (seconds % 3600) // 60
        if minutes and hours < 6:
            return f"{hours} 小时 {minutes} 分钟前"
        return f"{hours} 小时前"
    return datetime.fromtimestamp(ts_ms / 1000).strftime("%m-%d %H:%M")


def is_stale(ts_ms: int, now_ms: int | None = None) -> bool:
    if now_ms is None:
        now_ms = int(time.time() * 1000)
    return now_ms - ts_ms >= STALE_MS


def clock_text(ts_ms: int) -> str:
    return datetime.fromtimestamp(ts_ms / 1000).strftime("%H:%M")


def tick_text(ts_ms: int, span_ms: int) -> str:
    moment = datetime.fromtimestamp(ts_ms / 1000)
    if span_ms >= 18 * 3600 * 1000:
        return moment.strftime("%d日 %H:%M")
    return moment.strftime("%H:%M")
