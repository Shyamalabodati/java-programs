import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int i=1, fact=1;
        System.out.println("enter a number:");
         int num =sc.nextInt();
        while(i<=num){
            System.out.println(i);
            fact=fact*i;
            i++;
        }
        System.out.println(fact);
        }

    }

