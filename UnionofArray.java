import java.util.*;

public class UnionofArray {
    public static void main(String[] args) {
        // Example input
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        
        // Create a HashSet to store the union of both arrays
        HashSet<Integer> set = new HashSet<>();
        
        // Step 1: Add elements from nums1 to the set
        for (int num : nums1) {
            set.add(num);
        }
        
        // Step 2: Add elements from nums2 to the set
        for (int num : nums2) {
            set.add(num);
        }
        
        // Step 3: Convert the set to an array and output the result
        int[] result = new int[set.size()];
        int index = 0;
        for (int num : set) {
            result[index++] = num;
        }
        
        // Output the result
        System.out.println(Arrays.toString(result));  // Output: [1, 2]
    }
}
