public static int findMissingNumber(int n, int[] arr) {
    // Step 1: Calculate the expected sum of numbers from 1 to n
    int expectedSum = n * (n + 1) / 2;

    // Step 2: Calculate the sum of the elements in the array
    int actualSum = 0;
    for (int num : arr) {
        actualSum += num;
    }

    // Step 3: The missing number is the difference between expected and actual sums
    return expectedSum - actualSum;
}
