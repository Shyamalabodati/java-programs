public class swap {
    public static void main(String[] args) {
        int a=20;
        int b=30;
    {
        a = a + b; // a becomes 50
        b = a - b; // b becomes 20 (original value of a)
        a = a - b; // a becomes 30 (original value of b)
{
    System.out.println("the value of a is:"+a);
    System.out.println("the value of b is:"+b);
}
}
}
}