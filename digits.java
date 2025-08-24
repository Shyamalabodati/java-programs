public class digits {
public static void main(String[] args) {
    int a =123456789,r,sum =0;
while(a>0)
{
r=a%10;
sum=sum+r;
a=a/10;
}
System.out.println(sum);
}
    
}
