
import java.util.Scanner;

class Student {
    int USN;
    String Name;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        USN = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Enter First Student Details:");
        s1.accept();

        System.out.println("\nEnter Second Student Details:");
        s2.accept();

        System.out.println("\nStudent Details:");

        s1.display();
        s2.display();
        System.out.println("Name:Swathi C P");
        System.out.println("USN:1BM26CS555-T");
    }
}
