import java.util.Random;

public class TicTacToeRandomMove {

    // Print board
    public static void printBoard(char[] board) {
        System.out.println(board[1] + " | " + board[2] + " | " + board[3]);
        System.out.println("--+---+--");
        System.out.println(board[4] + " | " + board[5] + " | " + board[6]);
        System.out.println("--+---+--");
        System.out.println(board[7] + " | " + board[8] + " | " + board[9]);
    }

    // Check if move is valid
    public static boolean isValidMove(char[] board, int pos) {
        return pos >= 1 && pos <= 9 && board[pos] == ' ';
    }

    // Computer random move
    public static void computerMove(char[] board, char symbol) {
        Random rand = new Random();
        int pos;

        do {
            pos = rand.nextInt(9) + 1; // generates 1–9
        } while (!isValidMove(board, pos));

        board[pos] = symbol;
        System.out.println("Computer placed '" + symbol + "' at position " + pos);
    }

    public static void main(String[] args) {

        // Initialize board
        char[] board = new char[10];
        for (int i = 1; i <= 9; i++) {
            board[i] = ' ';
        }

        char computerSymbol = 'O';

        System.out.println("Initial Board:");
        printBoard(board);

        // Computer makes random move
        computerMove(board, computerSymbol);

        System.out.println("Board after computer move:");
        printBoard(board);
    }
}