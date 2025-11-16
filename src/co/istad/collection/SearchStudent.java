package co.istad.collection;


import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;
import java.util.Scanner;

public class SearchStudent {
    public static void searchStudent(List<Student> studentList, Scanner input) {
        input.nextLine(); // Clear buffer
        System.out.print("Enter keyword (ID/NAME/GENDER/SCORE): ");
        String keyword = input.nextLine().toLowerCase().trim();

        if (keyword.isEmpty()) {
            System.out.println("❌ Search keyword cannot be empty!");
            return;
        }

        Table table = new Table(5, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("ID");
        table.addCell("NAME");
        table.addCell("GENDER");
        table.addCell("SCORE");
        table.addCell("STATUS");

        boolean found = false;
        for (Student s : studentList) {
            if (s.getId().toLowerCase().contains(keyword)
                    || s.getName().toLowerCase().contains(keyword)
                    || s.getGender().toLowerCase().contains(keyword)
                    || String.valueOf(s.getScore()).contains(keyword)) {
                table.addCell(s.getId());
                table.addCell(s.getName());
                table.addCell(s.getGender());
                table.addCell(String.valueOf(s.getScore()));
                table.addCell(s.getStatus() ? "Active" : "Inactive");
                found = true;
            }
        }

        if (found) {
            System.out.println(table.render());
        } else {
            System.out.println("🔍 No students found matching: " + keyword);
        }
    }
}