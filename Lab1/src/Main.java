//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

// Main class

// The Main class name needs as the file name Main.java

// If the filename and the class name is different
// -> Compile-time error (cannot compile)

// Two operations that happen when we press Play

// javac Main.java -> Compilation (to transform code into Bytecode)
// java Main -> Execution -> Run it (JVM execute the bytecode)`
// Doublecheck with slide page 26-28

public class Main {
    // Main method where the starting code/ code executed from here

    // String[] args -> Arguments passed if run from CLI
    // Array of String

    public static void main(String[] args) {

        System.out.println("Company ABC Solution");
        System.out.println("Hello Java SE 17");
        System.out.println("Welcome to the training, environment ready");

//        User information   (higlight + ctrl /)  -3
        String name = "Muzaffar";
        System.out.println("My name is "+name);

        // String interpolation
        int age = 40;
        String message = String.format("My name is %s and I am %d years old",
                name,age);
        System.out.println(message);

        // String template
     //   String templateMessage = STR."Hello \{name}"; // 21 (new Java)


        // Simple calculations -3
        int a = 10;
        int b = 3;

        System.out.println(a+" + "+ b + " = "+ (a+b));



    }

}