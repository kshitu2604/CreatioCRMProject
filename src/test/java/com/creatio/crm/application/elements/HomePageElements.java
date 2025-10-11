package com.creatio.crm.application.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class HomePageElements extends WebCommons{
	
	@FindBy(xpath = "//title[text()='Sales Enterprise Desktop - Creatio']")
	public WebElement HomePageHeader;
	
	@FindBy(xpath = "//p[text()='Cases']")
	public WebElement Casestab;
	
	@FindBy(xpath = "//button[@title='Refresh']")
	public WebElement CaseRefreshbutton;
	
	

	
}
