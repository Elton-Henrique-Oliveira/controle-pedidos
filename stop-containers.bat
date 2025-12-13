@echo off
REM stop-containers.bat - para e remove os containers definidos em docker-compose.yml (Windows cmd.exe)
cd /d "%~dp0"
echo Stopping and removing containers...
REM Tenta usar "docker compose" (v2+), se falhar usa o fallback "docker-compose"
docker compose down
if %ERRORLEVEL% neq 0 (
  echo 'docker compose down' failed, trying 'docker-compose down'...
  docker-compose down
)
echo Done.
pause
