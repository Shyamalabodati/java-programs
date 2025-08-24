public class MaxString {
    public static void main(String[] args) {
        String str = "java is a programming";
        String[] words = str.split(" "); // split sentence into words

        String longest = "";
        int max = 0;

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > max) {
                max = words[i].length();
                longest = words[i];
            }
        }

        System.out.println("Longest word: " + longest);
        System.out.println("Length: " + max);
    }
}
