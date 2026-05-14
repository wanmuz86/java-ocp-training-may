package com.example.school.model;

public class Student {

    // In encapsulation principle we make our properties/ sensitive data
    // to be private
    // and provide getter and setter for other classes to access or modify it

    private String name;

    private double gpa;

    // Accessed from same package and from the subclass
    protected  String schoolName = "School ABC";

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
        else {
            System.out.println("Invalid GPA value");
        }
    }
}
