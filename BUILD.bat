@echo off
cd /d "%~dp0"
call gradlew.bat build
if errorlevel 1 (echo BUILD FAILED - screenshot the error) else (echo DONE - your mod is in build\libs)
pause
