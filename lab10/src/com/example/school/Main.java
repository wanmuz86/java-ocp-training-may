//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.example.school;

import com.example.school.model.Student;
import com.example.school.service.StudentService;

public class Main {
    public static void main(String[] args) {

        Student student = new Student("Ali",3.5);
        StudentService service = new StudentService();

        service.displayStudent(student);
        System.out.println("\n Updating GPA....");

        student.setGpa(3.9);
        service.displayStudent(student);
        System.out.println("\n Attempted invalid GPA");


        student.setGpa(5.5); // Observe the validation happens at class level

    }
}