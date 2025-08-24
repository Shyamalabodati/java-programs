import java.util.HashMap;

public class PalindromePermutation {

    public static void main(String[] args) {
        String str = "civic";
        
        boolean result = canFormPalindrome(str);
        System.out.println(result);  // Output: true
    }

    public static boolean canFormPalindrome(String str) {
        HashMap<Character, Integer> charCountMap = new HashMap<>();

        // Count the occurrences of each character
        for (char c : str.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Check how many characters have an odd count
        int oddCount = 0;
        for (int count : charCountMap.values()) {
            if (count % 2 != 0) {
                oddCount++;
            }

            // More than one character with an odd count means we can't form a palindrome
            if (oddCount > 1) {
                return false;
            }
        }

        return true;
    }
}
