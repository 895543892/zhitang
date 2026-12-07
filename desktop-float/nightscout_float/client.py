"""读取 Nightscout /api/v1/entries。"""

from __future__ import annotations

import hashlib
import json
import math
import re
import ssl
import time
import urllib.error
import urllib.parse
import urllib.request
from dataclasses import dataclass

from nightscout_float.units import TREND_TO_DIRECTION, direction_from_rate


class NightscoutError(Exception):
    pass


class AuthError(NightscoutError):
    pass


@dataclass
class Point:
    ts: int
    mgdl: float
    direction: str | None = None
    device: str | None = None
    kind: str = "sgv"


@dataclass
class Snapshot:
    sgv: list[Point]
    mbg: list[Point]

    def to_json(self) -> dict:
        def dump(points: list[Point]) -> list[dict]:
            return [
                {
                    "ts": point.ts,
                    "mgdl": point.mgdl,
                    "direction": point.direction,
                    "device": point.device,
                    "kind": point.kind,
                }
                for point in points
            ]

        return {"sgv": dump(self.sgv), "mbg": dump(self.mbg)}

    @classmethod
    def from_json(cls, data: dict) -> Snapshot:
        def load(items: object, kind: str) -> list[Point]:
            points: list[Point] = []
            if not isinstance(items, list):
                return points
            for item in items:
                if not isinstance(item, dict):
                    continue
                try:
                    points.append(
                        Point(
                            ts=int(item["ts"]),
                            mgdl=float(item["mgdl"]),
                            direction=item.get("direction"),
                            device=item.get("device"),
                            kind=str(item.get("kind") or kind),
                        )
                    )
                except (KeyError, TypeError, ValueError):
                    continue
            points.sort(key=lambda point: point.ts)
            return points

        return cls(sgv=load(data.get("sgv"), "sgv"), mbg=load(data.get("mbg"), "mbg"))


def normalize_base(url: str) -> str:
    text = url.strip()
    if not text:
        raise NightscoutError("请填写 Nightscout 地址")
    if not re.match(r"^https?://", text, re.I):
        text = "https://" + text
    parts = urllib.parse.urlsplit(text)
    if not parts.netloc:
        raise NightscoutError("地址格式不正确")
    path = parts.path.rstrip("/")
    path = re.sub(r"/api(?:/v1)?(?:/entries(?:\.json)?)?$", "", path, flags=re.I)
    path = path.rstrip("/")
    return urllib.parse.urlunsplit((parts.scheme.lower(), parts.netloc, path, "", ""))


def secret_candidates(secret: str) -> list[str | None]:
    text = secret.strip()
    if not text:
        return [None]
    digest = hashlib.sha1(text.encode("utf-8")).hexdigest()
    if re.fullmatch(r"[0-9a-fA-F]{40}", text):
        return [text.lower(), digest]
    return [digest]


def _number(value: object) -> float | None:
    try:
        number = float(value)  # type: ignore[arg-type]
    except (TypeError, ValueError):
        return None
    if math.isnan(number) or math.isinf(number):
        return None
    return number


def _direction(item: dict) -> str | None:
    direction = item.get("direction")
    if isinstance(direction, str) and direction.strip():
        return direction.strip()
    trend = item.get("trend")
    try:
        return TREND_TO_DIRECTION.get(int(trend))
    except (TypeError, ValueError):
        return None


def parse_entries(items: list) -> Snapshot:
    sgv: list[Point] = []
    mbg: list[Point] = []
    for item in items:
        if not isinstance(item, dict):
            continue
        kind = str(item.get("type") or "")
        if kind == "mbg":
            value = _number(item.get("mbg"))
            target = mbg
            point_kind = "mbg"
        else:
            value = _number(item.get("sgv"))
            if value is None:
                continue
            target = sgv
            point_kind = "sgv"
        if value is None or not 20 <= value <= 600:
            continue
        ts = item.get("date")
        try:
            timestamp = int(ts)
        except (TypeError, ValueError):
            continue
        target.append(
            Point(
                ts=timestamp,
                mgdl=value,
                direction=_direction(item) if point_kind == "sgv" else None,
                device=item.get("device") if isinstance(item.get("device"), str) else None,
                kind=point_kind,
            )
        )
    return Snapshot(sgv=_dedupe(sgv), mbg=_dedupe(mbg))


def _dedupe(points: list[Point]) -> list[Point]:
    by_ts: dict[int, Point] = {}
    for point in points:
        by_ts[point.ts] = point
    return [by_ts[key] for key in sorted(by_ts)]


def _safe_text(text: str) -> str:
    return re.sub(r"token=[^&\s]+", "token=***", text)


def corrected_proxies() -> dict[str, str]:
    """Windows 会把本机 HTTP 代理登记成 https://，这里改回代理实际使用的协议。"""
    proxies = {key: value for key, value in urllib.request.getproxies().items() if value}
    https = proxies.get("https", "")
    if https.startswith("https://"):
        host = (urllib.parse.urlsplit(https).hostname or "").lower()
        if host in {"127.0.0.1", "localhost", "::1"}:
            proxies["https"] = "http://" + https[len("https://") :]
    return proxies


def open_url(request: urllib.request.Request, timeout: int, context: ssl.SSLContext):
    opener = urllib.request.build_opener(
        urllib.request.ProxyHandler(corrected_proxies()),
        urllib.request.HTTPSHandler(context=context),
    )
    return opener.open(request, timeout=timeout)


def _friendly_network_error(reason: object) -> str:
    text = _safe_text(str(reason))
    lowered = text.lower()
    if "timed out" in lowered or "timeout" in lowered:
        return "连接超时"
    if "certificate" in lowered or "ssl" in lowered or "证书" in text:
        return "证书校验失败，可在设置里勾选忽略证书"
    if "getaddrinfo" in lowered or "nodename" in lowered or "name resolution" in lowered:
        return "域名无法解析，请检查地址"
    if "refused" in lowered:
        return "连接被拒绝，请检查地址和端口"
    return f"无法连接：{text}"


class NightscoutClient:
    def __init__(self, base_url: str, secret: str = "", token: str = "", insecure_ssl: bool = False):
        self.base_url = normalize_base(base_url)
        self.secret = secret.strip()
        self.token = token.strip()
        self.insecure_ssl = insecure_ssl

    def fetch(self, since_ms: int) -> Snapshot:
        last_auth: AuthError | None = None
        for candidate in secret_candidates(self.secret):
            try:
                raw = self._get(since_ms, candidate)
            except AuthError as exc:
                last_auth = exc
                continue
            return parse_entries(raw)
        if last_auth:
            raise last_auth
        raise NightscoutError("认证失败")

    def _ssl_context(self) -> ssl.SSLContext:
        if self.insecure_ssl:
            return ssl._create_unverified_context()
        return ssl.create_default_context()

    def _get(self, since_ms: int, api_secret: str | None) -> list:
        params = {
            "count": "3000",
            "find[date][$gte]": str(int(since_ms)),
        }
        if self.token:
            params["token"] = self.token
        query = urllib.parse.urlencode(params)
        url = f"{self.base_url}/api/v1/entries.json?{query}"
        headers = {
            "Accept": "application/json",
            "User-Agent": "NightscoutFloat/1.0",
        }
        if api_secret:
            headers["api-secret"] = api_secret
        request = urllib.request.Request(url, headers=headers, method="GET")
        try:
            with open_url(request, timeout=12, context=self._ssl_context()) as response:
                body = response.read(5_000_000)
        except urllib.error.HTTPError as exc:
            if exc.code in (401, 403):
                if not self.secret and not self.token:
                    raise AuthError("这个站点需要填写 API Secret 或只读 Token") from exc
                raise AuthError("认证失败，请检查 API Secret 或只读 Token") from exc
            if exc.code == 404:
                raise NightscoutError("没有找到接口，请确认这是 Nightscout 站点地址") from exc
            raise NightscoutError(f"服务器返回 {exc.code}") from exc
        except urllib.error.URLError as exc:
            raise NightscoutError(_friendly_network_error(exc.reason)) from exc
        except TimeoutError as exc:
            raise NightscoutError("连接超时") from exc
        try:
            data = json.loads(body.decode("utf-8"))
        except (UnicodeError, json.JSONDecodeError) as exc:
            raise NightscoutError("服务器返回的数据无法解析") from exc
        if isinstance(data, dict):
            message = data.get("message") or data.get("error") or "返回格式异常"
            raise NightscoutError(str(message))
        if not isinstance(data, list):
            raise NightscoutError("返回格式异常")
        return data


def demo_raw(since_ms: int, now_ms: int | None = None) -> list[dict]:
    now = int(time.time() * 1000) if now_ms is None else now_ms
    step = 5 * 60 * 1000
    start = max(int(since_ms), now - 24 * 3600 * 1000)
    raw: list[dict] = []
    previous: float | None = None
    index = 0
    timestamp = start
    while timestamp <= now:
        mgdl = 128 + 36 * math.sin(index / 7.5) + 18 * math.sin(index / 2.2)
        mgdl = max(68, min(230, mgdl))
        direction = "Flat"
        if previous is not None:
            direction = direction_from_rate((mgdl - previous) / 5)
        raw.append(
            {
                "type": "sgv",
                "sgv": round(mgdl),
                "date": timestamp,
                "direction": direction,
                "device": "demo",
            }
        )
        previous = mgdl
        timestamp += step
        index += 1
    if raw:
        middle = raw[len(raw) // 2]
        raw.append(
            {
                "type": "mbg",
                "mbg": middle["sgv"] + 8,
                "date": middle["date"] + 60_000,
                "device": "demo-meter",
            }
        )
    return raw


class DemoSource:
    def fetch(self, since_ms: int) -> Snapshot:
        return parse_entries(demo_raw(since_ms))
