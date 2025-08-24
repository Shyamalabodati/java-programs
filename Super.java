class SubSuper {
    int a = 300;

    void display() {
        System.out.println("Value of a: " + a);
    }
}

class Super extends SubSuper {
    int b = 3000;

    void display() {
        super.display();  // Calls parent class method
        System.out.println("Value of b: " + b);
    }
}

public class SuperExample {
    public static void main(String args[]) {
        Super obj = new Super();
        obj.display();
    }
}
