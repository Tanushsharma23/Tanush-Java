@echo off
setlocal
cd /d "%~dp0"
if not exist out mkdir out
javac --release 11 -encoding UTF-8 -d out src\Student.java src\StudentDB.java src\StudentApp.java
if errorlevel 1 goto failed
jar cfm StudentManagement.jar manifest.txt -C out .
if errorlevel 1 goto failed
echo Build complete. Double-click run.bat to start.
pause
exit /b 0
:failed
echo Build failed. Check that you have a JDK 11 or later on PATH.
pause
exit /b 1
