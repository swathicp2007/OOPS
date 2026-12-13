
import java.io.*;

class PatientRecord<T1, T2>
{
    T1 patientID;
    T2 doctorAssigned;

    // Method to add patient record
    void addRecord(T1 patientID, T2 doctorAssigned)
    {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    // Method to display patient record
    void displayRecord()
    {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
        System.out.println("----------------------");
    }
}

public class Hospital
{
    public static void main(String args[]) throws IOException
    {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        // First patient record
        PatientRecord<String, String> p1 =
            new PatientRecord<String, String>();

        // Second patient record
        PatientRecord<String, String> p2 =
            new PatientRecord<String, String>();

        System.out.println("Enter Alphanumeric Patient ID:");
        String id1 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doctor1 = br.readLine();

        System.out.println("Enter Numeric Patient ID:");
        String id2 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doctor2 = br.readLine();

        // Store patient details
        p1.addRecord(id1, doctor1);
        p2.addRecord(id2, doctor2);

        // Display patient records
        System.out.println("\n--- Hospital Patient Records ---");

        p1.displayRecord();
        p2.displayRecord();

      System.out.println("\nName:Swathi C P");
      System.out.println("USN:1BM26CS555-T");
    }
}
