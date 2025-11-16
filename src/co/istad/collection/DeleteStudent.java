package co.istad.collection;



import java.util.List;
import java.util.Scanner;

public class DeleteStudent {
    public static void deleteStudent(List<Student> studentList, Scanner input) {
        input.nextLine(); // Clear buffer
        System.out.print("Enter student ID to delete: ");
        String id = input.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("❌ Student ID cannot be empty!");
            return;
        }

        boolean removed = studentList.removeIf(s -> s.getId().equalsIgnoreCase(id));

        if (removed) {
            System.out.println("🗑️ Student deleted successfully!");
        } else {
            System.out.println("❌ Student not found!");
        }
    }
}