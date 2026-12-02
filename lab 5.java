

import java.util.Scanner;
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {
    boolean seats[] = new boolean[5];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {

        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid Seat Number!");
        }

        if (seats[seatNo - 1]) {
            throw new SeatAlreadyBookedException("Seat Already Booked!");
        }

        seats[seatNo - 1] = true;
        System.out.println("Seat " + seatNo + " Reserved Successfully!");
    }
}

public class ExceptionHandling{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();
        try {
            System.out.print("Enter Seat Number (1-5): ");
            int seat = sc.nextInt();
            r.reserveSeat(seat);
        }
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect Input! Enter a number.");
        }
        finally {
            System.out.println("Transaction Completed.");
            sc.close();
        System.out.println("\nName:Swathi C P");
        System.out.println("USN:1BM26CS555-T");
        }
    }
}
