public class sorted {
    public static void main(String[] args) {
        int [] arr={{5, 3, 4, 2, 1};
        for  (int i=0;i<arr.length-1;i++){
            if(arr[i]<arr[i+1]){
            arr[i+1]++;
            System.out.println("upadted array:" +arr[i]);
        }
    }
}
}