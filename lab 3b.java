
interface ParkingCharge {
    void calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String number, String type, int hours) {
        vehicleNumber = number;
        vehicleType = type;
        parkingHours = hours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {

    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public void calculateCharge() {
        int charge;

        if (parkingHours <= 2)
            charge = parkingHours * 20;
        else
            charge = 40 + (parkingHours - 2) * 10;

        System.out.println("Parking Charge: Rs. " + charge);
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {

    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public void calculateCharge() {
        int charge;

        if (parkingHours <= 2)
            charge = parkingHours * 50;
        else
            charge = 100 + (parkingHours - 2) * 30;

        System.out.println("Parking Charge: Rs. " + charge);
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
    }
}

public class Charge {
    public static void main(String[] args) {

        ParkingCharge p;

        p = new TwoWheeler("KA01AB1234", 4);

        System.out.println("Two Wheeler Details:");
        p.displayParkingDetails();
        p.calculateCharge();

        System.out.println();

        p = new FourWheeler("KA02CD5678", 3);

        System.out.println("Four Wheeler Details:");
        p.displayParkingDetails();
        p.calculateCharge();

        System.out.println("\nName:Swathi C P");
        System.out.println("USN:1BM26CS555-T");
    }
}
