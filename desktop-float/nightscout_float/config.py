"""配置保存在本机，API Secret 和 Token 用 Windows DPAPI 加密。"""

from __future__ import annotations

import base64
import ctypes
import json
import os
from ctypes import wintypes
from dataclasses import dataclass, replace
from pathlib import Path

from nightscout_float.units import default_thresholds

DEFAULT_URL = ""
DEFAULT_SECRET = ""


class DATA_BLOB(ctypes.Structure):
    _fields_ = [
        ("cbData", wintypes.DWORD),
        ("pbData", ctypes.POINTER(ctypes.c_byte)),
    ]


_crypt32 = ctypes.WinDLL("crypt32", use_last_error=True)
_kernel32 = ctypes.WinDLL("kernel32", use_last_error=True)

_crypt32.CryptProtectData.argtypes = [
    ctypes.POINTER(DATA_BLOB),
    wintypes.LPCWSTR,
    ctypes.c_void_p,
    ctypes.c_void_p,
    ctypes.c_void_p,
    wintypes.DWORD,
    ctypes.POINTER(DATA_BLOB),
]
_crypt32.CryptProtectData.restype = wintypes.BOOL

_crypt32.CryptUnprotectData.argtypes = [
    ctypes.POINTER(DATA_BLOB),
    ctypes.c_void_p,
    ctypes.c_void_p,
    ctypes.c_void_p,
    ctypes.c_void_p,
    wintypes.DWORD,
    ctypes.POINTER(DATA_BLOB),
]
_crypt32.CryptUnprotectData.restype = wintypes.BOOL

_kernel32.LocalFree.argtypes = [ctypes.c_void_p]
_kernel32.LocalFree.restype = ctypes.c_void_p


def _blob(data: bytes) -> tuple[DATA_BLOB, ctypes.Array]:
    buffer = ctypes.create_string_buffer(data, len(data))
    blob = DATA_BLOB(len(data), ctypes.cast(buffer, ctypes.POINTER(ctypes.c_byte)))
    return blob, buffer


def protect_text(text: str) -> str:
    if not text:
        return ""
    blob_in, _hold = _blob(text.encode("utf-8"))
    blob_out = DATA_BLOB()
    ok = _crypt32.CryptProtectData(
        ctypes.byref(blob_in),
        "NightscoutFloat",
        None,
        None,
        None,
        0,
        ctypes.byref(blob_out),
    )
    if not ok:
        raise OSError("无法加密凭据")
    try:
        encrypted = ctypes.string_at(blob_out.pbData, blob_out.cbData)
    finally:
        _kernel32.LocalFree(ctypes.cast(blob_out.pbData, ctypes.c_void_p))
    return base64.b64encode(encrypted).decode("ascii")


def unprotect_text(token: str) -> str:
    if not token:
        return ""
    blob_in, _hold = _blob(base64.b64decode(token))
    blob_out = DATA_BLOB()
    ok = _crypt32.CryptUnprotectData(
        ctypes.byref(blob_in),
        None,
        None,
        None,
        None,
        0,
        ctypes.byref(blob_out),
    )
    if not ok:
        raise OSError("无法解密凭据")
    try:
        raw = ctypes.string_at(blob_out.pbData, blob_out.cbData)
    finally:
        _kernel32.LocalFree(ctypes.cast(blob_out.pbData, ctypes.c_void_p))
    return raw.decode("utf-8")


def app_dir() -> Path:
    base = os.environ.get("APPDATA") or str(Path.home())
    path = Path(base) / "NightscoutFloat"
    path.mkdir(parents=True, exist_ok=True)
    return path


def config_path() -> Path:
    return app_dir() / "config.json"


def cache_path() -> Path:
    return app_dir() / "cache.json"


@dataclass
class Config:
    url: str = DEFAULT_URL
    secret_protected: str = ""
    token_protected: str = ""
    unit: str = "mmol"
    low: float = 3.9
    high: float = 10.0
    hours: int = 6
    interval_sec: int = 60
    opacity: float = 1.0
    scale: int = 100
    compact: bool = False
    always_on_top: bool = True
    ghost_auto: bool = True
    ghost_opacity: float = 0.42
    insecure_ssl: bool = False
    x: int | None = None
    y: int | None = None

    def secret(self) -> str:
        try:
            return unprotect_text(self.secret_protected)
        except (OSError, ValueError):
            return ""

    def token(self) -> str:
        try:
            return unprotect_text(self.token_protected)
        except (OSError, ValueError):
            return ""

    def set_secret(self, secret: str) -> None:
        self.secret_protected = protect_text(secret.strip())

    def set_token(self, token: str) -> None:
        self.token_protected = protect_text(token.strip())

    def clone(self) -> Config:
        return replace(self)

    def save(self) -> None:
        payload = {
            "url": self.url,
            "secret_protected": self.secret_protected,
            "token_protected": self.token_protected,
            "unit": self.unit,
            "low": self.low,
            "high": self.high,
            "hours": self.hours,
            "interval_sec": self.interval_sec,
            "opacity": self.opacity,
            "scale": self.scale,
            "compact": self.compact,
            "always_on_top": self.always_on_top,
            "ghost_auto": self.ghost_auto,
            "ghost_opacity": self.ghost_opacity,
            "insecure_ssl": self.insecure_ssl,
            "x": self.x,
            "y": self.y,
        }
        path = config_path()
        temporary = path.with_suffix(".json.tmp")
        temporary.write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")
        temporary.replace(path)


def default_config() -> Config:
    config = Config(url=DEFAULT_URL)
    config.set_secret(DEFAULT_SECRET)
    return config


def _as_bool(value: object, default: bool) -> bool:
    if isinstance(value, bool):
        return value
    return default


def _as_int(value: object, allowed: set[int], default: int) -> int:
    try:
        number = int(value)  # type: ignore[arg-type]
    except (TypeError, ValueError):
        return default
    return number if number in allowed else default


def load_config() -> Config:
    path = config_path()
    if not path.exists():
        return default_config()
    try:
        data = json.loads(path.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError):
        return default_config()
    if not isinstance(data, dict):
        return default_config()

    unit = data.get("unit")
    if unit not in ("mmol", "mgdl"):
        unit = "mmol"
    low_default, high_default = default_thresholds(unit)
    try:
        low = float(data.get("low", low_default))
        high = float(data.get("high", high_default))
    except (TypeError, ValueError):
        low, high = low_default, high_default
    if not low < high:
        low, high = low_default, high_default

    try:
        opacity = float(data.get("opacity", 1.0))
    except (TypeError, ValueError):
        opacity = 1.0
    opacity = min(1.0, max(0.35, opacity))
    try:
        scale = int(data.get("scale", 100))
    except (TypeError, ValueError):
        scale = 100
    scale = min(160, max(80, scale))
    try:
        ghost_opacity = float(data.get("ghost_opacity", 0.42))
    except (TypeError, ValueError):
        ghost_opacity = 0.42
    ghost_opacity = min(0.7, max(0.25, ghost_opacity))

    def optional_int(key: str) -> int | None:
        value = data.get(key)
        if value is None:
            return None
        try:
            return int(value)
        except (TypeError, ValueError):
            return None

    config = Config(
        url=str(data.get("url") or "").strip() or DEFAULT_URL,
        secret_protected=str(data.get("secret_protected") or ""),
        token_protected=str(data.get("token_protected") or ""),
        unit=unit,
        low=low,
        high=high,
        hours=_as_int(data.get("hours"), {3, 6, 12, 24}, 6),
        interval_sec=_as_int(data.get("interval_sec"), {30, 60, 120, 300}, 60),
        opacity=opacity,
        scale=scale,
        compact=_as_bool(data.get("compact"), False),
        always_on_top=_as_bool(data.get("always_on_top"), True),
        ghost_auto=_as_bool(data.get("ghost_auto"), True),
        ghost_opacity=ghost_opacity,
        insecure_ssl=_as_bool(data.get("insecure_ssl"), False),
        x=optional_int("x"),
        y=optional_int("y"),
    )
    if not config.secret_protected:
        config.set_secret(DEFAULT_SECRET)
    return config
