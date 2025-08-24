public class HighestFrequency {
    public static void main(String[] args) {
        String str = "ssjjsio";
        int[] freq = new int[256]; // ASCII size
        int max = 0;
        char result = ' ';

        // Count frequency of each character
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
            if (freq[str.charAt(i)] > max) {
                max = freq[str.charAt(i)];
                result = str.charAt(i);
            }
        }

        System.out.println("Character with highest frequency: " + result + " (" + max + " times)");
    }
}
