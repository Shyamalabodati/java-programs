import java.util.Scanner;

public class basics2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // ✅ Corrected 'Scanner'
        int a = sc.nextInt();
        String str1 = sc.next();
       System.out.println("number is: " + a);
           System.out.println("string is: " + str1);
    }
}
