package com.example.inheritance;

//Abstract classes provide incomplete blueprints intended for inheritance and specialization.
//Cannot instantiate directly
//Supports partial implementation

public abstract  class Employee {

    String name;

    // Constructor with String

    public Employee(String name) {
        this.name = name;
    }

    // A method, once it is declared as an abstract method, it cannot have an implementation
    // Only used as a guide/blueprint by the implementer class
    // remove the super later
    public abstract void work();
}
