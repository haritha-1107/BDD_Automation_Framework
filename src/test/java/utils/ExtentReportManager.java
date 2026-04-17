package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * This class manages Extent Reports
 */
public class ExtentReportManager {

    private static ExtentReports extent;

    /**
     * Gets ExtentReports instance
     */
    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-reports/extent-report.html");
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("BDD Automation Report");
            spark.config().setReportName("Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}