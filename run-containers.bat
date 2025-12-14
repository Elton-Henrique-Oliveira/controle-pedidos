@echo off
REM  docker-compose up --build - inicia os containers definidos em docker-compose.yml (Windows cmd.exe)
cd /d "%~dp0"
echo Building and starting containers...
REM Tenta usar "docker compose" (v2+), se falhar usa o fallback "docker-compose"
docker compose up --build -d
if %ERRORLEVEL% neq 0 (
  echo 'docker compose' failed, trying 'docker-compose'...
  docker-compose up --build -d
)
echo Containers started.
docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}"
pause

