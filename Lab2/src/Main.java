//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Integer
        int quantity = 5;

        // double
        double price = 19.99;

        char grade = 'A'; // Character, be careful ''
        // if grade = "A" - compile time error because char should be Single quote
        boolean isMember = true;
        System.out.println(quantity);
        System.out.println(price);
        System.out.println(grade);
        System.out.println(isMember);

        // Arithmetic operation

        int a = 10;
        int b = 3;

        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b); // Double check this result. Why a/b = 3? => integer division
        System.out.println(a % b);

        double x = 10;
        double y = 3;
        System.out.println(x/y); // Double division , 3.333333335

        int age = 20;

        System.out.println( age > 18); // true
        System.out.println(age < 18 ); //false
        System.out.println(age == 20 ); //true
        System.out.println(age != 20); //false

       //  System.out.println(age =20 ); //logical error because it is not boolean expression (BUG)

        // Logical operator
        // && . || and !

        boolean hasId = true;
        boolean paid = false;

        System.out.println(hasId && paid); // false
        System.out.println(hasId || paid); // true
        System.out.println(!paid); //  true

        // Type casting
        // Converting a variable to another type
        // integer to double -> automatic casting
        // widening casting -> smaller to bigger
        // byte -> short-> int-> long -> float ->double

        int number = 50;
        double total = number;
        System.out.println(total);

        // Manual casting
        // Narrowing -> bigger to smaller
        // double -> float -> long -> int -> short -> byte
        // Need to specify
        // Narrowing has precision lost
        double amount = 99.99;
        int rounded = (int)amount;
        System.out.println(rounded);

        // Casrting You will see in OOP as well
        // related to Inheritance & Polymorphism

        // Arithmetic operation
        int qty = 4;
        double itemPrice = 25.50;

        double subtotal = quantity * itemPrice;
        double tax = subtotal * 0.06;
        double totalPrice = subtotal + tax;

        System.out.println("Subtotal "+subtotal);
        System.out.println("Tax "+tax);
        System.out.println("Total Price: "+price);

        // Cannot transform 0 and 1 to true or false
        // x != 0  (QnA)
        boolean demo = Boolean.valueOf("True"); // true/True or false
        System.out.println(demo);


    }
}