package co.istad.collection;

import java.util.List;
import java.util.Scanner;

public class StudentAdd {

    static void addStudent(List<Student> studentList, Scanner input) {

        input.nextLine(); // clear buffer

        System.out.print("Enter ID: ");
        String id = input.nextLine().trim();

        // Check if ID exists
        for (Student s : studentList) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.println("❌ ID already exists!");
                return;
            }
        }

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter gender: ");
        String gender = input.nextLine();

        System.out.print("Enter score: ");
        double score = 0;
        while (true) {
            try {
                score = Double.parseDouble(input.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid score! Enter again: ");
            }
        }

        System.out.print("Status (true/false): ");
        boolean status = Boolean.parseBoolean(input.nextLine());

        // Add new student
        studentList.add(new Student(id, name, gender, score, status));

        System.out.println("✅ Student added successfully!");
    }
}
