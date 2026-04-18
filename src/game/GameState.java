package game;

public class GameState {

    public static boolean isWin(Board board, char player) {
        char[][] b = board.getBoard();

        for (int i = 0; i < 3; i++) {
            if (b[i][0] == player && b[i][1] == player && b[i][2] == player)
                return true;
            if (b[0][i] == player && b[1][i] == player && b[2][i] == player)
                return true;
        }

        if (b[0][0] == player && b[1][1] == player && b[2][2] == player)
            return true;
        if (b[0][2] == player && b[1][1] == player && b[2][0] == player)
            return true;

        return false;
    }

    public static boolean isDraw(Board board) {
        return board.isFull()
                && !isWin(board, 'X')
                && !isWin(board, 'O');
    }

    public static boolean isTerminal(Board board) {
        return isWin(board, 'X') || isWin(board, 'O') || isDraw(board);
    }
}
