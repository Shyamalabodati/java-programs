import java.util.*;

public class ArrayIntersection {
    public static void main(String[] args) {
        // Example input
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        
        // Create HashSets to store unique elements
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        List<Integer> result = new ArrayList<>();
        
        // Add all elements from nums1 to set1
        for (int num : nums1) {
            set1.add(num);
        }
        
        // Add all elements from nums2 to set2
        for (int num : nums2) {
            set2.add(num);
        }
        
        // Find the intersection of set1 and set2
        for (int num : set1) {
            if (set2.contains(num)) {
                result.add(num);  // Add the intersecting element to the result list
            }
        }
        
        // Output the result
        System.out.println(result);  // Output: [2]
    }
}
