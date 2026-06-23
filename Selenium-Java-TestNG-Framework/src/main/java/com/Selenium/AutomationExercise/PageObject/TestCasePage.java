package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class TestCasePage extends BasePage {
	public TestCasePage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//b[text()='Test Cases']")
	private WebElement testCaseFont;
	
	@FindBy(xpath = "//p[text()='Copyright © 2021 All rights reserved']")
	private WebElement verificationText;
	
	public TestCasePage waitForVisibilityTestCaseFont() {
		waitForVisibility(testCaseFont);
		return this;
	}
	public TestCasePage scrollToFooter()
	{
		scroll(verificationText);
		for (int i = 0; i < 5; i++) {
			js.executeScript("window.scrollBy(0,300);");
		}
		waitForVisibility(verificationText);
		return this;
	}
	public String getVerificationText()
	{
		return waitForVisibility(verificationText).getText();
	}
}
