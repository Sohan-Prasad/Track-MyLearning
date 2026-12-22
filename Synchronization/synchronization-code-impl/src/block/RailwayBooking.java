package entity;

public class RailwayBooking {

    private int availableSeats = 5;

    public void bookTicket(int seats) {

        System.out.println(
                Thread.currentThread().getName()
                        + " is checking ticket details"
        );

        synchronized (this) {

            if (availableSeats >= seats) {

                System.out.println(
                        Thread.currentThread().getName()
                                + " is booking " + seats + " seats"
                );

                availableSeats -= seats;

                System.out.println(
                        "Available Seats: " + availableSeats
                );

            } else {
                System.out.println("Seats not available");
            }
        }
    }
}