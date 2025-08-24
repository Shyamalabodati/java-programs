
    import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: Number of tables to print
        System.out.print("Enter the number to generate multiplication table: ");
        int num = scanner.nextInt();

        // Input: Range up to which multiplication is needed
        System.out.print("Enter the range for the table: ");
        int range = scanner.nextInt();

        // Outer loop for each number from 1 to num
        for (int i = 1; i <= num; i++) {
            System.out.println("Multiplication Table for " + i + ":");
            
            // Inner loop for multiplying from 1 to range
            for (int j = 1; j <= range; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println(); // Line break for better readability
        }

        scanner.close();
    }


}
