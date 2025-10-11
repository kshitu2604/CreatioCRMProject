package com.creatio.crm.application.tests;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.creatio.crm.application.steps.LoginPageSteps;
import com.creatio.crm.framework.base.BasePage;

import com.creatio.crm.framework.utilities.ExcelUtil;



public class BaseTest extends BasePage {


	
	public LoginPageSteps loginPage;
	
	@BeforeMethod(alwaysRun=true, dependsOnMethods="launchBrowser")
	public void initializePages() {
		WebDriver driver = BasePage.getDriver();
		loginPage = new LoginPageSteps(driver);
		
	}
	
	@DataProvider(name="testData")
	public String[][] data(Method method) {
		System.out.println("Data provider method is called for "+method.getName());
		String[][] data = ExcelUtil.readData("TestData.xlsx", method.getName());
		return data;
	}

}
