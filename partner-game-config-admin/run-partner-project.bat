@echo off
setlocal
set JAVA_HOME=D:\JDK-21
set PATH=%JAVA_HOME%\bin;%PATH%

cd /d "%~dp0backend"
if not exist "target\game-config-backend-1.0.0.jar" (
  echo Building backend, please wait...
  call mvn -q -DskipTests package
)
start "Partner Backend" cmd /k "java -jar target\game-config-backend-1.0.0.jar --server.port=8081"

cd /d "%~dp0frontend"
if not exist "node_modules" (
  echo Installing frontend dependencies, please wait...
  call npm install
)
start "Partner Frontend" cmd /k "npm run dev -- --host 0.0.0.0"

timeout /t 6 >nul
start "" "http://localhost:5173/"
endlocal
