@echo off
setlocal

set "PROJECT_ROOT=%~dp0"
set "JAVAFX_LIB=C:\javafx\javafx-sdk-25.0.1\lib"
set "OUT_DIR=%PROJECT_ROOT%out"

if not exist "%JAVAFX_LIB%" (
  echo JavaFX SDK not found at "%JAVAFX_LIB%"
  exit /b 1
)

if not exist "%OUT_DIR%" mkdir "%OUT_DIR%"

javac --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -d "%OUT_DIR%" ^
 "%PROJECT_ROOT%src\Main.java" ^
 "%PROJECT_ROOT%src\test.java" ^
 "%PROJECT_ROOT%src\ui\TicTacToeGUI.java" ^
 "%PROJECT_ROOT%src\game\Board.java" ^
 "%PROJECT_ROOT%src\game\GameState.java" ^
 "%PROJECT_ROOT%src\game\Move.java" ^
 "%PROJECT_ROOT%src\ai\AlphaBeta.java" ^
 "%PROJECT_ROOT%src\ai\EvaluationFunction.java" ^
 "%PROJECT_ROOT%src\ai\HeuristicEvaluation.java" ^
 "%PROJECT_ROOT%src\ai\MLEvaluation.java"

if errorlevel 1 exit /b 1

echo Build completed successfully.
