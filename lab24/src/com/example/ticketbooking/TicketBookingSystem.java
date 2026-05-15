package com.example.ticketbooking;
public class TicketBookingSystem {

    // Share data/variable between multiple thread

    private int availableTickets;

    public TicketBookingSystem(
            int availableTickets
    ) {
        this.availableTickets = availableTickets;
    }
    // The code has a conditional statement
    // If it is successful -> book it -> Reduce the available ticket by 1
    // User cannot book ticket -> Failed to book, no available ticket

    public synchronized void bookTicket(
            String customerName
    ) {
        if (availableTickets > 0) {
            System.out.println(
                    customerName
                            + " is booking a ticket..."
            );
            try {
                // Wait for 500ms
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(
                        "Booking interrupted."
                );
            }
            availableTickets--;

            System.out.println(
                    customerName
                            + " booked successfully. Remaining tickets: "
                            + availableTickets
            );
        } else {
            System.out.println(
                    customerName
                            + " failed to book. No tickets available."
            );
        }
    }
}
