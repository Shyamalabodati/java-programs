
import java.util.Scanner;
    public class duplicate {
    public static void main(String[] args) {
        int[] arr={34,34,3,45,3,45};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[j] == arr[i]){
                  
              System.out.println("duplicate element is:" +arr[i]); 
                }
            
                }
            }
        }
    }

