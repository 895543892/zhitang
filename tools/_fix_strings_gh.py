# -*- coding: utf-8 -*-
from pathlib import Path
import re

EN_INSERT = """    <string name="sensor_expiry_soon_banner">%1$s expires in about %2$d day(s). Plan a replacement — this stays on the Sensors tab only.</string>
    <string name="calibration_overdue_hint">No fingerstick calibration in %1$d days. A fresh reading helps keep the curve accurate.</string>
    <string name="calibration_overdue_none_hint">Journal fingersticks are used for calibration — add one when you can.</string>
    <string name="share_glucose_status">Share current reading</string>
    <string name="share_glucose_status_disclaimer">Zhitang · for reference only, not for dosing decisions</string>
    <string name="journal_search_hint">Search notes or food</string>
    <string name="journal_empty_filtered">Nothing matches this filter</string>
    <string name="wizard_steps_remaining">Step %1$d of %2$d</string>
    <string name="paper_empty_action">Get started</string>
</resources>
"""

ZH_INSERT = """    <string name="sensor_expiry_soon_banner">%1$s 大约还有 %2$d 天到期。提前准备替换——这条只出现在传感器页。</string>
    <string name="calibration_overdue_hint">已有 %1$d 天没有指尖校准。补一次有助于曲线更准。</string>
    <string name="calibration_overdue_none_hint">已用日志指尖做校准——有空时补一笔。</string>
    <string name="share_glucose_status">分享当前读数</string>
    <string name="share_glucose_status_disclaimer">知糖 · 仅供参考，不能作为给药依据</string>
    <string name="journal_search_hint">搜索备注或食物</string>
    <string name="journal_empty_filtered">没有符合筛选的记录</string>
    <string name="wizard_steps_remaining">第 %1$d 步，共 %2$d 步</string>
    <string name="paper_empty_action">开始</string>
</resources>
"""

KEYS = [
    "sensor_expiry_soon_banner",
    "calibration_overdue_hint",
    "calibration_overdue_none_hint",
    "share_glucose_status",
    "share_glucose_status_disclaimer",
    "journal_search_hint",
    "journal_empty_filtered",
    "wizard_steps_remaining",
    "paper_empty_action",
]


def fix(path: Path, insert: str) -> None:
    text = path.read_text(encoding="utf-8", errors="replace")
    idx = text.find("</resources>")
    if idx < 0:
        raise SystemExit(f"no resources close in {path}")
    head = text[:idx]
    for key in KEYS:
        head = re.sub(rf'\s*<string name="{key}">.*?</string>', "", head, flags=re.S)
    path.write_text(head.rstrip() + "\n" + insert, encoding="utf-8")
    print("fixed", path)


root = Path(__file__).resolve().parents[1]
fix(root / "Common/src/main/res/values/strings.xml", EN_INSERT)
fix(root / "Common/src/main/res/values-zh/strings.xml", ZH_INSERT)
