package ai;

import game.Board;
import game.GameState;
import game.Move;

public class AlphaBeta {

    private int maxDepth;
    private EvaluationFunction eval;

    public AlphaBeta(int maxDepth, EvaluationFunction eval) {
        this.maxDepth = maxDepth;
        this.eval = eval;
    }

    public Move findBestMove(Board board, char aiPlayer) {
        int bestValue = Integer.MIN_VALUE;
        Move bestMove = null;

        for (Move move : board.getLegalMoves()) {
            board.makeMove(move, aiPlayer);
            int value = alphaBeta(board, maxDepth - 1,
                    Integer.MIN_VALUE, Integer.MAX_VALUE,
                    false, aiPlayer);
            board.undoMove(move);

            if (value > bestValue) {
                bestValue = value;
                bestMove = move;
            }
        }
        return bestMove;
    }

    private int alphaBeta(Board board, int depth, int alpha, int beta,
                          boolean maximizing, char aiPlayer) {

        char opponent = (aiPlayer == 'X') ? 'O' : 'X';

        if (depth == 0 || GameState.isTerminal(board)) {
            return eval.evaluate(board);
        }

        if (maximizing) {
            int maxEval = Integer.MIN_VALUE;
            for (Move move : board.getLegalMoves()) {
                board.makeMove(move, aiPlayer);
                int evalValue = alphaBeta(board, depth - 1,
                        alpha, beta, false, aiPlayer);
                board.undoMove(move);
                maxEval = Math.max(maxEval, evalValue);
                alpha = Math.max(alpha, evalValue);
                if (beta <= alpha)
                    break;
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (Move move : board.getLegalMoves()) {
                board.makeMove(move, opponent);
                int evalValue = alphaBeta(board, depth - 1,
                        alpha, beta, true, aiPlayer);
                board.undoMove(move);
                minEval = Math.min(minEval, evalValue);
                beta = Math.min(beta, evalValue);
                if (beta <= alpha)
                    break;
            }
            return minEval;
        }
    }
}
