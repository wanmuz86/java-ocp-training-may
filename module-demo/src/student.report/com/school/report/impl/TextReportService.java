package com.school.report.impl;

import com.school.model.Student;
import com.school.report.ReportService;

public class TextReportService
        implements ReportService {

    @Override
    public void generateReport(
            Student student
    ) {

        System.out.println(
                "=== Student Report ==="
        );

        System.out.println(
                "Name: " + student.getName()
        );

        System.out.println(
                "Age : " + student.getAge()
        );
    }
}
