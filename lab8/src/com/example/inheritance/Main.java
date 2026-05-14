//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.example.inheritance;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


        // In Polymorphism - The compiler checks whether the method exist and is valid to be called-> compilation
        //  Runtime - Java decides which overriden method implementation needs to be executed

        // (Interface / parent class)      = Implementation Class - Loose coupled
        Employee manager = new Manager("Ali"); //Comes from Employee class, called in constructor
        manager.work(); // Comes from Employee class

        Employee developer = new Developer("Siti");
        developer.work();

        // An abstract class cannot be instatiate
       // Employee employee = new Employee("Wan") ;

        Employee intern = new Intern("John");
        intern.work();
    }
}