//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
      // Without method
        int a = 10;

        int b = 5;

        int result1 = add(a, b);

        System.out.println("Addition "+result1);

        int result2 = subtract(a, b);
        System.out.println("Substraction "+result2);

        // sout + tab - System.out.println
        // soutv + tab => Print with variable
        // soutf + tab -> print with format

        int result3 = multiply(a, b);
        System.out.println("Multiply "+result3);

        double result4 = divide(a, b);
        System.out.println(result4);


        // Method overloading test

        int test1 = add(2,3); // int, int
        double test2 =  add(2.5,3.3); // double double
        double test3 = add(3,3.5); // double (automatically widening to doble) double

        System.out.printf("Result with int %d \n", test1);
        System.out.printf("Result with double %f \n", test2);
        System.out.printf("Result with double %f \n", test3);

        display();
        // Number is local variable inside display method.
        // It is not recognize here
        // System.out.println(number);


        // Call the static method
        int power = CalculatorUtil.square(4);
        System.out.println(power);

    }

    // What happen here?
    // Compilation error - > No return when data type is specified as int (page 54)
//    public static int test() {
//
//    }


    private static double divide(int a, int b) {
        return a / b;
    }

    private static int multiply(int a, int b) {
        return a * b;
    }

    // static keyword means it can be called directly from the class
    // when created from a Class
    // int -> return type
    // private/public/ protected - accessor (TBC tomorrow)

    private static int subtract(int a, int b) {
        // return here needs to be the same as return type defined
        return a - b;
    }

    private static int add(int a, int b) {
        return a + b;
    }

    private static double add(double a, double b){
        return a+b;
    }

    private static void display(){
        int number = 100;
        System.out.println(number);
    }
}