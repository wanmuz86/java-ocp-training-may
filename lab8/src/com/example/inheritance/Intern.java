package com.example.inheritance;

public class Intern extends Employee{


    public Intern(String name) {
        super(name);
    }

    @Override
    public void work() {
        System.out.println(name+ " is learning.");

    }
}
