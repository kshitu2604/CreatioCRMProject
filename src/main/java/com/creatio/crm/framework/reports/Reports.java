package com.creatio.crm.framework.reports;

import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class Reports {
//This Class will contain all the common methods to generate the HTML Reports by publishing all the test Results.
	
	
	// Variables for Extent Report setup
	public static ExtentHtmlReporter html;
	public static ExtentReports extent;
	public static ExtentTest logger;

	
	//Common method to set up the HTML Report
	// Method to initialize and configure the HTML report
	@BeforeSuite(alwaysRun = true)
	public static void setUpReport() {
	    // Create HTML report file inside project directory (under Reports)
	    html = new ExtentHtmlReporter(System.getProperty("user.dir") + "\\Reports\\AutomationReports.html");
	    // Create ExtentReports object to manage report data
	    extent = new ExtentReports();
	    // Link the HTML reporter to ExtentReports
	    extent.attachReporter(html);
	}
	
	//Common method to start printing the test case in the report
	// Method to start logging a specific test case in the report
	public static void startReporting(String testName) {
		// Create a new test entry in the report with the given test name
		logger = extent.createTest(testName);
	}
	
	//Common method to end printing the test case in the report
	// Method to save and finalize the report after execution
	public static void endReporting() {
	// Write all test data to the HTML report
		extent.flush();
	}
	
	
	
}
