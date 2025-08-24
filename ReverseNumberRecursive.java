public class ReverseNumberRecursive {
    static int reverse = 0;

    public static void reverseNumber(int number) {
        if (number == 0) {
            return;
        }

        int digit = number % 10;
        reverse = reverse * 10 + digit;
        reverseNumber(number / 10);
    }

    public static void main(String[] args) {
        int number = 1234;
        reverseNumber(number);
        System.out.println("Reversed number: " + reverse); // Output: 4321
    }
}
 {
    
}
