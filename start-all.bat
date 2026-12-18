@echo off
echo Launching NeuroNest (Database, Backend, and Frontend)...
start "NeuroNest DB (5433)" cmd /k "%~dp0start-db.bat"
timeout /t 3 /nobreak >nul
start "NeuroNest Backend (8080)" cmd /k "%~dp0start-backend.bat"
start "NeuroNest Frontend (5173)" cmd /k "%~dp0start-frontend.bat"
echo All 3 services launched in separate windows.
echo Open http://localhost:5173 in your browser once the backend finishes starting.
