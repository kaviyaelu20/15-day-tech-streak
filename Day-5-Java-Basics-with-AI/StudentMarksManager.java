
import java.util.Scanner;

public class StudentMarksManager {

    // Method to accept valid marks
    public static int getMarks(Scanner sc, String subject) {

        int marks;

        while (true) {
            System.out.print("Enter " + subject + " marks: ");

            if (sc.hasNextInt()) {
                marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    return marks;
                } else {
                    System.out.println("Marks must be between 0 and 100.");
                }

            } else {
                System.out.println("Please enter a valid number.");
                sc.next();
            }
        }
    }

    // Method to calculate grade
    public static String calculateGrade(double average) {

        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.println("\n================================");
            System.out.println("       STUDENT MARKS MANAGER");
            System.out.println("================================");

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int mark1 = getMarks(sc, "Subject 1");
            int mark2 = getMarks(sc, "Subject 2");
            int mark3 = getMarks(sc, "Subject 3");

            // Clear leftover newline
            sc.nextLine();

            // Calculate total and average
            int total = mark1 + mark2 + mark3;
            double average = total / 3.0;

            // Calculate grade
            String grade = calculateGrade(average);

            // Display student result
            System.out.println("\n--------- STUDENT RESULT ---------");
            System.out.println("Student Name: " + name);
            System.out.println("Total Marks: " + total + "/300");
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Grade: " + grade);
            System.out.println("----------------------------------");

            System.out.print("\nDo you want to enter another student? (yes/no): ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\nThank you for using Student Marks Manager!");

        sc.close();
    }
}
