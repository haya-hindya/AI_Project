package ai;

import game.Board;
import game.GameState;

public class MLEvaluation implements EvaluationFunction {

    private double[] weights;

    public MLEvaluation(double[] weights) {
        this.weights = weights;
    }

    @Override
    public int evaluate(Board board) {

        if (GameState.isWin(board, 'X')) return 100;
        if (GameState.isWin(board, 'O')) return -100;

        double[] f = extractFeatures(board);

        double score = 0;
        for (int i = 0; i < weights.length; i++) {
            score += weights[i] * f[i];
        }

        return (int) score;
    }

    private double[] extractFeatures(Board board) {

        char[][] b = board.getBoard();
        double[] f = new double[6];

        int xCount = 0, oCount = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (b[i][j] == 'X') xCount++;
                if (b[i][j] == 'O') oCount++;
            }
        }

        f[0] = xCount;
        f[1] = oCount;

        // X close to win
        f[2] = countNearWins(b, 'X');
        // O close to win
        f[3] = countNearWins(b, 'O');

        // Center
        f[4] = (b[1][1] == 'X') ? 1 : 0;

        // Corners
        int corners = 0;
        int[][] c = {{0,0},{0,2},{2,0},{2,2}};
        for (int[] pos : c) {
            if (b[pos[0]][pos[1]] == 'X')
                corners++;
        }
        f[5] = corners;

        return f;
    }

    private int countNearWins(char[][] b, char p) {
        int count = 0;

        if (lineNear(b, p, 0,0,0,1,0,2)) count++;
        if (lineNear(b, p, 1,0,1,1,1,2)) count++;
        if (lineNear(b, p, 2,0,2,1,2,2)) count++;

        if (lineNear(b, p, 0,0,1,0,2,0)) count++;
        if (lineNear(b, p, 0,1,1,1,2,1)) count++;
        if (lineNear(b, p, 0,2,1,2,2,2)) count++;

        if (lineNear(b, p, 0,0,1,1,2,2)) count++;
        if (lineNear(b, p, 0,2,1,1,2,0)) count++;

        return count;
    }

    private boolean lineNear(char[][] b, char p,
                             int r1,int c1,
                             int r2,int c2,
                             int r3,int c3) {

        int pCount = 0;
        int empty = 0;

        char[] line = {
                b[r1][c1], b[r2][c2], b[r3][c3]
        };

        for (char cell : line) {
            if (cell == p) pCount++;
            if (cell == ' ') empty++;
        }

        return pCount == 2 && empty == 1;
    }
}
