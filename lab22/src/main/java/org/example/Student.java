package org.example;

import java.io.Serializable;

// No compulsary to be implemented if you implements Serializable
// Just for polymorphism/compiler to know this can be called later on ObjectInputStream
public class Student implements Serializable {

    private int id;

    private String name;

    // transient keyword is to exclude password to be serialized (Secure coding slide)
    private transient String password;

    public Student(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }

    // We can call System.out.println(obj.toString())
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
