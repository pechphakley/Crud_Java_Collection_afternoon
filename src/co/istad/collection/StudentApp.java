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

        // Pre-add some students for testing (remove in real program)
        studentList.add(new Student("S-001", "Samnang", "Male", 85.5, true));
        studentList.add(new Student("S-002", "Bunlong", "Male", 90.0, false));

        int option;
        do {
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

            option = input.nextInt();

            switch (option) {
                case 1 -> listStudents(studentList);  // Calls listStudents() when option 1 is chosen
                case 2 -> SearchStudent.searchStudent(studentList, input);
                case 3 -> StudentAdd.addStudent(studentList, input);
                case 4 -> updateStudent(studentList, input);
                case 5 -> DeleteStudent.deleteStudent(studentList, input);
                case 0 -> System.out.println("👋 Exiting...");
                default -> System.out.println("❌ Invalid option!");
            }

        } while (option != 0);
    }

    // Method to list all students in a table format
    private static void listStudents(List<Student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("📭 No students found!");
            return;
        }

        // Using a table to format the list of students
        Table table = new Table(5, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("ID");
        table.addCell("NAME");
        table.addCell("GENDER");
        table.addCell("SCORE");
        table.addCell("STATUS");

        // Loop through the student list and add each student to the table
        for (Student s : studentList) {
            table.addCell(s.getId());
            table.addCell(s.getName());
            table.addCell(s.getGender());
            table.addCell(String.valueOf(s.getScore()));
            table.addCell(s.getStatus() ? "Active" : "Inactive");
        }

        System.out.println(table.render());  // Print the table to the console
    }

    // Example method for updating a student (to be implemented)
    private static void updateStudent(List<Student> studentList, Scanner input) {
        // Implementation for updating a student can be added here
    }
}
