package com.guru99.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.guru99.base.BaseTest;
import com.guru99.utilities.ScreenshotUtils;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.guru99.utilities.ExtentReportManager;

public class TestListener implements ITestListener {
	
	private ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Started: " + result.getName());
		
		ExtentReportManager.getReportInstance();

		test = ExtentReportManager.createTest(result.getName());
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed: " + result.getName());
		
		test.pass("Test passed successfully");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {

	    System.out.println("Test Failed: " + result.getName());
	    

	    test.fail(result.getThrowable());
	    

	    Object testInstance = result.getInstance();

	    if (testInstance instanceof BaseTest) {

	        BaseTest baseTest = (BaseTest) testInstance;

	        WebDriver driver = baseTest.getDriver();

	        if (driver != null) {
	            ScreenshotUtils.captureScreenshot(driver, result.getName());
	        }
	    }
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped: " + result.getName());
		test.skip("Test was skipped");
	}
	
	@Override
	public void onFinish(ITestContext context) {

	    ExtentReportManager.flushReport();

	}
	
	
	

    
}