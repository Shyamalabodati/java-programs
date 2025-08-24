import java.util.Arrays;

public class Anagrams {
    public static void main(String[] args) {
        String str1 = "shyamala";
        String str2 = "shyamala";

        // Step 1: Clean strings
        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();

        // Step 2: If lengths don't match, not anagram
        if (str1.length() != str2.length()) {
            System.out.println("Given strings are NOT anagrams: " + str1 + " " + str2);
        } else {
            // Step 3: Convert to char array and sort
            char[] arr1 = str1.toCharArray();
            char[] arr2 = str2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            // Step 4: Compare
            if (Arrays.equals(arr1, arr2)) {
                System.out.println("Given strings ARE anagrams: " + str1 + " " + str2);
            } else {
                System.out.println("Given strings are NOT anagrams: " + str1 + " " + str2);
            }
        }
    }
}
