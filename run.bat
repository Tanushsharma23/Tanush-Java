@echo off
setlocal
cd /d "%~dp0"
java -jar StudentManagement.jar
if errorlevel 1 (
  echo Check that Java 11 or later is installed and the entire ZIP is extracted.
  pause
)
