//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.example.oop;

public class Main {
    public static void main(String[] args) {

        // Instatiate the first object (without constructor yet)

        Student student1 = new Student();
        student1.name = "Ali";
        student1.age = 20;
        student1.course = "Computer Science";
        student1.gpa = 3.75;

        student1.displayInfo();

        Student student2 = new Student();
        student2.name = "Siti";
        student2.age = 22;
        student2.course = "Accounting";
        student2.gpa = 3.0;

        student1.displayInfo();
        student2.displayInfo();

        // Object creation using constructor with arguments
        Student student3 = new Student("John",25,"PMP",3.5);
        student3.displayInfo();

    }
}