package com.creatio.crm.framework.listerners;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.creatio.crm.framework.base.BasePage;
import com.creatio.crm.framework.reports.Reports;
import com.creatio.crm.framework.web.commons.WebCommons;

//Listener class to handle TestNG test events and log them in Extent Reports
public class TestListeners extends Reports implements ITestListener {
	
	
	String testName; // Store current test name

	// Triggered when a test starts
	public void onTestStart(ITestResult result) {
		testName =result.getMethod().getMethodName(); // Get the test method name
		Reports.startReporting(testName);	          // Initialize Extent report for this test
    }
	
	// Triggered when a test passes successfully
	public void onTestSuccess(ITestResult result) {
		testName =result.getMethod().getMethodName();
		Reports.logger.pass("The execution of the test case " + testName + " is passed"); // Log pass status
		Reports.endReporting(); // Flush the report for this test
	}

	public void onTestFailure(ITestResult result) {
		testName =result.getMethod().getMethodName();
	    Reports.logger.fail("The execution of the test case " + testName + " is failed"); // Log fail status
		System.out.println("The reason for the failure is: " + result.getThrowable().getMessage()); // Print failure reason
		try {
			Reports.logger.addScreenCaptureFromPath(WebCommons.getScreenshot(BasePage.getDriver(), testName)); // Capture and attach screenshot
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Reports.endReporting(); //
	}

	public void onTestSkipped(ITestResult result) {
		testName =result.getMethod().getMethodName();
		Reports.logger.skip("The execution of the test case " + testName + " is skipped");
		System.out.println("The reason for the skipping is: " + result.getThrowable().getMessage());
		Reports.endReporting();
	}

}