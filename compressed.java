public public class SimpleCompressor {
    public static void main(String[] args) {
        String str = "aaabbccccd";
        String compressed = "";

        int count = 1;

        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                compressed = compressed + str.charAt(i) + count;
                count = 1; // reset for next character
            }
        }

        // Add last character and its count
        compressed = compressed + str.charAt(str.length() - 1) + count;

        // Check if compressed string is shorter
        if (compressed.length() < str.length()) {
            System.out.println("Compressed String: " + compressed);
        } else {
            System.out.println("Compressed String: " + str);
        }
    }
}
 {
    
}
