"""连接设置。"""

from __future__ import annotations

import time

from PySide6.QtCore import Qt, QThread, Signal
from PySide6.QtWidgets import (
    QCheckBox,
    QComboBox,
    QDialog,
    QDialogButtonBox,
    QDoubleSpinBox,
    QFormLayout,
    QHBoxLayout,
    QLabel,
    QLineEdit,
    QMessageBox,
    QPushButton,
    QSlider,
    QVBoxLayout,
    QWidget,
)

from nightscout_float.client import NightscoutClient, NightscoutError
from nightscout_float.config import Config
from nightscout_float.units import ago_text, format_value, from_display, to_display, unit_label


class _ProbeThread(QThread):
    ok = Signal(str)
    fail = Signal(str)

    def __init__(self, client: NightscoutClient, unit: str):
        super().__init__()
        self._client = client
        self._unit = unit

    def run(self) -> None:
        try:
            since = int(time.time() * 1000) - 6 * 3600 * 1000
            snapshot = self._client.fetch(since)
        except NightscoutError as exc:
            self.fail.emit(str(exc))
            return
        except Exception as exc:  # noqa: BLE001
            self.fail.emit(f"连接失败：{exc}")
            return
        current = snapshot.sgv[-1] if snapshot.sgv else (snapshot.mbg[-1] if snapshot.mbg else None)
        if current is None:
            self.ok.emit("已连上，但最近 6 小时没有血糖记录")
            return
        shown = format_value(current.mgdl, self._unit)
        self.ok.emit(f"连接成功，最新 {shown} {unit_label(self._unit)}，{ago_text(current.ts)}")


class SettingsDialog(QDialog):
    def __init__(self, config: Config, on_opacity=None, on_scale=None, parent: QWidget | None = None):
        super().__init__(parent)
        self.setWindowTitle("Nightscout 设置")
        self.setWindowFlag(Qt.WindowType.WindowStaysOnTopHint, True)
        self.setModal(True)
        self.setMinimumWidth(460)
        self._config = config.clone()
        self._on_opacity = on_opacity
        self._on_scale = on_scale
        self._initial_opacity = config.opacity
        self._initial_scale = config.scale
        self._unit = config.unit
        self._probe: _ProbeThread | None = None

        self.url = QLineEdit(config.url)
        self.url.setPlaceholderText("https://你的站点.nightscout.com")

        self.secret = QLineEdit(config.secret())
        self.secret.setEchoMode(QLineEdit.EchoMode.Password)
        self.secret.setPlaceholderText("站点的 API Secret，没有可留空")
        self.token = QLineEdit(config.token())
        self.token.setEchoMode(QLineEdit.EchoMode.Password)
        self.token.setPlaceholderText("只读 Token，没有可留空")
        self.reveal = QCheckBox("显示密钥")
        self.reveal.toggled.connect(self._toggle_reveal)

        self.unit = QComboBox()
        self.unit.addItem("mmol/L", "mmol")
        self.unit.addItem("mg/dL", "mgdl")
        self.unit.setCurrentIndex(0 if config.unit == "mmol" else 1)
        self.unit.currentIndexChanged.connect(self._unit_changed)

        self.low = QDoubleSpinBox()
        self.high = QDoubleSpinBox()
        self._configure_spins(config.unit)
        self.low.setValue(config.low)
        self.high.setValue(config.high)

        self.hours = QComboBox()
        for hours in (3, 6, 12, 24):
            self.hours.addItem(f"最近 {hours} 小时", hours)
        self.hours.setCurrentIndex({3: 0, 6: 1, 12: 2, 24: 3}.get(config.hours, 1))

        self.interval = QComboBox()
        for seconds, label in ((30, "30 秒"), (60, "1 分钟"), (120, "2 分钟"), (300, "5 分钟")):
            self.interval.addItem(label, seconds)
        interval_index = {30: 0, 60: 1, 120: 2, 300: 3}.get(config.interval_sec, 1)
        self.interval.setCurrentIndex(interval_index)

        self.scale = QSlider(Qt.Orientation.Horizontal)
        self.scale.setRange(0, 16)
        self.scale.setSingleStep(1)
        self.scale.setPageStep(2)
        self.scale.setValue(round((config.scale - 80) / 5))
        self.scale_label = QLabel(self._scale_text(self.scale.value()))
        self.scale_label.setMinimumWidth(96)
        self.scale.valueChanged.connect(self._scale_changed)
        scale_row = QHBoxLayout()
        scale_row.addWidget(self.scale, 1)
        scale_row.addWidget(self.scale_label)

        transparency = round((1 - config.opacity) * 100)
        self.opacity = QSlider(Qt.Orientation.Horizontal)
        self.opacity.setRange(0, 65)
        self.opacity.setValue(transparency)
        self.opacity_label = QLabel(f"{transparency}%")
        self.opacity_label.setMinimumWidth(48)
        self.opacity.valueChanged.connect(self._opacity_changed)
        opacity_row = QHBoxLayout()
        opacity_row.addWidget(self.opacity, 1)
        opacity_row.addWidget(self.opacity_label)

        ghost_transparency = round((1 - config.ghost_opacity) * 100)
        self.ghost_opacity = QSlider(Qt.Orientation.Horizontal)
        self.ghost_opacity.setRange(30, 75)
        self.ghost_opacity.setValue(ghost_transparency)
        self.ghost_opacity_label = QLabel(f"{ghost_transparency}%")
        self.ghost_opacity_label.setMinimumWidth(48)
        self.ghost_opacity.valueChanged.connect(self._ghost_opacity_changed)
        ghost_row = QHBoxLayout()
        ghost_row.addWidget(self.ghost_opacity, 1)
        ghost_row.addWidget(self.ghost_opacity_label)

        self.ghost_auto = QCheckBox("全屏或打游戏时自动进入虚无查看（防误触）")
        self.ghost_auto.setChecked(config.ghost_auto)
        self.insecure = QCheckBox("忽略 HTTPS 证书错误（仅在你信任这个站点时使用）")
        self.insecure.setChecked(config.insecure_ssl)

        self.hint = QLabel(
            "密钥只保存在本机，并用 Windows 加密。API Secret 会先做 SHA1 再发给你的 Nightscout。"
            "虚无查看时窗口更淡，鼠标会穿透过去，不会把游戏切出去；从托盘可随时开关。"
        )
        self.hint.setWordWrap(True)
        self.hint.setObjectName("hint")

        self.disclaimer = QLabel("本窗口只展示 Nightscout 上已有的血糖数据，不能替代血糖仪、CGM 接收器或医生建议。")
        self.disclaimer.setWordWrap(True)
        self.disclaimer.setObjectName("hint")

        form = QFormLayout()
        form.setSpacing(10)
        form.addRow("站点地址", self.url)
        form.addRow("API Secret", self.secret)
        form.addRow("只读 Token", self.token)
        form.addRow("", self.reveal)
        form.addRow("单位", self.unit)
        form.addRow("偏低低于", self.low)
        form.addRow("偏高高于", self.high)
        form.addRow("曲线范围", self.hours)
        form.addRow("刷新间隔", self.interval)
        form.addRow("窗口大小", scale_row)
        form.addRow("平时透明度", opacity_row)
        form.addRow("虚无透明度", ghost_row)

        self.test_button = QPushButton("测试连接")
        self.test_button.clicked.connect(self._test)
        buttons = QDialogButtonBox(QDialogButtonBox.StandardButton.Save | QDialogButtonBox.StandardButton.Cancel)
        buttons.button(QDialogButtonBox.StandardButton.Save).setObjectName("primary")
        buttons.button(QDialogButtonBox.StandardButton.Save).setText("保存")
        buttons.button(QDialogButtonBox.StandardButton.Cancel).setText("取消")
        buttons.accepted.connect(self._accept)
        buttons.rejected.connect(self.reject)
        row = QHBoxLayout()
        row.addWidget(self.test_button)
        row.addStretch(1)
        row.addWidget(buttons)

        layout = QVBoxLayout(self)
        layout.setContentsMargins(18, 18, 18, 16)
        layout.setSpacing(12)
        layout.addLayout(form)
        layout.addWidget(self.ghost_auto)
        layout.addWidget(self.insecure)
        layout.addWidget(self.hint)
        layout.addWidget(self.disclaimer)
        layout.addLayout(row)

    def _toggle_reveal(self, checked: bool) -> None:
        mode = QLineEdit.EchoMode.Normal if checked else QLineEdit.EchoMode.Password
        self.secret.setEchoMode(mode)
        self.token.setEchoMode(mode)

    def _configure_spins(self, unit: str) -> None:
        if unit == "mmol":
            for spin in (self.low, self.high):
                spin.setDecimals(1)
                spin.setRange(1.5, 30.0)
                spin.setSingleStep(0.1)
                spin.setSuffix(" mmol/L")
        else:
            for spin in (self.low, self.high):
                spin.setDecimals(0)
                spin.setRange(40, 400)
                spin.setSingleStep(1)
                spin.setSuffix(" mg/dL")

    def _unit_changed(self) -> None:
        new_unit = self.unit.currentData()
        if new_unit == self._unit:
            return
        low_mg = from_display(self.low.value(), self._unit)
        high_mg = from_display(self.high.value(), self._unit)
        self._configure_spins(new_unit)
        self.low.setValue(to_display(low_mg, new_unit))
        self.high.setValue(to_display(high_mg, new_unit))
        self._unit = new_unit

    def _scale_percent(self, index: int) -> int:
        return 80 + index * 5

    def _scale_text(self, index: int) -> str:
        percent = self._scale_percent(index)
        if percent == 100:
            return "100% 标准"
        return f"{percent}%"

    def _scale_changed(self, index: int) -> None:
        self.scale_label.setText(self._scale_text(index))
        if self._on_scale:
            self._on_scale(self._scale_percent(index))

    def _opacity_changed(self, value: int) -> None:
        self.opacity_label.setText(f"{value}%")
        if self._on_opacity:
            self._on_opacity(1 - value / 100)

    def _ghost_opacity_changed(self, value: int) -> None:
        self.ghost_opacity_label.setText(f"{value}%")

    def _client_from_form(self) -> NightscoutClient:
        return NightscoutClient(
            base_url=self.url.text(),
            secret=self.secret.text(),
            token=self.token.text(),
            insecure_ssl=self.insecure.isChecked(),
        )

    def _test(self) -> None:
        if self._probe and self._probe.isRunning():
            return
        try:
            client = self._client_from_form()
        except NightscoutError as exc:
            self.hint.setText(str(exc))
            return
        self.test_button.setEnabled(False)
        self.hint.setText("正在连接…")
        self._probe = _ProbeThread(client, self.unit.currentData())
        self._probe.ok.connect(self._probe_ok)
        self._probe.fail.connect(self._probe_fail)
        self._probe.finished.connect(lambda: self.test_button.setEnabled(True))
        self._probe.start()

    def _probe_ok(self, message: str) -> None:
        self.hint.setText(message)

    def _probe_fail(self, message: str) -> None:
        self.hint.setText(message)

    def _accept(self) -> None:
        if self.low.value() >= self.high.value():
            QMessageBox.warning(self, "阈值不对", "偏低阈值要小于偏高阈值。")
            return
        try:
            client = self._client_from_form()
        except NightscoutError as exc:
            QMessageBox.warning(self, "地址不对", str(exc))
            return
        self._config.url = client.base_url
        self._config.set_secret(self.secret.text())
        self._config.set_token(self.token.text())
        self._config.unit = self.unit.currentData()
        self._config.low = float(self.low.value())
        self._config.high = float(self.high.value())
        self._config.hours = int(self.hours.currentData())
        self._config.interval_sec = int(self.interval.currentData())
        self._config.opacity = 1 - self.opacity.value() / 100
        self._config.scale = self._scale_percent(self.scale.value())
        self._config.ghost_auto = self.ghost_auto.isChecked()
        self._config.ghost_opacity = 1 - self.ghost_opacity.value() / 100
        self._config.insecure_ssl = self.insecure.isChecked()
        self.url.setText(client.base_url)
        self.accept()

    def result_config(self) -> Config:
        return self._config

    def reject(self) -> None:  # noqa: N802
        if self._on_opacity:
            self._on_opacity(self._initial_opacity)
        if self._on_scale:
            self._on_scale(self._initial_scale)
        super().reject()
