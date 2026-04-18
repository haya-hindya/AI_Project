@echo off
setlocal

set "PROJECT_ROOT=%~dp0"
set "JAVAFX_LIB=C:\javafx\javafx-sdk-25.0.1\lib"
set "OUT_DIR=%PROJECT_ROOT%out"

if not exist "%JAVAFX_LIB%" (
  echo JavaFX SDK not found at "%JAVAFX_LIB%"
  exit /b 1
)

if not exist "%OUT_DIR%\Main.class" call "%PROJECT_ROOT%build.bat"
if errorlevel 1 exit /b 1

java --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -cp "%OUT_DIR%" Main
