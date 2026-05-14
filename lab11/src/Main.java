import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

// You can also add , if multiple Exception or find the common one

    // In Java, java.io.FileNotFoundException inherits from java.io.IOException.
    // in this case throws IOExceptiom is suffifcient

    // throws - to clear method that throw exception
    // in the signature method

    public static void validateMark (int mark) throws InvalidMarkException {
        if (mark < 0 || mark > 100){

            // The trigger/action of throwing an exception
            // inside the method or block
            throw  new InvalidMarkException("Mark must be between 0 and 100");
        }

    }

    public static void main(String[] args) {
        boolean running = true;


        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Enter the first mark");
            int mark1 = scanner.nextInt();
            validateMark(mark1);

            System.out.println("Enter the second mark");
            int mark2 = scanner.nextInt();
            validateMark(mark2);

            double average = (mark1+mark2)/ 2.0;

            System.out.println("Average Mark: "+average);
        }
        // Will be thrown when user enter anything than Int /nextInt
        catch (InputMismatchException e){
            System.out.println("Invalid input. Please enter numbers only");
        }
        // Will be thrown when user enter anything that is out of range
        catch (InvalidMarkException e){
            System.out.println(e.getMessage()); // Created in our constructor


        }
        finally {
            System.out.println("Calculation process completed.");
            // To close the I/O -> Input
            scanner.close();
        }

    }
}