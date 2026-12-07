import hashlib
import io
import json
import os
import tempfile
import unittest
import urllib.error
from unittest.mock import patch

from nightscout_float.client import (
    NightscoutClient,
    NightscoutError,
    corrected_proxies,
    demo_raw,
    normalize_base,
    parse_entries,
    secret_candidates,
)
from nightscout_float.config import default_config, load_config, protect_text, unprotect_text
from nightscout_float.units import (
    direction_from_rate,
    format_delta,
    format_value,
    level_name,
)


class UnitTests(unittest.TestCase):
    def test_mmol_format(self):
        self.assertEqual(format_value(180, "mmol"), "10.0")
        self.assertEqual(format_value(70, "mgdl"), "70")
        self.assertEqual(format_delta(-18.0, "mmol"), "-1.0")
        # 旧系数 18.0182 会显示 7.0 / 8.0；改成 ÷18 后跟上传端一致。
        self.assertEqual(format_value(127, "mmol"), "7.1")
        self.assertEqual(format_value(145, "mmol"), "8.1")
        self.assertEqual(format_value(100, "mmol"), "5.6")
        self.assertEqual(format_value(109, "mmol"), "6.1")
        self.assertEqual(format_delta(10, "mgdl"), "+10")

    def test_level_and_direction(self):
        self.assertEqual(level_name(50, 70, 180), "urgent_low")
        self.assertEqual(level_name(65, 70, 180), "low")
        self.assertEqual(level_name(100, 70, 180), "in_range")
        self.assertEqual(level_name(200, 70, 180), "high")
        self.assertEqual(level_name(260, 70, 180), "very_high")
        self.assertEqual(direction_from_rate(0.2), "Flat")
        self.assertEqual(direction_from_rate(3.2), "DoubleUp")
        self.assertEqual(direction_from_rate(-2.2), "SingleDown")


class ClientTests(unittest.TestCase):
    def test_normalize_base(self):
        self.assertEqual(
            normalize_base("https://abc.example.com/nightscout/api/v1/entries.json"),
            "https://abc.example.com/nightscout",
        )
        self.assertEqual(normalize_base("abc.example.com"), "https://abc.example.com")
        with self.assertRaises(NightscoutError):
            normalize_base("   ")

    def test_loopback_proxy_uses_http(self):
        with patch("urllib.request.getproxies", return_value={"https": "https://127.0.0.1:7897", "http": "http://127.0.0.1:7897"}):
            proxies = corrected_proxies()
        self.assertEqual(proxies["https"], "http://127.0.0.1:7897")

    def test_secret_candidates(self):
        digest = hashlib.sha1(b"my-secret").hexdigest()
        self.assertEqual(secret_candidates("my-secret"), [digest])
        already = "a" * 40
        self.assertEqual(secret_candidates(already)[0], already)
        self.assertEqual(len(secret_candidates(already)), 2)
        self.assertEqual(secret_candidates(""), [None])

    def test_parse_entries(self):
        snapshot = parse_entries(
            [
                {"type": "sgv", "sgv": 142, "date": 2000, "trend": 4, "device": "x"},
                {"type": "sgv", "sgv": 0, "date": 1500},
                {"type": "mbg", "mbg": 130, "date": 1800, "device": "meter"},
                {"type": "cal", "date": 1700},
                {"sgv": "150", "date": "1000", "direction": "SingleUp"},
            ]
        )
        self.assertEqual([point.mgdl for point in snapshot.sgv], [150, 142])
        self.assertEqual(snapshot.sgv[0].direction, "SingleUp")
        self.assertEqual(snapshot.sgv[1].direction, "Flat")
        self.assertEqual(snapshot.mbg[0].mgdl, 130)

    def test_fetch_retries_hashed_secret(self):
        body = json.dumps([{"type": "sgv", "sgv": 101, "date": 5_000, "direction": "Flat"}]).encode()
        calls = {"n": 0}

        class Response:
            def read(self, _limit):
                return body

            def __enter__(self):
                return self

            def __exit__(self, *args):
                return False

        def fake_open(request, timeout=None, context=None):
            calls["n"] += 1
            if calls["n"] == 1:
                raise urllib.error.HTTPError(request.full_url, 401, "no", {}, io.BytesIO(b""))
            self.assertIn("api/v1/entries.json", request.full_url)
            self.assertIn("token=abc", request.full_url)
            self.assertNotIn("token=abcxyz", request.full_url)
            return Response()

        hashed = "ab" * 20
        client = NightscoutClient("https://cgm.example.com", secret=hashed, token="abc")
        with patch("nightscout_float.client.open_url", side_effect=fake_open):
            snapshot = client.fetch(0)
        self.assertEqual(calls["n"], 2)
        self.assertEqual(snapshot.sgv[0].mgdl, 101)

    def test_auth_error_without_secret(self):
        def fake_open(request, timeout=None, context=None):
            raise urllib.error.HTTPError(request.full_url, 401, "no", {}, io.BytesIO(b""))

        client = NightscoutClient("http://127.0.0.1:1337")
        with patch("nightscout_float.client.open_url", side_effect=fake_open):
            with self.assertRaises(NightscoutError) as caught:
                client.fetch(0)
        self.assertIn("Token", str(caught.exception))

    def test_demo_has_curve(self):
        raw = demo_raw(0, now_ms=1_700_000_000_000)
        snapshot = parse_entries(raw)
        self.assertGreater(len(snapshot.sgv), 10)
        self.assertEqual(snapshot.sgv[-1].ts, max(point.ts for point in snapshot.sgv))
        self.assertTrue(snapshot.mbg)


class ConfigTests(unittest.TestCase):
    def test_dpapi_roundtrip(self):
        token = protect_text("夜巡密钥")
        self.assertNotIn("夜巡", token)
        self.assertEqual(unprotect_text(token), "夜巡密钥")
        self.assertEqual(protect_text(""), "")

    def test_builtin_defaults(self):
        config = default_config()
        self.assertEqual(config.url, "")
        self.assertEqual(config.secret(), "")

    def test_save_and_load(self):
        with tempfile.TemporaryDirectory() as directory:
            with patch.dict(os.environ, {"APPDATA": directory}):
                config = load_config()
                config.url = "https://cgm.example.com"
                config.set_secret("my-secret")
                config.unit = "mgdl"
                config.low = 70
                config.high = 180
                config.hours = 12
                config.scale = 140
                config.opacity = 0.5
                config.ghost_auto = False
                config.ghost_opacity = 0.35
                config.save()
                loaded = load_config()
        self.assertEqual(loaded.url, "https://cgm.example.com")
        self.assertEqual(loaded.secret(), "my-secret")
        self.assertEqual(loaded.unit, "mgdl")
        self.assertEqual(loaded.hours, 12)
        self.assertEqual(loaded.scale, 140)
        self.assertEqual(loaded.opacity, 0.5)
        self.assertFalse(loaded.ghost_auto)
        self.assertEqual(loaded.ghost_opacity, 0.35)


if __name__ == "__main__":
    unittest.main()
