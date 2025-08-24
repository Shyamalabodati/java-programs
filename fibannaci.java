import java.util.Scanner;

public class fibannaci {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int n = scanner.nextInt();
        int first=0;int second =1;
      
        int next;
        for(int i=1;i<=n;i++){
            next = first + second;  // Next term is the sum of previous two
            System.out.print(next + " ");
            first = second;  // Update first
            second = next;   // Update second
        }
    }
}