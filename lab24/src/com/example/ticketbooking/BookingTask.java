package com.example.ticketbooking;

/// Implements runnable
public class BookingTask
        implements Runnable {

    private TicketBookingSystem system;

    private String customerName;

    public BookingTask(
            TicketBookingSystem system,
            String customerName
    ) {

        this.system = system;
        this.customerName = customerName;
    }


    // Oberride run
    @Override
    public void run() {

        system.bookTicket(customerName);
    }
}
