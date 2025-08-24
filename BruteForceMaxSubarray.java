import java.util.*;

public class BruteForceMaxSubarray {
    public static List<Integer> maxSubarraysBrute(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i <= arr.length - k; i++) {
            int max = arr[i];
            for (int j = i + 1; j < i + k; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                }
            }
            result.add(max);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        List<Integer> output = maxSubarraysBrute(arr, k);
        System.out.println("Brute-force max of subarrays: " + output);
    }
}

