public class WrapperDemo {
    public static void main(String[] args) {
        int a = 10;

        // int to Integer (Boxing)
        Integer obj = Integer.valueOf(a);
        System.out.println("Boxed: " + obj);

        // Integer to int (Unboxing)
        int b = obj.intValue();
        System.out.println("Unboxed: " + b);
    }
}

