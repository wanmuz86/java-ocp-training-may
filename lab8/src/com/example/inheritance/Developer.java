package com.example.inheritance;

// If a class contains an abstract method and does not implement it
// The class itself needs to be abstract (Child of an abstract class)
public class Developer extends  Employee{

    public Developer(String name) {
        super(name);
    }

    // If we do not implement the abstract method we will have compilation error
    // Abstract method needs to be implemented
    public void work() {

        System.out.println(name+ " is writing code"); // call mine
    }
}
