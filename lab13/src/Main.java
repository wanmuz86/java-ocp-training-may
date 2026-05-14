import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Data Stucture Algorithm -> Tree, List, Queue, LinkedList
        // ArrayList -> Store it like an array -> save is faster, retieval linkedlist
        // LinkedList -> Store linked -> save is slower, retrieval is faster
        List<String> students = new ArrayList<>();
        students.add("Ali");
        students.add("Siti");
        students.add("John");
        System.out.println(students);

        System.out.println(students.get(0)); // Retrieve by index ->Ali

        students.set(1, "Farah"); // Replce Farah with Siti
        System.out.println(students); // Ali, Farah,  John

        students.add(1, "Aiman"); // Add Aiman at index 1
        System.out.println(students);// Ali, Aiman, Farah,  John

        students.remove("John");
        System.out.println(students); // Ali , Aiman, Farah


        // LinkedList -> LinkedList insertion at the end is faster
        //  retrieval is slower
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Register Student"); // Add at the end -> is faster here
        tasks.add("Generate Report");
        tasks.add("Send Notification");
        System.out.println(tasks);

        tasks.removeFirst(); // faster
        tasks.addFirst("Home Menu"); // LinkedList method
        tasks.addLast("Exit"); // // LinkedList method

        // List interface ensure order

        // Set , Implementation HashSet -> order does not matter, ensure uniquness

        Set<String> studentIds = new HashSet<>();
        studentIds.add("S001");
        studentIds.add("S002");
        studentIds.add("S001");
        System.out.println(studentIds.add("S003")); // true
        System.out.println(studentIds.add("S002")); // false
        // We might have different result in term of arrangement
        System.out.println(studentIds);

        // HashMap<K,V>

        Map<Integer, String> studentMap = new HashMap<>();
        studentMap.put(1, "Ali");
        studentMap.put(2, "Farah");
        studentMap.put(3, "John");
        studentMap.put(1, "Wan"); // pay attention here
        // We might have different result in term of arrangement
        System.out.println(studentMap);

        // Get the vlaue of key 1
        System.out.println(studentMap.get(1));


        // Using for () to iterate the list
        // How many students are there in the list
        // Not to be confused with array.length
        System.out.println(students.size());

        // Normal for loop
        // For Each
        for (String student : students) {
            System.out.println(student);
        }

        // Iterator - Interface of collections to access
        // collection elements (Map, List, Set)

        Iterator<String> iterator = students.iterator();

//        while(iterator.hasNext()){
//            System.out.println(iterator.next());
//        }

        // Iterator will give your more control over the movement
        // Normally for loop , only for reading, now we perform operation on the COllection as well

        while (iterator.hasNext()) {
            String name = iterator.next();

            // To perform and operation
            if (name.startsWith("A")) {
                // Safe remove a collection
                iterator.remove();
            }
        }
        System.out.println("Iterator done");
        System.out.println(students);


        // Collections method

        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 1, 3, 10, 20));
        // Sortt the numbers
        Collections.sort(numbers);
        System.out.println(numbers); // sorted

        // To use binarySearch -> it needs to be sorted first
        System.out.println(Collections.binarySearch(numbers, 10)); // It will return the index
        System.out.println(Collections.binarySearch(numbers, 2)); // If it is not found , negative value with where it should be inserted
        // 30 should be insert at index 5 , -1 - 5 = -6
        // 2 should be inserted at index 1 , -1 -1 = -2
        int min = Collections.min(numbers);
        int max = Collections.max(numbers);

        System.out.println(min);
        System.out.println(max);

        Collections.shuffle(numbers);
        System.out.println(numbers);

        // Iterating a map
        // using keySet() to go throught they keys

        for (Integer id: studentMap.keySet()){
            System.out.println("key :"+id);
        }
        // using .values() to go through the valies

        for (String value: studentMap.values()){
            System.out.println("Value: "+value);
        }

        Iterator<Map.Entry<Integer, String>> i = studentMap.entrySet().iterator();

        while (i.hasNext()){
            Map.Entry<Integer, String> e = i.next();
            System.out.println("Key "+ e.getKey() + ", Value: "+e.getValue());
        }

    }
}