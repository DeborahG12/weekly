package weekly.second;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

/**
 * Manages the list of students and handles file I/O.
 * 
 * Justification for using ArrayList:
 * We need a Collection that maintains insertion order (or file order) and allows for fast iteration,
 * as we will be frequently looping through the list to display students and calculate statistics.
 * ArrayList provides O(1) access complexity and is generally faster for iteration than LinkedList,
 * making it a suitable choice for this memory-based processing task.
 */
public class StudentManager {
    private List<Student> students;
    private String filename;

    public StudentManager(String filename) {
        this.students = new ArrayList<>();
        this.filename = filename;
    }

    /**
     * Loads student records from the text file.
     */
    public void loadStudents() {
        students.clear(); // Clear existing list before loading
        File file = new File(filename);

        if (!file.exists()) {
            System.out.println("Data file not found. Starting with an empty list.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineCount = 0;
            while ((line = br.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length == 4) {
                        int id = Integer.parseInt(parts[0].trim());
                        String name = parts[1].trim();
                        int age = Integer.parseInt(parts[2].trim());
                        int score = Integer.parseInt(parts[3].trim());

                        students.add(new Student(id, name, age, score));
                        lineCount++;
                    } else {
                        System.out.println("Skipping invalid line format: " + line);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipping line with invalid data type: " + line);
                }
            }
            System.out.println("Loaded " + lineCount + " students from the file.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    /**
     * Saves all updated student records back to the file.
     */
    public void saveStudents() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Student s : students) {
                bw.write(s.toCSV());
                bw.newLine();
            }
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            System.out.println("--- Student List ---");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    public void displayTopStudent() {
        students.stream()
            .max(Comparator.comparingInt(Student::getScore))
            .ifPresentOrElse(
                s -> System.out.println("Top student: " + s.getName() + " (" + s.getScore() + ")"),
                () -> System.out.println("No students found.")
            );
    }

    public void displayLowestStudent() {
        students.stream()
            .min(Comparator.comparingInt(Student::getScore))
            .ifPresentOrElse(
                s -> System.out.println("Lowest student: " + s.getName() + " (" + s.getScore() + ")"),
                () -> System.out.println("No students found.")
            );
    }

    public void displayAverageScore() {
        OptionalDouble average = students.stream()
                .mapToInt(Student::getScore)
                .average();
        
        if (average.isPresent()) {
            System.out.printf("Average score: %.2f%n", average.getAsDouble());
        } else {
            System.out.println("No students to calculate average.");
        }
    }

    public void displayPassedStudents() {
        List<Student> passed = students.stream()
                .filter(s -> s.getScore() >= 60)
                .collect(Collectors.toList());

        System.out.println("--- Passed Students ---");
        if (passed.isEmpty()) {
            System.out.println("None");
        } else {
            passed.forEach(System.out::println);
        }
    }

    public void displayFailedStudents() {
        List<Student> failed = students.stream()
                .filter(s -> s.getScore() < 60)
                .collect(Collectors.toList());

        System.out.println("--- Failed Students ---");
        if (failed.isEmpty()) {
            System.out.println("None");
        } else {
            failed.forEach(System.out::println);
        }
    }

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully.");
    }

    public void updateStudentScore(int id, int newScore) {
        boolean found = false;
        for (Student s : students) {
            if (s.getId() == id) {
                s.setScore(newScore);
                found = true;
                System.out.println("Score updated for student: " + s.getName());
                break;
            }
        }
        if (!found) {
            System.out.println("Student with ID " + id + " not found.");
        }
    }
}
