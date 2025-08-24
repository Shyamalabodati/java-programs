public class SubarraySum {
    public static void printSubarraySums(int[] arr) {
        int n = arr.length;
        for (int start = 0; start < n; start++) {
            int sum = 0; // reset sum for each starting index
            for (int end = start; end < n; end++) {
                sum += arr[end]; // add next element to sum
                System.out.println("Subarray from index " + start + " to " + end +
                                   " => Sum = " + sum);
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        printSubarraySums(arr);
    }
}
