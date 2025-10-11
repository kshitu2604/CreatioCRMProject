package com.creatio.crm.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.AfterMethod;


public class BasePage {
	//This class will have all the common methods and configurations to begin the test Execution.
	//like Browser setup and tear down and additional common methods related to that.
	
	private static WebDriver driver;
	
	//Common method to launch the browser
	@BeforeMethod(alwaysRun = true)
	@Parameters("BROWSER")
	public void launchBrowser(String browserType) {
		if(browserType.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if(browserType.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browserType.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			Assert.fail("Invalid browser type: " + browserType);
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}
	
	//Common method to close/tear down the browser.
	@AfterMethod(alwaysRun = true)
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
	
	//Common method to share the Web driver instance with other classes
	public static WebDriver getDriver() {
		return driver;
	}
	
	//Common method to update the Web driver instance from other classes if needed
	public static void setDriver(WebDriver driver) {
		BasePage.driver = driver;
	}
	
	
	
	
	
	
	
}
