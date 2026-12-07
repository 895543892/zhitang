@echo off
setlocal
cd /d "%~dp0"
where py >nul 2>&1
if %errorlevel%==0 (
  py -3 ensure_deps.py
) else (
  python ensure_deps.py
)
if errorlevel 1 (
  pause
  exit /b 1
)
start "" .venv\Scripts\pythonw.exe -m nightscout_float %*
