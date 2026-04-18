package ai;

import game.Board;
import game.GameState;

public class HeuristicEvaluation implements EvaluationFunction {

    @Override
    public int evaluate(Board board) {

        if (GameState.isWin(board, 'X')) return 100;
        if (GameState.isWin(board, 'O')) return -100;

        int score = 0;

        char[][] b = board.getBoard();

        // Center
        if (b[1][1] == 'X') score += 3;
        if (b[1][1] == 'O') score -= 3;

        // Corners
        int[][] corners = {{0,0},{0,2},{2,0},{2,2}};
        for (int[] c : corners) {
            if (b[c[0]][c[1]] == 'X') score += 1;
            if (b[c[0]][c[1]] == 'O') score -= 1;
        }

        // Lines
        score += evaluateLine(b, 0,0, 0,1, 0,2);
        score += evaluateLine(b, 1,0, 1,1, 1,2);
        score += evaluateLine(b, 2,0, 2,1, 2,2);

        score += evaluateLine(b, 0,0, 1,0, 2,0);
        score += evaluateLine(b, 0,1, 1,1, 2,1);
        score += evaluateLine(b, 0,2, 1,2, 2,2);

        score += evaluateLine(b, 0,0, 1,1, 2,2);
        score += evaluateLine(b, 0,2, 1,1, 2,0);

        return score;
    }

    private int evaluateLine(char[][] b,
                             int r1,int c1,
                             int r2,int c2,
                             int r3,int c3) {

        int x = 0, o = 0;

        if (b[r1][c1] == 'X') x++;
        if (b[r2][c2] == 'X') x++;
        if (b[r3][c3] == 'X') x++;

        if (b[r1][c1] == 'O') o++;
        if (b[r2][c2] == 'O') o++;
        if (b[r3][c3] == 'O') o++;

        if (x > 0 && o > 0) return 0;

        if (x == 2 && o == 0) return 10;
        if (x == 1 && o == 0) return 1;
        if (o == 2 && x == 0) return -10;
        if (o == 1 && x == 0) return -1;

        return 0;
    }
}
