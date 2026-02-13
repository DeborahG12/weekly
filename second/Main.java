package weekly.second;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main entry point for the Student Record Management System.
 */
public class Main {
    public static void main(String[] args) {
        // Assuming students.txt is in the same directory or project root
        // Adjust path if running from an IDE with a different working directory
        String filePath = "students.txt"; 
        
        StudentManager manager = new StudentManager(filePath);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Loading data...");
        manager.loadStudents();

        while (running) {
            System.out.println("\n=== Student Record Management System ===");
            System.out.println("1. Display all students");
            System.out.println("2. Display statistics (Top, Lowest, Average)");
            System.out.println("3. Display Passed Students");
            System.out.println("4. Display Failed Students");
            System.out.println("5. Add a new student");
            System.out.println("6. Update student score");
            System.out.println("7. Save and Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        manager.displayAllStudents();
                        break;
                    case 2:
                        manager.displayTopStudent();
                        manager.displayLowestStudent();
                        manager.displayAverageScore();
                        break;
                    case 3:
                        manager.displayPassedStudents();
                        break;
                    case 4:
                        manager.displayFailedStudents();
                        break;
                    case 5:
                        System.out.print("Enter Student ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Age: ");
                        int age = scanner.nextInt();
                        System.out.print("Enter Score: ");
                        int score = scanner.nextInt();
                        manager.addStudent(new Student(id, name, age, score));
                        break;
                    case 6:
                        System.out.print("Enter Student ID to update: ");
                        int updateId = scanner.nextInt();
                        System.out.print("Enter new Score: ");
                        int newScore = scanner.nextInt();
                        manager.updateStudentScore(updateId, newScore);
                        break;
                    case 7:
                        manager.saveStudents();
                        running = false;
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
