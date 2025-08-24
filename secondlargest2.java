public class secondlargest2 {
    public static void main (String[] args){
        int[] arr={1,2,3,4,5}
        for(int i=0;i<arr.length;i++);
        for(int j=i+1;i<arr.length-i;j++);
        if(arr[i]>arr[j]){
            System.out.println(arr[j+i]);
        }
    }
}
