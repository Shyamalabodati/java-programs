import java.util.Arrays;
import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];

        // Input elements
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }

        // Calculate sum
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        // Output
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Sum of array elements: " + sum);

        in.close();
    }
}


