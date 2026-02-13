

import java.util.Scanner;

/**
 * Main class to test the TaskManager.
 * Tests valid inputs, invalid inputs, and exception handling.
 */
public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== TaskManager Test Suite ===\n");

        // 1. Add Tasks (Valid)
        System.out.println("--- Testing Add Task (Valid) ---");
        try {
            manager.addTask("Buy Groceries");
            manager.addTask("Walk the dog");
            manager.addTask("Complete Java Assignment");
            manager.addTask("Call Mom");
        } catch (InvalidTaskException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        manager.printAllTasks();

        // 2. Add Task (Invalid - Empty/Null) -> Bonus: Custom Exception
        System.out.println("\n--- Testing Add Task (Invalid) - Expecting Exception ---");
        try {
            manager.addTask(""); // Should throw InvalidTaskException
        } catch (InvalidTaskException e) {
            System.out.println("CAUGHT EXPECTED BONUS EXCEPTION: " + e.getMessage());
        }

        // 3. Sort Tasks
        System.out.println("\n--- Testing Sort Tasks ---");
        manager.sortTasks();
        manager.printAllTasks();

        // 4. Search Task
        System.out.println("\n--- Testing Search Task ---");
        manager.searchTask("Walk the dog"); // Should be found
        manager.searchTask("Fly to Mars");  // Should not be found

        // 5. Find Longest Task
        System.out.println("\n--- Testing Longest Task ---");
        manager.findLongestTask();

        // 6. Get Task by Index (Valid)
        System.out.println("\n--- Testing Get Task by Index (Valid) ---");
        manager.getTask(1);

        // 7. Get Task by Index (Invalid) -> Expecting handled IndexOutOfBoundsException
        System.out.println("\n--- Testing Get Task by Index (Invalid) ---");
        manager.getTask(100); // Should print error message

        // 8. Remove Task
        System.out.println("\n--- Testing Remove Task ---");
        manager.removeTask("Buy Groceries");
        manager.printAllTasks();

        // Bonus: LinkedList Usage
        manager.demonstrateLinkedList();

        System.out.println("\n=== Test Suite Completed ===");
        scanner.close();
    }
}
