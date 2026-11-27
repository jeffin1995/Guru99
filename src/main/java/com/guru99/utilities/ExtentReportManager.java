package com.guru99.utilities;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.ExtentTest;

public class ExtentReportManager {
	private static ExtentReports extent;
	public static ExtentReports getReportInstance() {

	    if (extent == null) {

	        ExtentSparkReporter spark =
	                new ExtentSparkReporter("reports/ExtentReport.html");
	        spark.config().setDocumentTitle("Guru99 Automation Report");

	        spark.config().setReportName("Login Test Execution");

	        spark.config().setTheme(Theme.STANDARD);

	        extent = new ExtentReports();

	        extent.attachReporter(spark);
	    }
	    

	    return extent;
	}
	public static ExtentTest createTest(String testName) {
	    return extent.createTest(testName);
	}
	public static void flushReport() {
	    if (extent != null) {
	        extent.flush();
	    }
	}

}
