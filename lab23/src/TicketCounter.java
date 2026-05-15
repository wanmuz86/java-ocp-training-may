public class TicketCounter
{

    private int totalTickets = 0;

    // Thread execution is unpredicted
    // If we are working with shared data -> totalTickets
    // Multiple thread might be trying to get the same value
    // synchronized is added to prevent multiple thread to modify the same data simultaneously

    public synchronized void processTicket(){
        totalTickets++;
        System.out.println(
                Thread.currentThread().getName()
                + "processed ticket #"
                +totalTickets
        );
    }
}
