public class minmax {
    public static void main(String[] args) {
    int arr[]={7,2,3,9,5};
        int max=arr[0],min=arr[0];
        for(int num:arr){
           if (num<min)min=num;
           if(num>max)max=num;
        }
           System.out.println("min: "+min);
           System.out.print("max: "+max);
        }

    }

