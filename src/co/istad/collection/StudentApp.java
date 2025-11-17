package co.istad.collection;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Student> studentList = new ArrayList<>();

        // For testing, adding some students initially
        studentList.add(new Student("S-001", "Samnang", "Male", 85.5, true));
        studentList.add(new Student("S-002", "Bunlong", "Male", 90.0, false));

        int option;
        do {
            // Display menu options
            System.out.println("\n==============================");
            System.out.println("   Student Management System");
            System.out.println("==============================");
            System.out.println("1. List students");
            System.out.println("2. Search student");
            System.out.println("3. Add new student");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("0. Exit");
            System.out.print("👉 Choose an option: ");

            // Validate input
            option = input.nextInt();

            // Handle user choice with a switch-case
            switch (option) {
                case 1 -> listStudents(studentList);  // Call listStudents when option 1 is chosen
                case 2 -> SearchStudent.searchStudent(studentList, input);
                case 3 -> StudentAdd.addStudent(studentList, input);
                case 4 -> updateStudent(studentList, input);
                case 5 -> DeleteStudent.deleteStudent(studentList, input);
                case 0 -> System.out.println("👋 Exiting...");
                default -> System.out.println("❌ Invalid option! Please try again.");
            }

        } while (option != 0); // Continue until user chooses to exit
    }

    // Method to list all students in a table format
    private static void listStudents(List<Student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("📭 No students found!");
            return;
        }

        // Using Table to format output neatly
        Table table = new Table(5, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("ID");
        table.addCell("NAME");
        table.addCell("GENDER");
        table.addCell("SCORE");
        table.addCell("STATUS");

        // Loop through studentList and add each student to the table
        for (Student s : studentList) {
            table.addCell(s.getId());
            table.addCell(s.getName());
            table.addCell(s.getGender());
            table.addCell(String.valueOf(s.getScore()));
            table.addCell(s.getStatus() ? "Active" : "Inactive");
        }

        // Print the formatted table
        System.out.println(table.render());
    }

    // Method to update student information based on their ID
    private static void updateStudent(List<Student> studentList, Scanner input) {
        input.nextLine(); // Clear buffer
        System.out.print("Enter student ID to update: ");
        String id = input.nextLine().trim();

        // Find the student by ID
        Student target = null;
        for (Student s : studentList) {
            if (s.getId().equalsIgnoreCase(id)) {
                target = s;
                break;
            }
        }

        // If student not found, show error message
        if (target == null) {
            System.out.println("❌ Student not found!");
            return;
        }

        // Allow updating the student details
        System.out.print("Enter new name (current: " + target.getName() + "): ");
        String name = input.nextLine();
        if (!name.isEmpty()) target.setName(name);

        System.out.print("Enter new gender (current: " + target.getGender() + "): ");
        String gender = input.nextLine();
        if (!gender.isEmpty()) target.setGender(gender);

        System.out.print("Enter new score (current: " + target.getScore() + "): ");
        String scoreInput = input.nextLine();
        if (!scoreInput.isEmpty()) {
            try {
                double score = Double.parseDouble(scoreInput);
                target.setScore(score);
            } catch (Exception e) {
                System.out.println("❌ Invalid score format!");
            }
        }

        System.out.print("Enter new status (true/false) (current: " + target.getStatus() + "): ");
        String status = input.nextLine();
        if (!status.isEmpty()) target.setStatus(Boolean.parseBoolean(status));

        System.out.println("✅ Student updated successfully!");
    }
}
