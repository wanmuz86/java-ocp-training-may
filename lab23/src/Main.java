import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        TicketCounter counter = new TicketCounter();

//        Thread thread1 = new Thread(new TicketTask(counter));
//
//        Thread thread2 = new Thread(new TicketTask(counter));
//
//        // Try to remove synchronize and see that , it become messy and some times the counter
//        // can have the same value
//        thread1.start();
//        thread2.start();

        // It will manage thread execution and  3 threads to run the task
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (int i =1 ; i<=3; i++){
            // Run the task in the 3 created thread
            executor.submit(new TicketTask(counter));
        }
        // Terminate the operation
        executor.shutdown();

    }
}