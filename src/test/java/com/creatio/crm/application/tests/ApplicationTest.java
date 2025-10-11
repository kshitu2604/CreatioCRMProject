package com.creatio.crm.application.tests;

import org.testng.annotations.Test;

public class ApplicationTest extends BaseTest {
	


	
	@Test(priority = 1)
	public void loginTest() {
		loginPage.launchBrowser();
		loginPage.enterUsername("kshituraut2604@gmail.com");
		loginPage.enterPassword("Kshitija@1998");
		loginPage.clickLoginButton();
		//String homeTitle = HomePage.getHomePageTitleText();
		//Assert.assertEquals(homeTitle, "Home");		
	}
}
