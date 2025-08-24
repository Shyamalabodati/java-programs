public class sort {
    public static void main(String[] args) {
        int[] arr={34,65,10,3,45};
     
        int temp=0;
     
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[i]){
                    temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                System.out.println("sorted arr is:");   
                for(int num:arr){
                    System.out.print(num+" ");   
                }
            
                }
            }
        }
    }
}