public class reversed {
    public static void main(String[] args) {
        String str = "Java is super Cool and tricky";
        String[] words = str.split(" ");
        String result = "";  // Using String instead of StringBuilder

        for (int i = 0; i < words.length; i++) {
            if (i % 2 == 1) {
                // Reverse the word
                String reversed = new StringBuilder(words[i]).reverse().toString();
                result = result + reversed;
            } else {
                result = result + words[i];
            }

            // Add space after each word except the last
            if (i < words.length - 1) {
                result = result + " ";
            }
        }

        System.out.println(result);
    }
}
