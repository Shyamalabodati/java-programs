public import java.util.*;

public class LongestSubstring {
    import java.util.Scanner;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            String current = "";

            for (int j = i; j < s.length(); j++) {
                char ch = s.charAt(j);

                if (current.indexOf(ch) != -1) {
                    break; // character already in substring
                }

                current += ch; // append current character

                if (current.length() > maxLen) {
                    maxLen = current.length();
                }
            }
        }

        System.out.println("Longest length: " + maxLen);
    }
}
