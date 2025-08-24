public class palindrome {
    public static void main(String[] args) {
            String str = "madam";
            String reversed = "";
    
            // Reverse the string
            for (int i = str.length() - 1; i >= 0; i--) {
                reversed += str.charAt(i);
            }
    
            // Compare original with reversed
            if (str.equals(reversed)) {
                System.out.println(true);
            } else {
                System.out.println(false);
            }
        }
    }
    
}
