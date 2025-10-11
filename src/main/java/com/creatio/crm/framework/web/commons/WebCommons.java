package com.creatio.crm.framework.web.commons;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.creatio.crm.framework.base.BasePage;
import com.creatio.crm.framework.utilities.PropUtil;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.By;


public class WebCommons extends BasePage {
	//This class will contain all the common methods related to web Application automation using selenium.

	public WebDriver driver = BasePage.getDriver();
	public Properties prop = PropUtil.readData("config.properties");
	
	//Common method to launch the application and verify the title of the Application
	public void launchBrowser() {
		driver.get(prop.getProperty("APP_URL"));
		String actualTitle = driver.getTitle();
		if (!actualTitle.equals(prop.getProperty("APP_TITLE"))) {
			Assert.fail("Application did not launch successfully. Expected title: " + prop.getProperty("APP_TITLE") + ", but got: " + actualTitle);
		}
	}
		
		//Common method to scroll to the Element
		public void scrollToElement(WebElement element) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		}
		
		//Common method to click on the Element using JavaScript
		public void clickElement(WebElement element) {
			scrollToElement(element);
			element.click();
		}
		
		//Common method to click on the Element using JavaScript
		public void clickElementJS1(WebElement element) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", element);
		}
		
		//Common method to perform double click on the element
		public void doubleClickElement(WebElement element) {
			scrollToElement(element);
			Actions action = new Actions(driver);
			action.doubleClick(element).perform();
		}
		
		//Common method to perform right click on the element
		public void rightClickElement(WebElement element) {
			scrollToElement(element);
			Actions action = new Actions(driver);
			action.contextClick(element).perform();
		}
		
		//Common method to perform mouse hover on the element
		public void mouseHoverElement(WebElement element) {
			scrollToElement(element);
			Actions action = new Actions(driver);
			action.moveToElement(element).perform();
		}
		
		//Common method to enter text in the text box
		public void enterText(WebElement element, String text) {
			scrollToElement(element);
			element.clear();
			element.sendKeys(text);
		}
		
		//Common method to select checkbox element
		public void selectCheckbox(WebElement element) {
			scrollToElement(element);
			if (!element.isSelected()) {
				element.click();
			}
		}
		
		//Common method to select option from drop down
		public void selectDropdownOption(WebElement element, String option, String selectBy) {
			Select select = new Select(element);
			if (selectBy.equalsIgnoreCase("visibletext")) {
				select.selectByVisibleText(option);
			} else if (selectBy.equalsIgnoreCase("value")) {
				select.selectByValue(option);
			} else if (selectBy.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(option));
			} else {
				Assert.fail("Invalid selectBy value: " + selectBy);
			}
		}
		
		//Common method to get the text of the element
		public String getElementText(WebElement element) {
			return element.getText();
		}
		
		//Common method to get the attribute value of the element
		public String getElementAttribute(WebElement element, String attribute) {
			return element.getAttribute(attribute);
		}
		
		//Common method to get the current URL of the web page
		public String getCurrentURL() {
			return driver.getCurrentUrl();
		}
		
		//Common method to refresh the web page
		public void refreshPage() {
			driver.navigate().refresh();
		}
		
		//Common method to get Window handle
		public String getWindowHandle() {
			return driver.getWindowHandle();
		}
		
		//Common method to wait by using Java Thread.sleep
		public void waitFor(int seconds) {
			try {
				Thread.sleep(seconds * 1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		//Common method to wait by using implicit wait
		public void implicitWait(int seconds) {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		}
		
		//Common method to wait by using Explicit wait(wait for locator to be available)
		public void waitForElement(By locator, int seconds) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, 0));
		}
		
		
		//Common method to wait by using Explicit wait(wait for visible element to be available)
		public void waitForElement(WebElement element, int seconds) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.visibilityOf(element));
		}
		
		//Common method to take Screenshot of Complete page
		// Utility method to capture a full-page screenshot
		public static String getScreenshot(WebDriver driver, String screenshotName) throws IOException { 
		    // Define the path where the screenshot will be saved (inside project directory)
		    String destination = System.getProperty("user.dir") + "/Screenshots/" + screenshotName + ".png";
		    // Capture the screenshot and store it as a temporary file
		    File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		    // Copy the temporary screenshot file to the defined destination
		    FileUtils.copyFile(srcFile, new File(destination));
		    // Return the file path (useful for logging or attaching in reports)
		    return destination;
		}
		
		//Common method to take Screenshot of specific element
		public String getElementScreenshot(WebElement element, String screenshotName) throws IOException {
			String destination = System.getProperty("user.dir") + "/Screenshots/" + screenshotName + ".png";
			File srcFile = element.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(srcFile, new File(destination));
			return destination;
		}
		
		//Common method to switch to the alert and accept/dismiss it
		public void handleAlert(boolean accept) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.alertIsPresent());
				if (accept) {
					driver.switchTo().alert().accept();
				} else {
					driver.switchTo().alert().dismiss();
				}
		}
		
		
		//Common method to switch to the frame using WebElement
		public void switchToFrame(WebElement frameElement) {
			driver.switchTo().frame(frameElement);
		}
		
		//Common method to switch to the frame using Frame iD or Name
		public void switchToFrame(String frameIdOrName) {
			driver.switchTo().frame(frameIdOrName);
		}
		
		//Common method to switch back to the default content[Main Window] from frame
		public void switchToMainWindow() {
			driver.switchTo().defaultContent();
		}
	
}
