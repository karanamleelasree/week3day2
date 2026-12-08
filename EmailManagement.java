
import java.util.HashSet;

public class EmailManagement {
    public static void main(String[] args) {

        HashSet<String> emails = new HashSet<>();

        // Add email addresses
        emails.add("ravi@gmail.com");
        emails.add("priya@gmail.com");
        emails.add("arun@gmail.com");
        emails.add("ravi@gmail.com");

        // Display unique emails
        System.out.println("All Emails:");
        for (String email : emails) {
            System.out.println(email);
        }

        // Search email
        String searchEmail = "priya@gmail.com";

        if (emails.contains(searchEmail)) {
            System.out.println("Email found: " + searchEmail);
        } else {
            System.out.println("Email not found");
        }

        // Remove email
        emails.remove("arun@gmail.com");

        // Add new email
        emails.add("john@gmail.com");

        // Display updated emails
        System.out.println("\nUpdated Email List:");
        for (String email : emails) {
            System.out.println(email);
        }
    }
}
