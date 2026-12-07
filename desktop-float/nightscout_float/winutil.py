"""Windows：点击穿透，以及判断前台是不是全屏应用。"""

from __future__ import annotations

import ctypes
from ctypes import wintypes

user32 = ctypes.WinDLL("user32", use_last_error=True)
kernel32 = ctypes.WinDLL("kernel32", use_last_error=True)

GWL_EXSTYLE = -20
WS_EX_LAYERED = 0x00080000
WS_EX_TRANSPARENT = 0x00000020
WS_EX_TOOLWINDOW = 0x00000080
WS_EX_NOACTIVATE = 0x08000000

SW_SHOWMAXIMIZED = 3
GA_ROOT = 2

MONITOR_DEFAULTTONEAREST = 2

class RECT(ctypes.Structure):
    _fields_ = [
        ("left", wintypes.LONG),
        ("top", wintypes.LONG),
        ("right", wintypes.LONG),
        ("bottom", wintypes.LONG),
    ]


class MONITORINFO(ctypes.Structure):
    _fields_ = [
        ("cbSize", wintypes.DWORD),
        ("rcMonitor", RECT),
        ("rcWork", RECT),
        ("dwFlags", wintypes.DWORD),
    ]


user32.GetWindowLongW.argtypes = [wintypes.HWND, ctypes.c_int]
user32.GetWindowLongW.restype = ctypes.c_long
user32.SetWindowLongW.argtypes = [wintypes.HWND, ctypes.c_int, ctypes.c_long]
user32.SetWindowLongW.restype = ctypes.c_long
user32.GetForegroundWindow.restype = wintypes.HWND
user32.GetWindowRect.argtypes = [wintypes.HWND, ctypes.POINTER(RECT)]
user32.GetWindowRect.restype = wintypes.BOOL
user32.IsWindowVisible.argtypes = [wintypes.HWND]
user32.IsWindowVisible.restype = wintypes.BOOL
user32.IsIconic.argtypes = [wintypes.HWND]
user32.IsIconic.restype = wintypes.BOOL
user32.GetClassNameW.argtypes = [wintypes.HWND, wintypes.LPWSTR, ctypes.c_int]
user32.GetClassNameW.restype = ctypes.c_int
user32.GetWindowThreadProcessId.argtypes = [wintypes.HWND, ctypes.POINTER(wintypes.DWORD)]
user32.GetWindowThreadProcessId.restype = wintypes.DWORD
user32.MonitorFromWindow.argtypes = [wintypes.HWND, wintypes.DWORD]
user32.MonitorFromWindow.restype = wintypes.HMONITOR
user32.GetMonitorInfoW.argtypes = [wintypes.HMONITOR, ctypes.POINTER(MONITORINFO)]
user32.GetMonitorInfoW.restype = wintypes.BOOL
user32.GetAncestor.argtypes = [wintypes.HWND, wintypes.UINT]
user32.GetAncestor.restype = wintypes.HWND
kernel32.GetCurrentProcessId.restype = wintypes.DWORD

SHELL_CLASSES = {
    "Progman",
    "WorkerW",
    "Shell_TrayWnd",
    "Shell_SecondaryTrayWnd",
    "DV2ControlHost",
    "Windows.UI.Core.CoreWindow",
}


def hwnd_from_widget(widget) -> int:
    return int(widget.winId())


def set_click_through(hwnd: int, enabled: bool) -> None:
    if not hwnd:
        return
    style = user32.GetWindowLongW(hwnd, GWL_EXSTYLE)
    if enabled:
        style = style | WS_EX_LAYERED | WS_EX_TRANSPARENT | WS_EX_NOACTIVATE
    else:
        style = style & ~WS_EX_TRANSPARENT
        style = style & ~WS_EX_NOACTIVATE
        style = style | WS_EX_LAYERED
    user32.SetWindowLongW(hwnd, GWL_EXSTYLE, style)


def _class_name(hwnd: int) -> str:
    buffer = ctypes.create_unicode_buffer(256)
    user32.GetClassNameW(hwnd, buffer, 256)
    return buffer.value


def _process_id(hwnd: int) -> int:
    pid = wintypes.DWORD()
    user32.GetWindowThreadProcessId(hwnd, ctypes.byref(pid))
    return int(pid.value)


def _rect_area(rect: RECT) -> int:
    width = max(0, rect.right - rect.left)
    height = max(0, rect.bottom - rect.top)
    return width * height


def _covers_monitor(hwnd: int) -> bool:
    window_rect = RECT()
    if not user32.GetWindowRect(hwnd, ctypes.byref(window_rect)):
        return False
    monitor = user32.MonitorFromWindow(hwnd, MONITOR_DEFAULTTONEAREST)
    if not monitor:
        return False
    info = MONITORINFO()
    info.cbSize = ctypes.sizeof(MONITORINFO)
    if not user32.GetMonitorInfoW(monitor, ctypes.byref(info)):
        return False
    monitor = info.rcMonitor
    work = info.rcWork
    monitor_area = _rect_area(monitor)
    if monitor_area <= 0:
        return False

    left = max(window_rect.left, monitor.left)
    top = max(window_rect.top, monitor.top)
    right = min(window_rect.right, monitor.right)
    bottom = min(window_rect.bottom, monitor.bottom)
    overlap = max(0, right - left) * max(0, bottom - top)
    if overlap / monitor_area < 0.97:
        return False

    # 普通最大化窗口通常避开任务栏；游戏全屏会盖住整块屏幕。
    covers_taskbar = (
        window_rect.left <= monitor.left + 2
        and window_rect.top <= monitor.top + 2
        and window_rect.right >= monitor.right - 2
        and window_rect.bottom >= monitor.bottom - 2
    )
    bigger_than_work = _rect_area(window_rect) >= _rect_area(work) * 0.98 and (
        window_rect.bottom > work.bottom + 8
        or window_rect.top < work.top - 8
        or window_rect.left < work.left - 8
        or window_rect.right > work.right + 8
    )
    return covers_taskbar or bigger_than_work


def foreground_is_fullscreen(self_hwnd: int | None = None) -> bool:
    hwnd = user32.GetForegroundWindow()
    if not hwnd:
        return False
    root = user32.GetAncestor(hwnd, GA_ROOT) or hwnd
    if self_hwnd and int(root) == int(self_hwnd):
        return False
    if not user32.IsWindowVisible(root) or user32.IsIconic(root):
        return False
    if _process_id(root) == kernel32.GetCurrentProcessId():
        return False
    if _class_name(root) in SHELL_CLASSES:
        return False
    return _covers_monitor(root)
