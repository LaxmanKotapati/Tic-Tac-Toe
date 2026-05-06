import java.util.Scanner;

public class TicTacToe {

    // Method to print the board
    public static void printBoard(char[] board) {
        System.out.println(board[1] + " | " + board[2] + " | " + board[3]);
        System.out.println("--+---+--");
        System.out.println(board[4] + " | " + board[5] + " | " + board[6]);
        System.out.println("--+---+--");
        System.out.println(board[7] + " | " + board[8] + " | " + board[9]);
    }

    // Method to place move
    public static boolean placeMove(char[] board, int position, char symbol) {
        if (position < 1 || position > 9) {
            System.out.println("Invalid position!");
            return false;
        }

        if (board[position] == ' ') {
            board[position] = symbol;
            return true;
        } else {
            System.out.println("Cell already occupied!");
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Board initialization (index 1–9 used)
        char[] board = new char[10];
        for (int i = 1; i <= 9; i++) {
            board[i] = ' ';
        }

        char playerSymbol = 'X';

        // Display empty board
        System.out.println("Initial Board:");
        printBoard(board);

        // Take input
        System.out.print("Enter position (1-9): ");
        int pos = sc.nextInt();

        // Place move
        if (placeMove(board, pos, playerSymbol)) {
            System.out.println("Board after move:");
            printBoard(board);
        }

        sc.close();
    }
}
