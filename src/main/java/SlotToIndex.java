import java.util.Scanner;

public class SlotToIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int slot = sc.nextInt();

        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        System.out.println("Row: " + row);
        System.out.println("Column: " + col);
    }
}