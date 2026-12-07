"""始终置顶的血糖悬浮窗。"""

from __future__ import annotations

import time

from PySide6.QtCore import QEvent, QObject, QPoint, Qt, QThread, QTimer, Signal
from PySide6.QtGui import QAction, QColor, QFont, QIcon, QPainter, QPixmap, QShortcut, QKeySequence
from PySide6.QtWidgets import (
    QApplication,
    QGraphicsDropShadowEffect,
    QHBoxLayout,
    QLabel,
    QMenu,
    QPushButton,
    QSizePolicy,
    QSystemTrayIcon,
    QVBoxLayout,
    QWidget,
)

from nightscout_float.chart import ChartPoint, GlucoseChart
from nightscout_float.client import DemoSource, NightscoutClient, NightscoutError, Snapshot
from nightscout_float.config import Config, cache_path, load_config
from nightscout_float.settings import SettingsDialog
from nightscout_float import winutil
from nightscout_float.units import (
    LEVEL_COLOR,
    ago_text,
    arrow_for,
    format_delta,
    format_value,
    from_display,
    is_stale,
    level_name,
    text_for,
    to_display,
    unit_label,
)


class FetchThread(QThread):
    ok = Signal(object)
    fail = Signal(str)

    def __init__(self, source, since_ms: int):
        super().__init__()
        self._source = source
        self._since_ms = since_ms

    def run(self) -> None:
        try:
            self.ok.emit(self._source.fetch(self._since_ms))
        except NightscoutError as exc:
            self.fail.emit(str(exc))
        except Exception as exc:  # noqa: BLE001
            self.fail.emit(f"刷新失败：{exc}")


def load_cache() -> Snapshot | None:
    path = cache_path()
    if not path.exists():
        return None
    try:
        import json

        data = json.loads(path.read_text(encoding="utf-8"))
        if not isinstance(data, dict):
            return None
        return Snapshot.from_json(data)
    except (OSError, ValueError):
        return None


def save_cache(snapshot: Snapshot) -> None:
    import json

    path = cache_path()
    temporary = path.with_suffix(".json.tmp")
    temporary.write_text(json.dumps(snapshot.to_json(), ensure_ascii=False), encoding="utf-8")
    temporary.replace(path)


def make_tray_icon(color: QColor, text: str) -> QIcon:
    pixmap = QPixmap(64, 64)
    pixmap.fill(Qt.GlobalColor.transparent)
    painter = QPainter(pixmap)
    painter.setRenderHint(QPainter.RenderHint.Antialiasing)
    painter.setBrush(color)
    painter.setPen(Qt.PenStyle.NoPen)
    painter.drawRoundedRect(2, 2, 60, 60, 16, 16)
    painter.setPen(Qt.GlobalColor.white)
    font = QFont("Segoe UI")
    font.setBold(True)
    font.setPixelSize(20 if len(text) <= 3 else 15)
    painter.setFont(font)
    painter.drawText(pixmap.rect(), Qt.AlignmentFlag.AlignCenter, text)
    painter.end()
    return QIcon(pixmap)


class FloatWindow(QWidget):
    def __init__(self, demo: bool = False, autostart: bool = True):
        super().__init__()
        self.demo = demo
        self.cfg = load_config()
        self.snapshot: Snapshot | None = None
        self._gen = 0
        self._thread: FetchThread | None = None
        self._press_pos: QPoint | None = None
        self._press_origin = QPoint()
        self._dragging = False
        self._told_tray = False
        self._quit = False
        self._error = ""
        self._current_copy = ""
        self._accent = LEVEL_COLOR["empty"]
        self._subtitle_warn = False
        self._ghost_active = False
        self._ghost_forced: bool | None = None
        self._ghost_hold = False

        self._tray_ok = QSystemTrayIcon.isSystemTrayAvailable()
        flags = Qt.WindowType.FramelessWindowHint
        if self._tray_ok:
            flags |= Qt.WindowType.Tool
        if self.cfg.always_on_top:
            flags |= Qt.WindowType.WindowStaysOnTopHint
        self.setWindowFlags(flags)
        self.setAttribute(Qt.WA_TranslucentBackground, True)
        self.setWindowTitle("血糖悬浮窗")
        self.setWindowOpacity(self.cfg.opacity)

        self.card = QWidget()
        self.card.setObjectName("card")
        self.value_label = QLabel("—")
        self.value_label.setObjectName("value")
        self.unit_label = QLabel(unit_label(self.cfg.unit))
        self.unit_label.setObjectName("unit")
        self.arrow_label = QLabel("")
        self.arrow_label.setObjectName("arrow")
        self.delta_label = QLabel("")
        self.delta_label.setObjectName("delta")
        self.subtitle = QLabel("正在读取…")
        self.subtitle.setObjectName("subtitle")
        self.footer = QLabel("")
        self.footer.setObjectName("footer")
        self.chart = GlucoseChart()
        self.chart.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Expanding)

        self.btn_refresh = self._icon_button("↻", "立即刷新", self.refresh)
        self.btn_mode = self._icon_button("▾", "收起曲线", self.toggle_compact)
        self.btn_settings = self._icon_button("⚙", "设置", self.open_settings)
        self.btn_close = self._icon_button("×", "隐藏到托盘" if self._tray_ok else "退出", self.hide_to_tray)
        self._buttons = (self.btn_refresh, self.btn_mode, self.btn_settings, self.btn_close)

        row = QHBoxLayout()
        row.setSpacing(6)
        row.addWidget(self.value_label, 0, Qt.AlignmentFlag.AlignBottom)
        row.addWidget(self.unit_label, 0, Qt.AlignmentFlag.AlignBottom)
        row.addWidget(self.arrow_label, 0, Qt.AlignmentFlag.AlignBottom)
        row.addWidget(self.delta_label, 0, Qt.AlignmentFlag.AlignBottom)
        row.addStretch(1)

        buttons = QHBoxLayout()
        buttons.setSpacing(0)
        buttons.setAlignment(Qt.AlignmentFlag.AlignTop)
        for button in self._buttons:
            buttons.addWidget(button)

        header = QHBoxLayout()
        header.setSpacing(4)
        header.addLayout(row, 1)
        header.addLayout(buttons, 0)

        card_layout = QVBoxLayout(self.card)
        self._card_layout = card_layout
        card_layout.setContentsMargins(14, 10, 8, 10)
        card_layout.setSpacing(4)
        card_layout.addLayout(header)
        card_layout.addWidget(self.subtitle)
        card_layout.addWidget(self.chart, 1)
        card_layout.addWidget(self.footer)

        shadow = QGraphicsDropShadowEffect(self.card)
        shadow.setBlurRadius(28)
        shadow.setOffset(0, 8)
        shadow.setColor(QColor(0, 0, 0, 150))
        self.card.setGraphicsEffect(shadow)

        outer = QVBoxLayout(self)
        outer.setContentsMargins(16, 14, 16, 16)
        outer.addWidget(self.card)

        self.setStyleSheet("FloatWindow { background: transparent; }")
        self._apply_chrome(LEVEL_COLOR["empty"])

        self.setContextMenuPolicy(Qt.ContextMenuPolicy.CustomContextMenu)
        self.customContextMenuRequested.connect(self._popup_menu)
        QShortcut(QKeySequence("F5"), self, self.refresh)
        QShortcut(QKeySequence("Esc"), self, self.hide_to_tray)
        QShortcut(QKeySequence("Ctrl+,"), self, self.open_settings)

        self.tray = QSystemTrayIcon(self)
        self.tray.setIcon(make_tray_icon(QColor(LEVEL_COLOR["empty"]), "·"))
        self.tray.setToolTip("血糖悬浮窗")
        tray_menu = QMenu()
        tray_menu.addAction("显示窗口", self._show_front)
        tray_menu.addAction("立即刷新", self.refresh)
        tray_menu.addAction("设置", self.open_settings)
        self.act_top = QAction("置顶显示", self)
        self.act_top.setCheckable(True)
        self.act_top.blockSignals(True)
        self.act_top.setChecked(self.cfg.always_on_top)
        self.act_top.blockSignals(False)
        self.act_top.toggled.connect(self.set_on_top)
        tray_menu.addAction(self.act_top)
        self.act_ghost = QAction("虚无查看（防误触）", self)
        self.act_ghost.setCheckable(True)
        self.act_ghost.toggled.connect(self.set_ghost_forced)
        tray_menu.addAction(self.act_ghost)
        tray_menu.addAction("恢复自动切换虚无查看", self.clear_ghost_forced)
        tray_menu.addSeparator()
        tray_menu.addAction("退出", self.quit_app)
        self.tray.setContextMenu(tray_menu)
        self.tray.activated.connect(self._tray_activated)
        if self._tray_ok:
            self.tray.show()

        app = QApplication.instance()
        if app is not None:
            app.installEventFilter(self)

        if not self.demo and self.cfg.url:
            self.snapshot = load_cache()
        self.apply_mode()
        self._place()
        self.update_view()

        self.timer = QTimer(self)
        self.timer.timeout.connect(self.refresh)
        self.ghost_timer = QTimer(self)
        self.ghost_timer.setInterval(900)
        self.ghost_timer.timeout.connect(self._poll_ghost)
        if autostart:
            self.timer.start(self.cfg.interval_sec * 1000)
            self.ghost_timer.start()
            QTimer.singleShot(0, self.refresh)
            QTimer.singleShot(200, self._poll_ghost)
            if not self.demo and not self.cfg.url:
                QTimer.singleShot(350, self.open_settings)

    def _px(self, value: float) -> int:
        return max(1, round(value * self.cfg.scale / 100))

    def _icon_button(self, text: str, tip: str, slot) -> QPushButton:
        button = QPushButton(text)
        button.setToolTip(tip)
        button.setFixedSize(26, 26)
        button.setCursor(Qt.CursorShape.PointingHandCursor)
        button.setFont(QFont("Segoe UI Symbol", 11))
        button.clicked.connect(slot)
        return button

    def _apply_chrome(self, accent: str) -> None:
        self._accent = accent
        radius = self._px(18)
        value = self._px(34)
        unit = self._px(12)
        arrow = self._px(20)
        delta = self._px(14)
        subtitle = self._px(12)
        footer = self._px(11)
        button = self._px(14)
        self.card.setStyleSheet(
            f"""
            #card {{
                background: rgba(16, 16, 22, 236);
                border-radius: {radius}px;
                border: 1px solid rgba(255, 255, 255, 0.08);
                border-left: {max(4, self._px(5))}px solid {accent};
            }}
            #card QLabel {{ background: transparent; }}
            #card QPushButton {{
                background: transparent;
                color: rgba(255, 255, 255, 0.72);
                border: none;
                border-radius: {self._px(8)}px;
                font-size: {button}px;
                padding: 0;
            }}
            #card QPushButton:hover {{
                background: rgba(255, 255, 255, 0.10);
                color: white;
            }}
            #value {{
                color: {accent};
                font-family: "Segoe UI";
                font-size: {value}px;
                font-weight: 700;
                padding: 0;
            }}
            #unit {{
                color: rgba(255, 255, 255, 0.55);
                font-size: {unit}px;
                padding-bottom: {self._px(6)}px;
            }}
            #arrow {{
                color: {accent};
                font-family: "Segoe UI Symbol";
                font-size: {arrow}px;
                font-weight: 700;
                padding-bottom: {self._px(4)}px;
            }}
            #delta {{
                color: rgba(255, 255, 255, 0.82);
                font-family: "Segoe UI";
                font-size: {delta}px;
                padding-bottom: {self._px(6)}px;
            }}
            #subtitle {{ color: rgba(255, 255, 255, 0.62); font-size: {subtitle}px; }}
            #footer {{ color: rgba(255, 255, 255, 0.46); font-size: {footer}px; }}
            """
        )

    def apply_mode(self) -> None:
        compact = self.cfg.compact
        self.chart.setVisible(not compact)
        self.footer.setVisible(not compact)
        self.chart.set_scale(self.cfg.scale / 100)
        self.btn_mode.setText("▴" if compact else "▾")
        self.btn_mode.setToolTip("展开曲线" if compact else "收起曲线")
        chart_height = 0 if compact else self._px(172)
        self.chart.setMinimumHeight(chart_height)
        self.chart.setMaximumHeight(chart_height)
        side = self._px(26)
        for button in self._buttons:
            button.setFixedSize(side, side)
        self._apply_chrome(self._accent)
        self._style_subtitle()
        self._card_layout.setContentsMargins(self._px(14), self._px(10), self._px(8), self._px(10))
        self._card_layout.setSpacing(self._px(4))
        margin = max(16, self._px(16))
        self.layout().setContentsMargins(margin, max(14, self._px(14)), margin, margin)
        self.setMinimumSize(0, 0)
        self.setMaximumSize(16777215, 16777215)
        row_height = max(self.value_label.sizeHint().height(), side)
        subtitle_height = max(self.subtitle.sizeHint().height(), self._px(16))
        footer_height = 0 if compact else max(self.footer.sizeHint().height(), self._px(18))
        card_margins = self._card_layout.contentsMargins()
        gap = self._card_layout.spacing()
        sections = 2 if compact else 4
        card_height = (
            card_margins.top()
            + card_margins.bottom()
            + row_height
            + subtitle_height
            + chart_height
            + footer_height
            + gap * (sections - 1)
        )
        outer = self.layout().contentsMargins()
        self.setFixedSize(self._px(392), card_height + outer.top() + outer.bottom())

    def _place(self) -> None:
        if self.cfg.x is not None and self.cfg.y is not None:
            self.move(self.cfg.x, self.cfg.y)
        else:
            screen = QApplication.primaryScreen()
            if screen is not None:
                area = screen.availableGeometry()
                self.move(area.right() - self.width() - 24, area.top() + 24)
        self._ensure_visible()

    def _ensure_visible(self) -> None:
        screen = QApplication.primaryScreen()
        if screen is None:
            return
        area = screen.availableGeometry()
        center = self.frameGeometry().center()
        for candidate in QApplication.screens():
            if candidate.availableGeometry().contains(center):
                area = candidate.availableGeometry()
                break
        x = min(max(self.x(), area.left()), area.right() - self.width() + 1)
        y = min(max(self.y(), area.top()), area.bottom() - self.height() + 1)
        self.move(x, y)

    def _save_position(self) -> None:
        self.cfg.x = self.x()
        self.cfg.y = self.y()
        self.cfg.save()

    def eventFilter(self, obj, event) -> bool:  # noqa: N802
        if not isinstance(obj, QWidget) or obj.window() is not self:
            return False
        kind = event.type()
        watched = (
            QEvent.Type.MouseButtonPress,
            QEvent.Type.MouseButtonRelease,
            QEvent.Type.MouseMove,
            QEvent.Type.MouseButtonDblClick,
        )
        if kind not in watched:
            return False
        if self._under_button(obj):
            return False
        if kind == QEvent.Type.MouseButtonDblClick and event.button() == Qt.MouseButton.LeftButton:
            self.toggle_compact()
            return True
        if kind == QEvent.Type.MouseButtonPress and event.button() == Qt.MouseButton.LeftButton:
            self._press_pos = event.globalPosition().toPoint()
            self._press_origin = self.pos()
            self._dragging = False
            return False
        if kind == QEvent.Type.MouseMove and self._press_pos is not None:
            if not (event.buttons() & Qt.MouseButton.LeftButton):
                return False
            delta = event.globalPosition().toPoint() - self._press_pos
            if abs(delta.x()) + abs(delta.y()) <= 4:
                return False
            self._dragging = True
            self.move(self._press_origin + delta)
            self.setCursor(Qt.CursorShape.ClosedHandCursor)
            return True
        if kind == QEvent.Type.MouseButtonRelease and event.button() == Qt.MouseButton.LeftButton:
            if self._dragging:
                self._save_position()
            self._press_pos = None
            self._dragging = False
            self.unsetCursor()
            return False
        return False

    def _under_button(self, obj: QObject) -> bool:
        widget = obj if isinstance(obj, QWidget) else None
        while widget is not None and widget is not self:
            if isinstance(widget, QPushButton):
                return True
            widget = widget.parentWidget()
        return False

    def refresh(self) -> None:
        if not self.demo and not self.cfg.url:
            self._error = ""
            self.update_view()
            return
        source = DemoSource() if self.demo else NightscoutClient(
            self.cfg.url,
            secret=self.cfg.secret(),
            token=self.cfg.token(),
            insecure_ssl=self.cfg.insecure_ssl,
        )
        self._gen += 1
        generation = self._gen
        since = int(time.time() * 1000) - self.cfg.hours * 3600 * 1000
        thread = FetchThread(source, since)
        thread.ok.connect(lambda snapshot, gen=generation: self._on_ok(snapshot, gen))
        thread.fail.connect(lambda message, gen=generation: self._on_fail(message, gen))
        thread.finished.connect(lambda gen=generation: self._on_finish(gen))
        thread.finished.connect(thread.deleteLater)
        self.btn_refresh.setEnabled(False)
        thread.start()
        self._thread = thread

    def _on_finish(self, generation: int) -> None:
        if generation == self._gen:
            self.btn_refresh.setEnabled(True)

    def _on_ok(self, snapshot: Snapshot, generation: int) -> None:
        if generation != self._gen:
            return
        self.snapshot = snapshot
        self._error = ""
        if not self.demo:
            try:
                save_cache(snapshot)
            except OSError:
                pass
        self.update_view()

    def _on_fail(self, message: str, generation: int) -> None:
        if generation != self._gen:
            return
        self._error = message
        self.update_view()

    def update_view(self) -> None:
        now = int(time.time() * 1000)
        unit = self.cfg.unit
        low_mg = from_display(self.cfg.low, unit)
        high_mg = from_display(self.cfg.high, unit)
        snapshot = self._in_window(self.snapshot)
        current = None
        from_meter = False
        if snapshot:
            if snapshot.sgv:
                current = snapshot.sgv[-1]
            elif snapshot.mbg:
                current = snapshot.mbg[-1]
                from_meter = True

        if current is None:
            accent = LEVEL_COLOR["empty"]
            self.value_label.setText("—")
            self.arrow_label.setText("")
            self.delta_label.setText("")
            self.unit_label.setText(unit_label(unit))
            if self._error:
                self.subtitle.setText(self._error)
            elif self.demo:
                self.subtitle.setText("正在生成演示数据…")
            elif not self.cfg.url:
                self.subtitle.setText("点击齿轮，填写 Nightscout 地址")
            else:
                self.subtitle.setText("该时间段没有血糖记录")
            if self._ghost_active:
                self.subtitle.setText(f"虚无查看 · {self.subtitle.text()}")
            self.subtitle.setToolTip(self.subtitle.text())
            self.footer.setText("")
            self._current_copy = ""
            self.chart.set_series([], [], self.cfg.low, self.cfg.high)
            tip = "血糖悬浮窗 · 虚无查看中（点击穿透）" if self._ghost_active else "血糖悬浮窗"
            self._paint_status(accent, "·", tip)
            return

        stale = is_stale(current.ts, now)
        level = level_name(current.mgdl, low_mg, high_mg)
        accent = LEVEL_COLOR["stale"] if stale else LEVEL_COLOR[level]
        value_text = format_value(current.mgdl, unit)
        arrow = arrow_for(current.direction)
        delta_text = ""
        if snapshot and len(snapshot.sgv) >= 2 and not from_meter:
            previous = snapshot.sgv[-2]
            if 0 < current.ts - previous.ts <= 20 * 60 * 1000:
                delta_text = format_delta(current.mgdl - previous.mgdl, unit)
        trend = text_for(current.direction)
        when = _when_text(current.ts, now, stale)
        pieces = [part for part in (trend, when) if part]
        if unit == "mmol":
            pieces.insert(0, f"{int(round(current.mgdl))} mg/dL")
        if from_meter:
            pieces.insert(0, "指血")
        if self.demo:
            pieces.insert(0, "演示数据")
        subtitle = " · ".join(pieces)
        if self._error:
            subtitle = f"{self._error} · 显示上次数据"
        self.value_label.setText(value_text)
        self.unit_label.setText(unit_label(unit))
        self.arrow_label.setText(arrow)
        self.delta_label.setText(delta_text)
        self.subtitle.setText(subtitle)
        tip_parts = [
            f"{value_text} {unit_label(unit)}",
            f"原始 {int(round(current.mgdl))} mg/dL",
            trend,
            ago_text(current.ts, now),
        ]
        if current.device:
            tip_parts.append(current.device)
        self.subtitle.setToolTip("\n".join(part for part in tip_parts if part))
        self.value_label.setToolTip(self.subtitle.toolTip())

        sgv_points = []
        if snapshot:
            for point in snapshot.sgv:
                color = LEVEL_COLOR[level_name(point.mgdl, low_mg, high_mg)]
                shown = format_value(point.mgdl, unit)
                sgv_points.append(
                    ChartPoint(
                        ts=point.ts,
                        value=to_display(point.mgdl, unit),
                        color=color,
                        tip=f"{tick_label(point.ts)}\n{shown} {unit_label(unit)}",
                    )
                )
            meters = []
            for point in snapshot.mbg:
                shown = format_value(point.mgdl, unit)
                meters.append(
                    ChartPoint(
                        ts=point.ts,
                        value=to_display(point.mgdl, unit),
                        color="#FFFFFF",
                        tip=f"指血 {tick_label(point.ts)}\n{shown} {unit_label(unit)}",
                    )
                )
            values = [point.mgdl for point in snapshot.sgv] or [point.mgdl for point in snapshot.mbg]
            inside = sum(1 for value in values if low_mg <= value <= high_mg)
            tir = round(100 * inside / len(values))
            self.footer.setText(
                f"范围内 {tir}%  ·  最低 {format_value(min(values), unit)}  ·  最高 {format_value(max(values), unit)}"
            )
            self.chart.set_series(sgv_points, meters, self.cfg.low, self.cfg.high)
        self._current_copy = " ".join(part for part in (value_text, unit_label(unit), arrow, delta_text) if part)
        tooltip = f"血糖 {self._current_copy}"
        if stale:
            tooltip += "（数据已中断）"
        if self._ghost_active:
            tooltip += " · 虚无查看中（点击穿透）"
            if "虚无" not in subtitle:
                subtitle = f"虚无查看 · {subtitle}" if subtitle else "虚无查看中，鼠标可穿透"
            self.subtitle.setText(subtitle)
        self._paint_status(accent, value_text, tooltip, warn=stale or bool(self._error))

    def _in_window(self, snapshot: Snapshot | None) -> Snapshot | None:
        if snapshot is None:
            return None
        since = int(time.time() * 1000) - self.cfg.hours * 3600 * 1000
        return Snapshot(
            sgv=[point for point in snapshot.sgv if point.ts >= since],
            mbg=[point for point in snapshot.mbg if point.ts >= since],
        )

    def _style_subtitle(self) -> None:
        color = "#FFB020" if self._subtitle_warn else "rgba(255,255,255,0.62)"
        self.subtitle.setStyleSheet(
            f"color: {color}; background: transparent; font-size: {self._px(12)}px;"
        )

    def _paint_status(self, accent: str, icon_text: str, tooltip: str, warn: bool = False) -> None:
        self._subtitle_warn = warn
        self._apply_chrome(accent)
        self._style_subtitle()
        self.tray.setIcon(make_tray_icon(QColor(accent), icon_text))
        self.tray.setToolTip(tooltip)

    def toggle_compact(self) -> None:
        self.cfg.compact = not self.cfg.compact
        self.cfg.save()
        self.apply_mode()
        self._ensure_visible()

    def set_hours(self, hours: int) -> None:
        self.cfg.hours = hours
        self.cfg.save()
        self.refresh()

    def set_on_top(self, on: bool) -> None:
        self.cfg.always_on_top = on
        self.cfg.save()
        flags = Qt.WindowType.FramelessWindowHint
        if self._tray_ok:
            flags |= Qt.WindowType.Tool
        if on:
            flags |= Qt.WindowType.WindowStaysOnTopHint
        self.setWindowFlags(flags)
        self.setAttribute(Qt.WA_TranslucentBackground, True)
        self.show()
        QTimer.singleShot(0, self._apply_ghost_style)

    def preview_opacity(self, value: float) -> None:
        if self._ghost_active and not self._ghost_hold:
            return
        self.setWindowOpacity(value)

    def preview_scale(self, percent: int) -> None:
        self.cfg.scale = percent
        self.apply_mode()
        self._ensure_visible()

    def set_ghost_forced(self, enabled: bool) -> None:
        self._ghost_forced = bool(enabled)
        self._apply_ghost(bool(enabled))

    def clear_ghost_forced(self) -> None:
        self._ghost_forced = None
        self._poll_ghost()

    def _desired_ghost(self) -> bool:
        if self._ghost_hold:
            return False
        if self._ghost_forced is not None:
            return self._ghost_forced
        if not self.cfg.ghost_auto or not self.isVisible():
            return False
        try:
            return winutil.foreground_is_fullscreen(winutil.hwnd_from_widget(self))
        except OSError:
            return False

    def _poll_ghost(self) -> None:
        # 手动关掉后，离开全屏就恢复自动，下次进游戏还会进入虚无查看。
        if self._ghost_forced is False and self.cfg.ghost_auto:
            try:
                still_fullscreen = winutil.foreground_is_fullscreen(winutil.hwnd_from_widget(self))
            except OSError:
                still_fullscreen = False
            if not still_fullscreen:
                self._ghost_forced = None
        desired = self._desired_ghost()
        if desired != self._ghost_active:
            self._apply_ghost(desired)
        elif self._ghost_active:
            self._apply_ghost_style()
        self.act_ghost.blockSignals(True)
        self.act_ghost.setChecked(self._ghost_active)
        self.act_ghost.blockSignals(False)

    def _apply_ghost(self, enabled: bool) -> None:
        self._ghost_active = enabled
        self._apply_ghost_style()
        self.act_ghost.blockSignals(True)
        self.act_ghost.setChecked(enabled)
        self.act_ghost.blockSignals(False)
        self.update_view()

    def _apply_ghost_style(self) -> None:
        try:
            hwnd = winutil.hwnd_from_widget(self)
            winutil.set_click_through(hwnd, self._ghost_active and not self._ghost_hold)
        except OSError:
            pass
        if self._ghost_active and not self._ghost_hold:
            self.setWindowOpacity(min(self.cfg.opacity, self.cfg.ghost_opacity))
        else:
            self.setWindowOpacity(self.cfg.opacity)

    def open_settings(self) -> None:
        self._ghost_hold = True
        self._apply_ghost_style()
        dialog = SettingsDialog(
            self.cfg,
            on_opacity=self.preview_opacity,
            on_scale=self.preview_scale,
        )
        dialog.setWindowModality(Qt.WindowModality.ApplicationModal)
        accepted = dialog.exec() == dialog.DialogCode.Accepted
        self._ghost_hold = False
        if not accepted:
            self._apply_ghost_style()
            self._poll_ghost()
            return
        updated = dialog.result_config()
        updated.x = self.cfg.x
        updated.y = self.cfg.y
        updated.compact = self.cfg.compact
        updated.always_on_top = self.cfg.always_on_top
        self.cfg = updated
        self.cfg.save()
        self.apply_mode()
        self.update_view()
        self._ensure_visible()
        self.timer.start(self.cfg.interval_sec * 1000)
        self._poll_ghost()
        self.refresh()

    def copy_value(self) -> None:
        if not self._current_copy:
            return
        clipboard = QApplication.clipboard()
        if clipboard is not None:
            clipboard.setText(self._current_copy)
        previous = self.subtitle.text()
        self.subtitle.setText("已复制到剪贴板")
        QTimer.singleShot(1200, lambda: self.subtitle.setText(previous) if self.subtitle.text() == "已复制到剪贴板" else None)

    def _popup_menu(self, pos) -> None:
        if self._ghost_active:
            return
        menu = QMenu(self)
        menu.addAction("立即刷新", self.refresh)
        hours = menu.addMenu("曲线范围")
        for hours_value in (3, 6, 12, 24):
            action = hours.addAction(f"最近 {hours_value} 小时")
            action.setCheckable(True)
            action.setChecked(self.cfg.hours == hours_value)
            action.triggered.connect(lambda checked=False, value=hours_value: self.set_hours(value))
        menu.addAction("展开曲线" if self.cfg.compact else "收起曲线", self.toggle_compact)
        ghost = menu.addAction("开启虚无查看" if not self._ghost_active else "关闭虚无查看")
        ghost.triggered.connect(lambda: self.set_ghost_forced(not self._ghost_active))
        if self._ghost_forced is not None:
            menu.addAction("恢复自动切换", self.clear_ghost_forced)
        menu.addAction("复制当前血糖", self.copy_value)
        menu.addAction("设置", self.open_settings)
        menu.addSeparator()
        menu.addAction("隐藏到托盘" if self._tray_ok else "关闭", self.hide_to_tray)
        menu.addAction("退出", self.quit_app)
        menu.exec(self.mapToGlobal(pos))

    def _tray_activated(self, reason) -> None:
        if reason in (
            QSystemTrayIcon.ActivationReason.Trigger,
            QSystemTrayIcon.ActivationReason.DoubleClick,
        ):
            if self._ghost_active:
                self.set_ghost_forced(False)
                self._show_front()
                return
            if self.isVisible():
                self.hide()
            else:
                self._show_front()

    def _show_front(self) -> None:
        self.show()
        self.raise_()
        if not self._ghost_active:
            self.activateWindow()
        QTimer.singleShot(0, self._poll_ghost)

    def hide_to_tray(self) -> None:
        if not self._tray_ok:
            self.quit_app()
            return
        self.hide()
        if not self._told_tray:
            self._told_tray = True
            self.tray.showMessage(
                "血糖悬浮窗",
                "窗口已隐藏，仍在后台刷新。单击托盘图标可重新打开，右键可退出。",
                QSystemTrayIcon.MessageIcon.Information,
                2500,
            )

    def quit_app(self) -> None:
        self._quit = True
        self._gen += 1
        self.timer.stop()
        self.ghost_timer.stop()
        try:
            winutil.set_click_through(winutil.hwnd_from_widget(self), False)
        except OSError:
            pass
        app = QApplication.instance()
        if app is not None:
            app.removeEventFilter(self)
        self.tray.hide()
        self.close()
        if app is not None:
            app.quit()

    def closeEvent(self, event) -> None:  # noqa: N802
        if self._quit or not self._tray_ok:
            self._quit = True
            self.timer.stop()
            self.ghost_timer.stop()
            app = QApplication.instance()
            if app is not None:
                app.removeEventFilter(self)
            event.accept()
            return
        event.ignore()
        self.hide_to_tray()


def _when_text(ts_ms: int, now_ms: int, stale: bool) -> str:
    text = ago_text(ts_ms, now_ms)
    if stale and text.endswith("前"):
        return "已 " + text[:-1] + "未更新"
    return text


def tick_label(ts_ms: int) -> str:
    from datetime import datetime

    return datetime.fromtimestamp(ts_ms / 1000).strftime("%m-%d %H:%M")
