package com.biworldwide.nopcommerce.utils;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static final String reportTitle= "Bi WorldWide - Test Automation Report";
    private static final String reportName= "BDD Test Execution";
    private static final String applicationName= "nop-commerce";
    private static final String testDeveloperName= "Rupali Attri";



    public static ExtentReports getExtentReportInstance() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/target/ExtentReport.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle(reportTitle);
            spark.config().setReportName(reportName);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Application", applicationName);
            extent.setSystemInfo("Tester", testDeveloperName);
        }
        return extent;
    }
}

