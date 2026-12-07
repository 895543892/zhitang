"""创建虚拟环境并安装依赖。

Windows 系统代理在注册表里没有协议名，Python 会把它写成 https://。
本地代理实际说的是 HTTP，这里在调用 pip 之前改回 http://。
"""

from __future__ import annotations

import os
import subprocess
import sys
import urllib.request
from pathlib import Path

ROOT = Path(__file__).resolve().parent
VENV_DIR = ROOT / ".venv"
VENV_PYTHON = VENV_DIR / "Scripts" / "python.exe"


def fix_proxy() -> None:
    proxies = urllib.request.getproxies()
    if not os.environ.get("HTTPS_PROXY") and not os.environ.get("https_proxy"):
        https = proxies.get("https", "")
        if https.startswith("https://"):
            os.environ["HTTPS_PROXY"] = "http://" + https[len("https://") :]
    if not os.environ.get("HTTP_PROXY") and not os.environ.get("http_proxy"):
        http = proxies.get("http", "")
        if http.startswith("https://"):
            os.environ["HTTP_PROXY"] = "http://" + http[len("https://") :]
        elif http.startswith("http://"):
            os.environ["HTTP_PROXY"] = http


def pyside_ready() -> bool:
    if not VENV_PYTHON.exists():
        return False
    result = subprocess.run(
        [str(VENV_PYTHON), "-c", "import PySide6"],
        capture_output=True,
        check=False,
    )
    return result.returncode == 0


def main() -> int:
    if pyside_ready():
        return 0
    if not VENV_PYTHON.exists():
        subprocess.check_call([sys.executable, "-m", "venv", str(VENV_DIR)])
    fix_proxy()
    try:
        subprocess.check_call(
            [
                sys.executable,
                "-m",
                "pip",
                "install",
                "-q",
                "-r",
                str(ROOT / "requirements.txt"),
                "--prefix",
                str(VENV_DIR),
            ]
        )
    except subprocess.CalledProcessError:
        print("依赖安装失败。请确认已安装 Python 3.10 或更高版本，并且当前网络可以访问 PyPI。")
        return 1
    if not pyside_ready():
        print("PySide6 已下载，但虚拟环境无法导入。请重新运行一次。")
        return 1
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
