#!/usr/bin/env python3
"""Check the install/update identity that in-app updates depend on.

Always:
  - default applicationId is com.zkcarl.zhitang
  - APK filenames start with 知糖-
  - versionCode does not go backwards from the last published code
  - a changed versionName must raise versionCode

Optional --apk-dir inspects built APK names, and aapt badging when available.
"""
from __future__ import annotations

import argparse
import os
import re
import subprocess
import sys
import zipfile
from pathlib import Path
from shutil import which

ROOT = Path(__file__).resolve().parents[2]
GRADLE = ROOT / 'Common' / 'build.gradle'
LAST_PUBLISHED_NAME = '1.0'
LAST_PUBLISHED_CODE = 1033
APP_ID = 'com.zkcarl.zhitang'
APK_PREFIX = '知糖-'


def gradle_text() -> str:
    return GRADLE.read_text(encoding='utf-8')


def version() -> tuple[str, int]:
    source = gradle_text()
    name = re.search(r"^\s*appVersionName\s*=\s*'([^']+)'", source, re.M)[1]
    code = int(re.search(r'^\s*appVersionCode\s*=\s*(\d+)', source, re.M)[1])
    return name, code


def check_source() -> None:
    source = gradle_text()
    if f'"{APP_ID}"' not in source and f"'{APP_ID}'" not in source:
        raise ValueError(f'applicationId must default to {APP_ID}')
    if 'applicationId = project.hasProperty(\'legacyPackage\') ? "tk.glucodata.ng" : "com.zkcarl.zhitang"' not in source:
        raise ValueError('default applicationId line changed; keep com.zkcarl.zhitang unless -PlegacyPackage')
    if 'outputFileName.set("知糖-${appVersionName}${suffix}.apk")' not in source:
        raise ValueError('APK outputFileName must start with 知糖-')
    name, code = version()
    if code < LAST_PUBLISHED_CODE:
        raise ValueError(f'versionCode {code} is below last published {LAST_PUBLISHED_CODE}')
    if name != LAST_PUBLISHED_NAME and code <= LAST_PUBLISHED_CODE:
        raise ValueError(
            f'versionName {name} changed from {LAST_PUBLISHED_NAME}, so versionCode must exceed {LAST_PUBLISHED_CODE}'
        )


def find_aapt() -> str | None:
    found = which('aapt')
    if found:
        return found
    sdk = os.environ.get('ANDROID_HOME') or os.environ.get('ANDROID_SDK_ROOT')
    if not sdk:
        return None
    build_tools = Path(sdk) / 'build-tools'
    if not build_tools.is_dir():
        return None
    candidates = sorted(build_tools.glob('*/aapt'), reverse=True) + sorted(build_tools.glob('*/aapt.exe'), reverse=True)
    return str(candidates[0]) if candidates else None


def apk_package_and_code(apk: Path) -> tuple[str | None, int | None]:
    aapt = find_aapt()
    if aapt:
        try:
            out = subprocess.check_output([aapt, 'dump', 'badging', str(apk)], text=True, stderr=subprocess.STDOUT)
            pkg = re.search(r"package: name='([^']+)'", out)
            code = re.search(r"versionCode='(\d+)'", out)
            return (pkg.group(1) if pkg else None, int(code.group(1)) if code else None)
        except (subprocess.CalledProcessError, FileNotFoundError, OSError):
            pass
    # Fallback: AndroidManifest.xml in the APK is binary XML; only names can be checked here.
    with zipfile.ZipFile(apk) as zf:
        if 'AndroidManifest.xml' not in zf.namelist():
            raise ValueError(f'{apk.name} has no AndroidManifest.xml')
    return None, None


def check_apks(apk_dir: Path) -> None:
    apks = sorted(p for p in apk_dir.rglob('*.apk') if p.is_file())
    if not apks:
        raise ValueError(f'no APKs under {apk_dir}')
    name, code = version()
    for apk in apks:
        if not apk.name.startswith(APK_PREFIX):
            raise ValueError(f'{apk.name} must start with {APK_PREFIX}')
        if name not in apk.name:
            raise ValueError(f'{apk.name} does not contain versionName {name}')
        package, apk_code = apk_package_and_code(apk)
        if package and package not in {APP_ID, f'{APP_ID}.debug', f'{APP_ID}.dub', f'{APP_ID}.dub2',
                                       'tk.glucodata.ng', 'tk.glucodata.ng.debug'}:
            raise ValueError(f'{apk.name} applicationId {package} is not the install identity')
        if apk_code is not None and apk_code not in {code, code + 1_000_000}:
            raise ValueError(f'{apk.name} versionCode {apk_code} does not match gradle {code}')


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument('--apk-dir', type=Path)
    args = parser.parse_args()
    check_source()
    if args.apk_dir:
        check_apks(args.apk_dir)
    name, code = version()
    print(f'Release contract passed: {APK_PREFIX}{name}.apk, applicationId {APP_ID}, versionCode {code}')


if __name__ == '__main__':
    try:
        main()
    except (ValueError, OSError) as error:
        sys.exit(f'Release contract failed: {error}')
