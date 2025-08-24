import java.util.Arrays;

public class copy {
      public static void main(String[] args) {
        int[] arr = {10, 45, 2, 99, 32};
       int[] newarr=Arrays.copyOf(arr, 5);

for(int i=0;i<newarr.length;i++){
    System.out.println(newarr[i]);
         }
      }
    }
