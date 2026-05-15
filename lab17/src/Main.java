import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<String> students = List.of("Ali","Siti", "John","Amir","Farah");
        System.out.println(students);

        // Transform into stream and see it

        students.stream().forEach(System.out::println);

        // filter -> Ensure that everyone fulfil the condition as per Predicate
        // For each ENSURE THAT
        // masuk 5 keluar 0 to 5
        List<String> filteredStudents =
                students.stream().filter(name -> name.startsWith("A"))
                        .collect(Collectors.toList());

        System.out.println(filteredStudents);

        //map
        // Function
        // stream needs to end with terminal operation : collect
        // For each .. DO
        // masuk 5 keluar 5
        List<String> uppercaseStudents = students.stream().map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(uppercaseStudents);

        List<Integer> marks =
                List.of(80,65,90,45,70);

        List<Integer> passingMarks = marks.stream().filter(mark-> mark>=50)
                .collect(Collectors.toList());
        System.out.println(passingMarks); // 80,65,90,70

        // reduce accept BinaryOperator -> tomorrow's question
        // acc = 0
        // foreach .. sum to accumulator
        //  acc = 80  + 65
        // acc = 135 +90
        ///225
        // 350
        int totalMarks = marks.stream().reduce(0, Integer::sum);
        System.out.println("TotalMarks "+totalMarks);

        // mapToInt => Transfrom selements int IntStream
        // so we can perform  numeric operation sum(), average(), max(),min() -> Part of IntStream class
        double average =  marks.stream().mapToDouble(Integer::intValue).average().orElse(0);
        System.out.println("Average mark: "+average);



    }
}