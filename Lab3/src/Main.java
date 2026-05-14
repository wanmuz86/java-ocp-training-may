import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        // Scanner/ console to get user's input
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter quantity: ");

        int quantity = scanner.nextInt(); //
        // nextInt - Get the integer value entered by user

        System.out.println("Enter item price: ");
        double price = scanner.nextDouble();
        // Get the double value entered by user

        System.out.println("Enter customer name");
        String name = scanner.next();
        // Get the string value entered by user (next)
        // nextLine cannot be called immediately after nextInt/ nextDouble

        double subtotal = quantity * price;
        double tax = subtotal * 0.06;
        double total = subtotal + tax;

        // Add discount logic -> Introduction to if else for this afternoon's topic

        double discount = 0;
        if (total >= 100){

            discount = total*0.1;
            total = total-discount;
        }

        System.out.println("=== Invoice summary ====");
        System.out.println(String.format("User %s ",name));
        System.out.println("Price: RM "+price);
        System.out.println("Tax: RM "+tax);
        // Use if else to show the discount
        if (discount > 0 ) {
            System.out.println("Discount: RM "+discount);
        }

        System.out.println(String.format("Total : %.2f", total)); // String is formatted to 2 decimal point
        System.out.println(total);
        // Add logic / flag to indicate highValue Invoice if total > 100
        boolean highValue = total > 100;
        System.out.println(String.format("High value invoice %b", highValue));




        scanner.close(); // No longer need the scanner // release/ memory management

    }
}