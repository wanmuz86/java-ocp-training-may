package org.example;

import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student student = new Student(1, "Ali", "secret123");

        try {
            ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream("student.dat")
            );
            out.writeObject(student);
            System.out.println("Object saved succesfully");

            // Add to file
            out.flush();
            out.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        try {
            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream("student.dat")
            );
            Student readStudent = (Student) in.readObject();
            System.out.println(readStudent);
            in.close();

        } catch (IOException | ClassNotFoundException e ) {
            System.out.println("Deserialization Failed");
        }
    }

}