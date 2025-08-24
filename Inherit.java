// Parent class
class InheritanceBasics{
    String name = "Shyamala";
    int age = 22;

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Child class
class InheritanceBasics2 extends InheritanceBasics {
    String college = "JNTU Hyderabad";

    // Overriding displayInfo method
    void displayInfo() {
        super.displayInfo(); // optional: call parent class method
        System.out.println("College: " + college);
    }
}

// Main class
public class Inherit {
    public static void main(String[] args) {
        InheritanceBasics person = new InheritanceBasics();
        person.displayInfo();

        System.out.println("-----");

        InheritanceBasics2 student = new InheritanceBasics2();
        student.displayInfo();
    }
}
