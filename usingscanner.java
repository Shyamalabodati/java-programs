import java.util.Scanner;
public class usingscanner {
    public static int[] inputoutput(int size,Scanner sc){
        int[]arr=new int[size];
        for(int i=0;i<size;i++){
        arr[i]=sc.nextInt();
        }
        return arr;
}
public static void output(int[]arr){
    for(int i=0;i<arr.length;i++){
    System.out.println(arr[i]);
}
}
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
   System.out.println("enter the size of the elements:");
   int size=sc.nextInt();

System.out.println("enter the elements:");
  int[] arr = inputoutput(size, sc);
          System.out.println("Array elements are:");
        output(arr);
}
}
