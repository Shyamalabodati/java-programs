public class zeros {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        int[] result = new int[arr.length];
        int a = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                result[a] = arr[i];
                a++;
            }
        }

        // Remaining elements are already 0 by default in the array

        // Print the result
        System.out.print("Array after moving zeros: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
 {
    
}
