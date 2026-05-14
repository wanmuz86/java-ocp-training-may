package com.example.oop;

// Defining the class
// - accessor - can only be public
// Outer class can only use 'public' accesor, cannot use 'private' or 'protected'

public class Student {

    // Properties
    // instance - instance field
    String name;
    int age;
    String course;
    double gpa;

    // What happens if the constructor has a return type?
    // It will be a method instead of a constructor

    // Empty constructor - to avoid issues (overload)
    public Student(){

    }

    // constructor
    // To facilitate creation of  an object
    public Student(String name, int age, String course, double gpa){
        this.name = name; // this.name -> instance variable , name = argument
        this.age = age;
        this.course = course;
        this.gpa = gpa;
    }

    public void displayInfo(){
        System.out.println("Name "+name);
        System.out.println("Age "+age);
        System.out.println("Course "+course);
        System.out.println("GPA: "+gpa);
    }

}
