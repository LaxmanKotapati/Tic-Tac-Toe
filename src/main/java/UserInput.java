import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int slot;

        System.out.print("Enter slot (1-9): ");
        slot = sc.nextInt();

        System.out.println("Selected slot: " + slot);
    }
}