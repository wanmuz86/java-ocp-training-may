package com.example.inheritance;

public class Manager extends Employee{


    // Error upon compilation if there is no constructor
    public Manager(String name) {
        // calling the parent initializer
        //this() -> Calling the class method
        super(name);
    }

    // This will correctly override the parent method
    // If there is no Override will it override it provided that the method definition is the same? -> Yes
    // @Override - Compilation check

    public void work() {
        System.out.println(name+" is managing the team");
    }
}
