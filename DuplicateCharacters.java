import java.util.Scanner;

public class DuplicateCharacters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input from the user
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        // Convert the string to lowercase to handle case insensitivity
        str = str.toLowerCase();

        // Convert the string to a character array
        char[] charArray = str.toCharArray();

        System.out.println("Duplicate characters in the string:");

        // Outer loop to pick each character
        for (int i = 0; i < charArray.length; i++) {
            int count = 1;

            // Skip already checked characters or spaces
            if (charArray[i] == ' ' || charArray[i] == '0') {
                continue;
            }

            // Inner loop to compare the current character with the rest
            for (int j = i + 1; j < charArray.length; j++) {
                if (charArray[i] == charArray[j]) {
                    count++;
                    // Mark the character as counted by setting it to '0'
                    charArray[j] = '0';
                }
            }

            // Print only if the character appears more than once
            if (count > 1) {
                System.out.println(charArray[i] + " appears " + count + " times");
            }
        }

        scanner.close();
    }
}

}
