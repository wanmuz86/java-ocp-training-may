module student.report {

    requires student.model;

    exports com.school.report;

    provides com.school.report.ReportService
            with com.school.report.impl.TextReportService;
}
