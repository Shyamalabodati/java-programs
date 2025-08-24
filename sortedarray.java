public class CheckSortedTwoPointer {
    public static boolean isSorted(int[] arr) {
        int left = 0;
        int right = 1;

        while (right < arr.length) {
            if (arr[left] > arr[right]) {
                return false; // Not sorted
            }
            left++;
            right++;
        }

        return true; // All pairs are in order
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};  // Try changing this to test
        boolean result = isSorted(arr);

        System.out.println("Is the array sorted? " + result);
    }
}
