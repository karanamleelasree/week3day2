
import java.util.HashSet;

public class ExamRegistration {
    public static void main(String[] args) {

        HashSet<Integer> students = new HashSet<>();

        // Register students
        students.add(101);
        students.add(102);
        students.add(103);
        students.add(101); // Duplicate ID

        // Display registered students
        System.out.println("Registered Students:");
        for (Integer id : students) {
            System.out.println(id);
        }

        // Check student registration
        int searchId = 102;

        if (students.contains(searchId)) {
            System.out.println("Student is registered");
        } else {
            System.out.println("Student is not registered");
        }

        // Remove cancelled registration
        students.remove(103);

        // Display total participants
        System.out.println("Total Participants: " + students.size());

        // Display updated registrations
        System.out.println("Updated Registrations: " + students);
    }
}
