package com.school.app;

import com.school.model.Student;
import com.school.service.StudentService;
import com.school.report.ReportService;

import java.util.ServiceLoader;

public class Main {

    public static void main(String[] args) {

        StudentService studentService =
                new StudentService();

        Student student =
                studentService.createStudent();

        ServiceLoader<ReportService> loader =
                ServiceLoader.load(
                        ReportService.class
                );

        for (ReportService service : loader) {

            service.generateReport(student);
        }
    }
}
