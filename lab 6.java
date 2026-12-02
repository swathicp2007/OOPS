
import java.util.Scanner;
public class StringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Email Address: ");
        String email = sc.nextLine();
        
        // Length
        System.out.println("Length: " + email.length());

        // Remove spaces
        email = email.trim();
        System.out.println("Trimmed Email: " + email);

        // Username
        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // Domain
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        // Compare domain
        if (domain.equals("bmsce.ac.in"))
            System.out.println("Valid BMSCE Email");
        else
            System.out.println("Not a BMSCE Email");

        // Convert to lowercase
        System.out.println("Lowercase: " + email.toLowerCase());

        // Check prefix
        System.out.print("Enter Prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with given prefix");
        else
            System.out.println("Email does not start with given prefix");

        // Check suffix
        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Invalid domain ending");

        // Replace domain
        String newEmail = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + newEmail);

        // Check sequence
        System.out.print("Enter sequence to search: ");
        String seq = sc.nextLine();

        if (email.contains(seq))
            System.out.println("Sequence Found");
        else
            System.out.println("Sequence Not Found");

        // Compare two emails
        System.out.print("Enter another Email: ");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2))
            System.out.println("Both Emails are Identical");
        else
            System.out.println("Emails are Different");

        sc.close();

        System.out.println("\nName:Swathi C P");
        System.out.println("USN:1BM26CS555-T");
    }
}

