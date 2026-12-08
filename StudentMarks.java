
import java.util.HashMap;

public class StudentMarks {
    public static void main(String[] args) {

        HashMap<String, Integer> students = new HashMap<>();

        // Add student marks
        students.put("Ravi", 85);
        students.put("Priya", 75);
        students.put("Arun", 95);
        students.put("John", 40);

        // Display all students
        System.out.println("Student Marks:");
        for (String name : students.keySet()) {
            System.out.println(name + " : " + students.get(name));
        }

        // Update marks
        students.put("Priya", 90);

        // Search student
        String searchName = "Ravi";

        if (students.containsKey(searchName)) {
            System.out.println("Marks: " + students.get(searchName));
        } else {
            System.out.println("Student not found");
        }

        // Find highest marks
        int max = Integer.MIN_VALUE;
        String topper = "";

        for (String name : students.keySet()) {
            if (students.get(name) > max) {
                max = students.get(name);
                topper = name;
            }
        }

        System.out.println("Topper: " + topper);
        System.out.println("Highest Marks: " + max);

        // Calculate average
        int total = 0;

        for (int marks : students.values()) {
            total += marks;
        }

        double average = (double) total / students.size();
        System.out.println("Average Marks: " + average);

        // Display passed students (pass marks = 40)
        System.out.println("Passed Students:");

        for (String name : students.keySet()) {
            if (students.get(name) >= 40) {
                System.out.println(name + " : " + students.get(name));
            }
        }
    }
}
