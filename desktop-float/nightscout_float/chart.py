"""悬浮窗里的血糖曲线。"""

from __future__ import annotations

from dataclasses import dataclass

from PySide6.QtCore import QPointF, QRectF, Qt
from PySide6.QtGui import QColor, QFont, QLinearGradient, QPainter, QPainterPath, QPen
from PySide6.QtWidgets import QToolTip, QWidget

from nightscout_float.units import tick_text


@dataclass
class ChartPoint:
    ts: int
    value: float
    color: str
    tip: str


class GlucoseChart(QWidget):
    def __init__(self, parent: QWidget | None = None):
        super().__init__(parent)
        self._points: list[ChartPoint] = []
        self._meters: list[ChartPoint] = []
        self._low = 3.9
        self._high = 10.0
        self._mapped: list[tuple[float, float, ChartPoint]] = []
        self._hover: int | None = None
        self._scale = 1.0
        self.setMouseTracking(True)
        self.setMinimumHeight(120)

    def set_scale(self, scale: float) -> None:
        self._scale = scale
        self.update()

    def set_series(
        self,
        points: list[ChartPoint],
        meters: list[ChartPoint],
        low: float,
        high: float,
    ) -> None:
        self._points = list(points)
        self._meters = list(meters)
        self._low = low
        self._high = high
        self._hover = None
        self.update()

    def leaveEvent(self, event) -> None:  # noqa: N802
        self._hover = None
        QToolTip.hideText()
        self.update()
        super().leaveEvent(event)

    def mouseMoveEvent(self, event) -> None:  # noqa: N802
        if not self._mapped:
            return
        x = event.position().x()
        nearest = min(range(len(self._mapped)), key=lambda index: abs(self._mapped[index][0] - x))
        if abs(self._mapped[nearest][0] - x) > 16:
            if self._hover is not None:
                self._hover = None
                QToolTip.hideText()
                self.update()
            return
        self._hover = nearest
        point = self._mapped[nearest][2]
        QToolTip.showText(event.globalPosition().toPoint(), point.tip, self)
        self.update()

    def paintEvent(self, event) -> None:  # noqa: N802
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        painter.setRenderHint(QPainter.RenderHint.TextAntialiasing)
        label_height = max(14, round(16 * self._scale))
        bottom_gap = label_height + 8
        plot = QRectF(self.rect().adjusted(2, 6, -2, -bottom_gap))
        self._mapped = []
        if plot.width() <= 4 or plot.height() <= 4:
            return
        if not self._points and not self._meters:
            painter.setPen(QColor(255, 255, 255, 110))
            painter.setFont(QFont("Microsoft YaHei UI", 9))
            painter.drawText(self.rect(), Qt.AlignmentFlag.AlignCenter, "暂无曲线")
            return

        values = [point.value for point in self._points] or [point.value for point in self._meters]
        y_min = min([self._low, self._high, *values])
        y_max = max([self._low, self._high, *values])
        pad = max((y_max - y_min) * 0.14, 0.4)
        y_min -= pad
        y_max += pad
        times = [point.ts for point in self._points] + [point.ts for point in self._meters]
        t0 = min(times)
        t1 = max(times)
        if t1 <= t0:
            t1 = t0 + 5 * 60 * 1000

        def x_of(ts: int) -> float:
            return plot.left() + (ts - t0) / (t1 - t0) * plot.width()

        def y_of(value: float) -> float:
            return plot.bottom() - (value - y_min) / (y_max - y_min) * plot.height()

        band_top = y_of(self._high)
        band_bottom = y_of(self._low)
        painter.fillRect(QRectF(plot.left(), band_top, plot.width(), band_bottom - band_top), QColor(61, 220, 151, 28))
        guide = QPen(QColor(61, 220, 151, 90))
        guide.setStyle(Qt.PenStyle.DashLine)
        guide.setWidthF(1)
        painter.setPen(guide)
        painter.drawLine(QPointF(plot.left(), band_top), QPointF(plot.right(), band_top))
        painter.drawLine(QPointF(plot.left(), band_bottom), QPointF(plot.right(), band_bottom))

        coords = [(x_of(point.ts), y_of(point.value), point) for point in self._points]
        if len(coords) >= 2:
            fill = QPainterPath()
            fill.moveTo(coords[0][0], plot.bottom())
            for x, y, _point in coords:
                fill.lineTo(x, y)
            fill.lineTo(coords[-1][0], plot.bottom())
            fill.closeSubpath()
            gradient = QLinearGradient(0, plot.top(), 0, plot.bottom())
            gradient.setColorAt(0, QColor(255, 255, 255, 46))
            gradient.setColorAt(1, QColor(255, 255, 255, 0))
            painter.fillPath(fill, gradient)
            for (x1, y1, _p1), (x2, y2, point) in zip(coords, coords[1:]):
                pen = QPen(QColor(point.color))
                pen.setWidthF(2.3)
                pen.setCapStyle(Qt.PenCapStyle.RoundCap)
                pen.setJoinStyle(Qt.PenJoinStyle.RoundJoin)
                painter.setPen(pen)
                painter.drawLine(QPointF(x1, y1), QPointF(x2, y2))

        painter.setPen(QPen(QColor(255, 255, 255, 220), 1.4))
        painter.setBrush(Qt.BrushStyle.NoBrush)
        meter_coords = []
        for point in self._meters:
            mx, my = x_of(point.ts), y_of(point.value)
            self._diamond(painter, mx, my, 4.2)
            meter_coords.append((mx, my, point))
        self._mapped = coords + meter_coords

        if coords:
            x, y, point = coords[-1]
            color = QColor(point.color)
            painter.setPen(Qt.PenStyle.NoPen)
            painter.setBrush(QColor(255, 255, 255, 230))
            painter.drawEllipse(QPointF(x, y), 5.2, 5.2)
            painter.setBrush(color)
            painter.drawEllipse(QPointF(x, y), 3.3, 3.3)

        if self._hover is not None and 0 <= self._hover < len(self._mapped):
            x, _y, _point = self._mapped[self._hover]
            painter.setPen(QPen(QColor(255, 255, 255, 50), 1))
            painter.drawLine(QPointF(x, plot.top()), QPointF(x, plot.bottom()))

        painter.setPen(QColor(255, 255, 255, 120))
        painter.setFont(QFont("Segoe UI", max(7, round(8 * self._scale))))
        span = t1 - t0
        label_width = 78
        labels = (
            (plot.left(), Qt.AlignmentFlag.AlignLeft, tick_text(t0, span)),
            (plot.center().x() - label_width / 2, Qt.AlignmentFlag.AlignHCenter, tick_text(t0 + span // 2, span)),
            (plot.right() - label_width, Qt.AlignmentFlag.AlignRight, tick_text(t1, span)),
        )
        for left, align, text in labels:
            painter.drawText(QRectF(left, plot.bottom() + 4, label_width, label_height), align, text)

    @staticmethod
    def _diamond(painter: QPainter, x: float, y: float, radius: float) -> None:
        path = QPainterPath()
        path.moveTo(x, y - radius)
        path.lineTo(x + radius, y)
        path.lineTo(x, y + radius)
        path.lineTo(x - radius, y)
        path.closeSubpath()
        painter.drawPath(path)
