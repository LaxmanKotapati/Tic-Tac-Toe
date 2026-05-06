class TicTacToe {

    // Function to check if there is a winner
    public static boolean hasWinner(char[][] board) {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != '-' && board[i][0] == board[i][1] && board[i][1] == board[i][2])
                return true;

            if (board[0][i] != '-' && board[0][i] == board[1][i] && board[1][i] == board[2][i])
                return true;
        }

        // Check diagonals
        if (board[0][0] != '-' && board[0][0] == board[1][1] && board[1][1] == board[2][2])
            return true;

        if (board[0][2] != '-' && board[0][2] == board[1][1] && board[1][1] == board[2][0])
            return true;

        return false;
    }

    // Function to detect draw condition
    public static boolean isDraw(char[][] board) {
        boolean isBoardFull = true;

        // Check for empty cells
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    isBoardFull = false;
                    break;
                }
            }
        }

        // Draw if board is full and no winner
        return isBoardFull && !hasWinner(board);
    }

    public static void main(String[] args) {
        char[][] board = {
                {'X', 'O', 'X'},
                {'X', 'O', 'O'},
                {'O', 'X', 'X'}
        };

        if (isDraw(board)) {
            System.out.println("Game is a Draw!");
        } else {
            System.out.println("Game is not a Draw.");
        }
    }
}