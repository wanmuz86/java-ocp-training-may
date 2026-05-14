import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<String> students =
                List.of("Ali","Siti", "John", "Amir","Farah");

        // Step 4
        System.out.println(students);

        // Transform List into streams (See the definition after lunch)
        // so we can perform Functional Programming

        // forEach accept Consumer
        // Consumer by definition represents an operation that accepts a single input
        // and return no result

        // Step 5 - Page 295
        students.stream().forEach(System.out::println);

        // Step 5 - page 295
        // Observe the argument for filter

        //stream() -> Transform List to Stream
        // Once it is transformed then we can perform Functional Programming
        // applied the methods

        // List -> streams (stream())
        // filter -> Stream()
        List<String> filteredStudents =
                students.stream().filter(
                        name -> name.startsWith("A")
                ).collect(Collectors.toList()); // Transform it back to Collection

        // or call .toList() -> API 16

        System.out.println(filteredStudents);


        // Step 6:
        // Consumer by definition represents an operation that accepts a single input
        // consude and return no result

        // Right side -> lambda operation
        // To define Consumer, Predicate..

        Consumer<String> greeting =  student ->
                System.out.println("Welcome "+ student);

        students.forEach(greeting);

        // Chaining with predicate

        // Predicate accept an argument , eg: String, return true or false
        Predicate<String> longName = name -> name.length() > 4;

        Predicate<String> startsWithA = name -> name.startsWith("A");

        System.out.println("Demonstrate chaining");


        students.stream().filter(longName.or(startsWithA))
                //.forEach(greeting);
                .forEach(System.out::println);

        Greeting greeting2 =
                name-> System.out.println(
                "Hello again "+name
        );

        // Keep until here first


    }
}