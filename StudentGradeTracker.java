import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();

        System.out.println("\n===== STUDENT GRADE TRACKER =====\n");

        while (true) {
            System.out.print("Enter student name (or type 'exit' to finish): ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.print("Enter marks for " + name + ": ");
            int marks = sc.nextInt();
            sc.nextLine(); // consume newline

            studentNames.add(name);
            studentMarks.add(marks);

            System.out.println("Student added successfully!\n");
        }

        if (studentMarks.isEmpty()) {
            System.out.println("No students entered.");
            return;
        }

        // Calculate statistics
        int total = 0;
        int highest = studentMarks.get(0);
        int lowest = studentMarks.get(0);

        for (int mark : studentMarks) {
            total += mark;
            if (mark > highest) highest = mark;
            if (mark < lowest) lowest = mark;
        }

        double average = (double) total / studentMarks.size();

        // Display summary report
        System.out.println("\n===== SUMMARY REPORT =====");
        System.out.println("Total Students: " + studentNames.size());
        System.out.println("-----------------------------");

        for (int i = 0; i < studentNames.size(); i++) {
            System.out.println((i + 1) + ". " + studentNames.get(i) + " - " + studentMarks.get(i));
        }

        System.out.println("\nAverage Score: " + average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);

        System.out.println("\n===== END OF REPORT =====");
        sc.close();
    }
}

