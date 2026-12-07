"""启动血糖悬浮窗。"""

from __future__ import annotations

import argparse
import sys
import traceback

from PySide6.QtCore import Qt, QTimer
from PySide6.QtGui import QFont
from PySide6.QtNetwork import QLocalServer, QLocalSocket
from PySide6.QtWidgets import QApplication

from nightscout_float.config import app_dir
from nightscout_float.window import FloatWindow

SERVER_NAME = "NightscoutFloatInstance"

APP_QSS = """
* { font-family: "Microsoft YaHei UI", "Segoe UI"; }
QToolTip {
    background: #1c1c24;
    color: white;
    border: 1px solid #3a3a46;
    padding: 6px 8px;
}
QMenu {
    background: #1c1c24;
    color: #f4f4f7;
    border: 1px solid #34343f;
    border-radius: 8px;
    padding: 4px;
}
QMenu::item { padding: 6px 18px; border-radius: 6px; }
QMenu::item:selected { background: #2e2e3a; }
QDialog { background: #14141a; color: #f4f4f7; }
QDialog QLabel { color: #f4f4f7; background: transparent; }
QDialog QLabel#hint { color: rgba(255, 255, 255, 0.55); font-size: 12px; }
QDialog QLineEdit, QDialog QComboBox, QDialog QDoubleSpinBox {
    background: #22222c;
    color: #f4f4f7;
    border: 1px solid #3a3a48;
    border-radius: 8px;
    padding: 6px 8px;
    min-height: 22px;
}
QDialog QComboBox::drop-down { border: none; width: 22px; }
QDialog QPushButton {
    background: #2a2a36;
    color: #f4f4f7;
    border: none;
    border-radius: 8px;
    padding: 8px 14px;
}
QDialog QPushButton:hover { background: #353545; }
QDialog QPushButton#primary { background: #3DDC97; color: #062117; font-weight: 600; }
QDialog QPushButton#primary:hover { background: #5ae4ab; }
QDialog QCheckBox { spacing: 8px; }
QDialog QSlider::groove:horizontal { height: 4px; background: #333340; border-radius: 2px; }
QDialog QSlider::sub-page:horizontal { background: #3DDC97; border-radius: 2px; }
QDialog QSlider::add-page:horizontal { background: #333340; border-radius: 2px; }
QDialog QSlider::handle:horizontal {
    width: 16px; height: 16px; margin: -6px 0; background: white; border: 2px solid #3DDC97; border-radius: 8px;
}
QMessageBox { background: #14141a; }
QMessageBox QLabel { color: #f4f4f7; }
"""


def _excepthook(exc_type, value, tb) -> None:
    try:
        log = app_dir() / "error.log"
        text = "".join(traceback.format_exception(exc_type, value, tb))
        with log.open("a", encoding="utf-8") as handle:
            handle.write(text + "\n")
    except OSError:
        pass
    sys.__excepthook__(exc_type, value, tb)


def _signal_existing() -> bool:
    socket = QLocalSocket()
    socket.connectToServer(SERVER_NAME)
    if not socket.waitForConnected(250):
        return False
    socket.write(b"show")
    socket.flush()
    socket.waitForBytesWritten(250)
    socket.disconnectFromServer()
    return True


def _serve(window: FloatWindow) -> QLocalServer | None:
    QLocalServer.removeServer(SERVER_NAME)
    server = QLocalServer()
    if not server.listen(SERVER_NAME):
        return None

    def on_connection() -> None:
        peer = server.nextPendingConnection()
        if peer is None:
            return

        def on_ready() -> None:
            data = bytes(peer.readAll()).strip()
            if data == b"show":
                window.show()
                window.raise_()
                window.activateWindow()
            peer.disconnectFromServer()

        peer.readyRead.connect(on_ready)

    server.newConnection.connect(on_connection)
    return server


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description="Nightscout 血糖悬浮窗")
    parser.add_argument("--demo", action="store_true", help="使用演示数据，不连接站点")
    args = parser.parse_args(argv)

    sys.excepthook = _excepthook
    QApplication.setHighDpiScaleFactorRoundingPolicy(Qt.HighDpiScaleFactorRoundingPolicy.PassThrough)
    app = QApplication(sys.argv)
    app.setApplicationName("血糖悬浮窗")
    app.setQuitOnLastWindowClosed(False)
    app.setStyle("Fusion")
    app.setFont(QFont("Microsoft YaHei UI", 10))
    app.setStyleSheet(APP_QSS)

    if not args.demo and _signal_existing():
        return 0

    window = FloatWindow(demo=args.demo)
    server = None if args.demo else _serve(window)
    window.show()
    # 保留引用，避免单实例服务被回收。
    app._nightscout_server = server  # type: ignore[attr-defined]
    QTimer.singleShot(0, window.raise_)
    return app.exec()


if __name__ == "__main__":
    raise SystemExit(main())
