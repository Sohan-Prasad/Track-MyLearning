package block;

public class SynchronizationOnBlockScope {
    public void railwayBooking()
    {
        RailwayBooking booking = new RailwayBooking();
        System.out.println("User-1 Booking 4 tickets");
        Thread t1 = new Thread(
                () -> booking.bookTicket(4), "User-1"
        );
        System.out.println("User-2 Booking 3 tickets");
        Thread t2 = new Thread(
                () -> booking.bookTicket(3), "User-2"
        );

        t1.start();
        t2.start();
    }

}
