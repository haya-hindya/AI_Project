# Tic Tac Toe AI

Java project for a Tic Tac Toe game with a `JavaFX` GUI and an AI opponent using `Alpha-Beta pruning`.

## What The Project Contains

- `src/Main.java`: starts the JavaFX application.
- `src/ui/TicTacToeGUI.java`: the GUI for the game.
- `src/game/*`: board, move, and game state logic.
- `src/ai/*`: AI search and evaluation strategies.
- `src/test.java`: a simple JavaFX smoke test.

## Requirements

- Java JDK 23 installed and available in `PATH`
- JavaFX SDK available at:

```text
C:\javafx\javafx-sdk-25.0.1\lib
```

## Run In IntelliJ

1. Open the project in IntelliJ IDEA.
2. Open `Run > Edit Configurations`.
3. Run `Main`.
4. Add this to `VM options`:

```text
--module-path "C:\javafx\javafx-sdk-25.0.1\lib" --add-modules javafx.controls
```

If IntelliJ shows JavaFX import errors, re-add the JavaFX library from `File > Project Structure > Libraries` and point it to `C:\javafx\javafx-sdk-25.0.1\lib`.

## Run From PowerShell

```powershell
.\build.ps1
.\run.ps1
```

## Run From Command Prompt

```bat
build.bat
run.bat
```

## Notes

- Press `Start Game` before clicking the board.
- Starting a new game resets the board and AI settings.
- Difficulty levels control the AI search depth:
  - `Easy`: depth 1
  - `Normal`: depth 4
  - `Hard`: depth 9
