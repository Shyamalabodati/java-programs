public class Subarray {
    public static void main(String[] args) {
        int a[] = {1, 2, 4, 5};
        int n = a.length;

        for (int i = 0; i < n; i++) {         // Start index of subarray
            for (int j = i; j < n; j++) {     // End index of subarray
                for (int k = i; k <= j; k++) { // Print from i to j
                    System.out.print(a[k] + " ");
                }
                System.out.println(); // New line after each subarray
            }
        }
    }
}
