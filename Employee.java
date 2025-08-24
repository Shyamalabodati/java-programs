// Parent class
class Employee {
    String name;
    int salary;

    // Constructor
    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

// Child class
class Developer extends Employee {
    String programmingLanguage;

    // Constructor
    Developer(String name, int salary, String programmingLanguage) {
        super(name, salary); // Call parent constructor
        this.programmingLanguage = programmingLanguage;
    }

    // Overridden method
    @Override
    void displayDetails() {
        super.displayDetails(); // Call parent method
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

// Main class
public class Job {
    public static void main(String[] args) {
        Developer obj = new Developer("Shyamala", 30000, "Python");
        obj.displayDetails();
    }
}
