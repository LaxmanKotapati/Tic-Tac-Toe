public class TicTacToe {

    // Method to check winner
    public static char checkWinner(char[][] board) {
        int n = board.length;

        // Check rows
        for (int i = 0; i < n; i++) {
            if (board[i][0] != '-' &&
                    board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2]) {
                return board[i][0];
            }
        }

        // Check columns
        for (int j = 0; j < n; j++) {
            if (board[0][j] != '-' &&
                    board[0][j] == board[1][j] &&
                    board[1][j] == board[2][j]) {
                return board[0][j];
            }
        }

        // Check main diagonal
        if (board[0][0] != '-' &&
                board[0][0] == board[1][1] &&
                board[1][1] == board[2][2]) {
            return board[0][0];
        }

        // Check anti-diagonal
        if (board[0][2] != '-' &&
                board[0][2] == board[1][1] &&
                board[1][1] == board[2][0]) {
            return board[0][2];
        }

        // No winner
        return '-';
    }

    // Example usage
    public static void main(String[] args) {
        char[][] board = {
                {'X', 'O', 'X'},
                {'O', 'X', 'O'},
                {'O', 'X', 'X'}
        };

        char winner = checkWinner(board);

        if (winner != '-') {
            System.out.println("Winner is: " + winner);
        } else {
            System.out.println("No winner yet.");
        }
    }
}