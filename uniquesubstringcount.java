
    import java.util.Scanner;
    public class uniquesubstringcount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String s = sc.nextLine();

        System.out.print("Enter the value of k: ");
        int k = sc.nextInt();

        int count = 0;

        for (int i = 0; i <= s.length() - k; i++) {
            String sub = s.substring(i, i + k);

            if (allUnique(sub)) {
                count++;
            }
        }

        System.out.println("Count of substrings with all unique characters: " + count);
    }

    // Helper method to check if all characters in a string are unique
    public static boolean allUnique(String str) {
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            for (int j = i + 1; j < str.length(); j++) {
                if (ch == str.charAt(j)) {
                    return false; // Duplicate found
                }
            }
        }
        return true; // All characters are unique
    }
}

}
