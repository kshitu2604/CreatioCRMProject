package com.creatio.crm.application.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class LoginPageElements extends WebCommons {
	
	@FindBy(xpath = "//span[@class='form-title']")
	public WebElement loginPageHeader;
	
	@FindBy(xpath = "//input[@aria-label='Business email']")
	public WebElement usernameInput;
	
	@FindBy(xpath = "//input[@aria-label='Password']")
	public WebElement passwordInput;
	
	@FindBy(xpath = "//crt-button[@class='login-button']")
	public WebElement loginButton;
	
	

}
