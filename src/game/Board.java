package game;

import java.util.ArrayList;
import java.util.List;

public class Board {

    private char[][] board;

    public Board() {
        board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public char getCell(int row, int col) {
        return board[row][col];
    }

    public void makeMove(Move move, char player) {
        board[move.row][move.col] = player;
    }

    public void undoMove(Move move) {
        board[move.row][move.col] = ' ';
    }

    public List<Move> getLegalMoves() {
        List<Move> moves = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    moves.add(new Move(i, j));
                }
            }
        }
        return moves;
    }

    public boolean isFull() {
        return getLegalMoves().isEmpty();
    }

    public char[][] getBoard() {
        return board;
    }
}
