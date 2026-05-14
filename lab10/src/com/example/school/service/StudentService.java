package com.example.school.service;

import com.example.school.model.Student;

// Entity -> Repository -> Service (Business logic) -> Controller -> UI
// Controller -> Define the path, request and response called by the UI layer
// Loosely coupled (eg if we want to change one layer, DB, only repository is affected)
// Utility -> Sharable methods between the package -> logging, statistics..
public class StudentService {
    public void displayStudent(Student student){
        System.out.println("Name: "+student.getName());
        System.out.println("GPA: "+student.getGpa());
//        System.out.println(student.schoolName); // Failed different package
    }
}
