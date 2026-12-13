
class BusReservation
{
    boolean seatAvailable = true;

    // Booking without synchronization
    void bookSeatWithoutSync(String customer)
    {
        System.out.println(customer + " is checking the seat.");

        if(seatAvailable)
        {
            try
            {
                Thread.sleep(100);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }

            seatAvailable = false;

            System.out.println(customer + " successfully booked the seat.");
        }
        else
        {
            System.out.println(customer + " failed. Seat is already booked.");
        }
    }

    // Booking with synchronization
    synchronized void bookSeatWithSync(String customer)
    {
        System.out.println(customer + " is checking the seat.");

        if(seatAvailable)
        {
            try
            {
                Thread.sleep(100);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }

            seatAvailable = false;

            System.out.println(customer + " successfully booked the seat.");
        }
        else
        {
            System.out.println(customer + " failed. Seat is already booked.");
        }
    }
}

class Customer extends Thread
{
    BusReservation bus;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync)
    {
        super(name);
        this.bus = bus;
        this.sync = sync;
    }

    public void run()
    {
        if(sync)
            bus.bookSeatWithSync(getName());
        else
            bus.bookSeatWithoutSync(getName());
    }
}

public class BusBooking
{
    public static void main(String args[])
    {
        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);

        c1.start();
        c2.start();

        try
        {
            c1.join();
            c2.join();
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Customer c3 = new Customer(bus2, "Customer 1", true);
        Customer c4 = new Customer(bus2, "Customer 2", true);

        c3.start();
        c4.start();

        try
        {
            c3.join();
            c4.join();
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
         System.out.println("\nName:Swathi C P");
        System.out.println("USN:1BM26CS555-T");
    }
}
