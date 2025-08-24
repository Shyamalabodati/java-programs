
    import java.util.Scanner;

public class CircleArea {
    // Static method to calculate area of circle
    public static double calculateArea(double radius) {
        return Math.PI * radius * radius;  // Using Math.PI for accuracy
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input radius from user
        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();

        // Calling the method
        double area = calculateArea(radius);

        // Output the result
        System.out.println("The area of the circle is: " + area);
        
        scanner.close();
    }
}


