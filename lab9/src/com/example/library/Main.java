package  com.example.library;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        Book printedBook = new PrintedBook("Java Fundamentals", "Oracle Press",450);
        Book eBook = new Ebook("Modern Java", "Tech Academy", 12.5);

        Book[] books = {printedBook, eBook}; // Create an array of books

       Member student = new StudentMember("Ali", "S001");

       Member staff = new StaffMember("Siti","T001");

       Member[] members = {student, staff}; // Create an array of Members to demonstrate Polymorphism
        // Tomorrow we will see Collection: List -> "Dynamic array" -> iterator ,
        // for loop specific for Collection class

        System.out.println("=== Book information ===");
        printedBook.displayInfo();
        printedBook.borrowRule();

        System.out.println();
        eBook.displayInfo();
        eBook.borrowRule();

        System.out.println("=== Print Information ===");
        student.displayMember();
        student.borrowLimit();

        System.out.println();
        staff.displayMember();
        staff.borrowLimit();

        System.out.println("Bring out books using for loop");
        for (Book b : books){
            b.displayInfo();
            b.borrowRule();
        }
        System.out.println("Bring out members using for loop");
        for (Member m: members){
            m.displayMember();
            m.borrowLimit();
        }

    }
}