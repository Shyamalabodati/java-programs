import java.util.Scanner;

public class CGPACalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input marks for three subjects
        System.out.print("Enter marks for Subject 1 (out of 100): ");
        double subject1 = scanner.nextDouble();

        System.out.print("Enter marks for Subject 2 (out of 100): ");
        double subject2 = scanner.nextDouble();

        System.out.print("Enter marks for Subject 3 (out of 100): ");
        double subject3 = scanner.nextDouble();

        // Calculate total percentage
        double totalMarks = subject1 + subject2 + subject3;
        double percentage = (totalMarks / 300) * 100; // Since each subject is out of 100

        // Convert percentage to CGPA (using standard 9.5 conversion factor)
        double cgpa = percentage / 9.5;

        // Display results
        System.out.printf("Total Percentage: %.2f%%\n", percentage);
        System.out.printf("Equivalent CGPA: %.2f\n", cgpa);

        scanner.close();
    }
}

    
     
66

