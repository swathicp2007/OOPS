
import java.util.Scanner;

// Enumeration
enum Result
{
    PASS, FAIL, ABSENT
}

// Student class
class Student
{
    String USN, Name;
    Integer Marks;
    Result status;

    // Constructor
    Student(String USN, String Name, int Marks)
    {
        this.USN = USN;
        this.Name = Name;

        // Autoboxing
        this.Marks = Marks;

        // Unboxing
        int m = this.Marks;

        // Determine result
        if(m == -1)
            status = Result.ABSENT;
        else if(m >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }

    // Display student details
    void display()
    {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result Status: " + status);
    }
}

// Main class
public class Examination
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for Absent): ");
        int marks = sc.nextInt();

        // Create Student object
        Student s = new Student(usn, name, marks);

        // Display result
        s.display();

         System.out.println("\nName:Swathi C P");
        System.out.println("USN:1BM26CS555-T");

        sc.close();
    }
}
