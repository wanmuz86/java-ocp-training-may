// Task that will be run on multiple Thread
public class TicketTask implements Runnable{

    private  TicketCounter counter;

    public  TicketTask (TicketCounter counter){
        this.counter = counter;
    }

    @Override
    public void run() {
        // Execute the function here

        for (int i = 0; i <= 5; i++){
            counter.processTicket();

            try {
                // wait for 500ms
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
