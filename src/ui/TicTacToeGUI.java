package ui;

import ai.*;
import game.*;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TicTacToeGUI extends Application {

    private Board board = new Board();
    private final char human = 'O';
    private final char aiPlayer = 'X';

    private AlphaBeta ai;

    private final Button[][] buttons = new Button[3][3];
    private Label statusLabel;

    @Override
    public void start(Stage stage) {

        ChoiceBox<String> difficulty = new ChoiceBox<>();
        difficulty.getItems().addAll("Easy", "Normal", "Hard");
        difficulty.setValue("Normal");

        ChoiceBox<String> evalChoice = new ChoiceBox<>();
        evalChoice.getItems().addAll("Heuristic", "ML");
        evalChoice.setValue("Heuristic");

        Button startBtn = new Button("Start Game");
        statusLabel = new Label("Choose settings, then press Start Game.");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Button b = new Button("");
                b.setPrefSize(100,100);
                final int r = i, c = j;
                b.setOnAction(e -> handleHumanMove(r, c));
                buttons[i][j] = b;
                grid.add(b, j, i);
            }
        }

        startBtn.setOnAction(e -> {
            startNewGame(difficulty.getValue(), evalChoice.getValue());
        });

        VBox root = new VBox(10, difficulty, evalChoice, startBtn, statusLabel, grid);
        root.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(root, 400, 500));
        stage.setTitle("Tic Tac Toe AI");
        stage.show();
    }

    private void handleHumanMove(int r, int c) {
        if (ai == null) {
            statusLabel.setText("Press Start Game first.");
            return;
        }

        if (board.getCell(r,c) != ' ' || GameState.isTerminal(board))
            return;

        board.makeMove(new Move(r,c), human);
        buttons[r][c].setText(String.valueOf(human));

        if (GameState.isWin(board, human)) {
            statusLabel.setText("You win!");
            return;
        }

        if (GameState.isDraw(board)) {
            statusLabel.setText("Draw!");
            return;
        }

        Move aiMove = ai.findBestMove(board, aiPlayer);
        if (aiMove != null) {
            board.makeMove(aiMove, aiPlayer);
            buttons[aiMove.row][aiMove.col].setText(String.valueOf(aiPlayer));
        }

        if (GameState.isWin(board, aiPlayer)) {
            statusLabel.setText("AI wins!");
        } else if (GameState.isDraw(board)) {
            statusLabel.setText("Draw!");
        } else {
            statusLabel.setText("Your turn.");
        }
    }

    private void startNewGame(String difficultyValue, String evalValue) {
        board = new Board();
        clearButtons();

        int depth = switch (difficultyValue) {
            case "Easy" -> 1;
            case "Hard" -> 9;
            default -> 4;
        };

        EvaluationFunction eval =
                "Heuristic".equals(evalValue)
                        ? new HeuristicEvaluation()
                        : new MLEvaluation(new double[]{1, -1, 5, -5, 3, 2});

        ai = new AlphaBeta(depth, eval);
        statusLabel.setText("Game started. Your turn.");
    }

    private void clearButtons() {
        for (Button[] row : buttons) {
            for (Button button : row) {
                button.setText("");
            }
        }
    }
}

