package com.example.ticketbooking;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        // Set the ticket to 2 available tickets
        TicketBookingSystem system =
                new TicketBookingSystem(2);

        // Run 3 threads without synchoronization
        // Observe race-condition
//        Thread t1 =
//                new Thread(
//                        new BookingTask(
//                                system,
//                                "Ali"
//                        )
//                );
//
//        Thread t2 =
//                new Thread(
//                        new BookingTask(
//                                system,
//                                "Siti"
//                        )
//                );
//        Thread t3 =
//                new Thread(
//                        new BookingTask(
//                                system,
//                                "John"
//                        )
//                );
//
//        t1.start();
//        t2.start();
//        t3.start();

        ExecutorService executor =
                Executors.newFixedThreadPool(3);
        executor.submit(
                new BookingTask(system, "Ali")
        );

        executor.submit(
                new BookingTask(system, "Siti")
        );
        executor.submit(
                new BookingTask(system, "John")
        );
        executor.submit(
                new BookingTask(system, "Farah")
        );
        executor.shutdown();


}
}
