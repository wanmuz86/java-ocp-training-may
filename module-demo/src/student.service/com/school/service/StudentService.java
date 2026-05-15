package com.school.service;

import com.school.model.Student;

public class StudentService {

    public Student createStudent() {

        return new Student(
                "Ali",
                20
        );
    }
}
