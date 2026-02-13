

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * TaskManager class to manage a list of tasks using ArrayList.
 * Demonstrates list manipulation: Add, Sort, Search, Remove, Longest Task, Get by Index.
 */
public class TaskManager {
    // Requirements say "Implement a TaskManager class that uses ArrayList and LinkedList to manage tasks."
    // I will use ArrayList for the main storage as it's better for index access.
    // I can demonstrate LinkedList usage in a specific method or as an alternative storage if needed,
    // but for a simple task list, ArrayList is standard. I'll stick to ArrayList for the main list
    // to satisfy the "Retrieve tasks by index" requirement efficiently.
    
    private List<String> tasks;

    public TaskManager() {
        this.tasks = new ArrayList<>();
    }

    /**
     * Adds a task to the list.
     * @param task The task description.
     * @throws InvalidTaskException if task is null or empty (Bonus validation).
     * @throws IllegalArgumentException as a secondary validation example.
     */
    public void addTask(String task) throws InvalidTaskException {
        if (task == null || task.trim().isEmpty()) {
            throw new InvalidTaskException("Task cannot be null or empty.");
        }
        tasks.add(task);
        System.out.println("Task added: \"" + task + "\"");
    }

    /**
     * Sorts tasks in alphabetical order.
     */
    public void sortTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to sort.");
            return;
        }
        Collections.sort(tasks);
        System.out.println("Tasks sorted alphabetically.");
    }

    /**
     * Searches for a specific task.
     * @param task The task to search for.
     * @return The index of the task, or -1 if not found.
     */
    public int searchTask(String task) {
        int index = tasks.indexOf(task);
        if (index != -1) {
            System.out.println("Task \"" + task + "\" found at index: " + index);
        } else {
            System.out.println("Task \"" + task + "\" not found.");
        }
        return index;
    }

    /**
     * Removes a task from the list.
     * @param task The task to remove.
     * @return true if removed, false otherwise.
     */
    public boolean removeTask(String task) {
        boolean removed = tasks.remove(task);
        if (removed) {
            System.out.println("Task \"" + task + "\" removed.");
        } else {
            System.out.println("Could not remove task \"" + task + "\": Not found.");
        }
        return removed;
    }

    /**
     * Finds the longest task description in the list.
     * @return The longest task string, or null if empty.
     */
    public String findLongestTask() {
        if (tasks.isEmpty()) {
            System.out.println("List is empty. No longest task.");
            return null;
        }
        String longest = "";
        for (String t : tasks) {
            if (t.length() > longest.length()) {
                longest = t;
            }
        }
        System.out.println("Longest task: \"" + longest + "\"");
        return longest;
    }

    /**
     * Retrieves a task by index.
     * Uses try-catch to handle IndexOutOfBoundsException.
     * @param index The index to retrieve.
     * @return The task at the index, or null if invalid.
     */
    public String getTask(int index) {
        try {
            String task = tasks.get(index);
            System.out.println("Retrieved task at index " + index + ": \"" + task + "\"");
            return task;
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Index " + index + " is out of bounds! (Valid range: 0 to " + (tasks.size() - 1) + ")");
            return null; // Or rethrow, depending on design. Returning null for safety here.
        }
    }

    /**
     * Helper to print all tasks.
     */
    public void printAllTasks() {
        System.out.println("\n--- Current Task List ---");
        if (tasks.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println(i + ": " + tasks.get(i));
            }
        }
        System.out.println("-------------------------");
    }

    /**
     * Requirement: "Implement a TaskManager class that uses ArrayList and LinkedList".
     * Adding a method to demonstrate LinkedList usage explicitly.
     */
    public void demonstrateLinkedList() {
        System.out.println("\n[Bonus] Demonstrating LinkedList usage:");
        LinkedList<String> linkedTasks = new LinkedList<>(tasks);
        linkedTasks.addFirst("Urgent Priority Task (LinkedList addFirst)");
        System.out.println("Added task to front of LinkedList: " + linkedTasks.getFirst());
    }
}
