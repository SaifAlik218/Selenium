package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class AccountCreatedPage extends BasePage {
	public AccountCreatedPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//b[text()='Account Created!']")
	private WebElement accountCreationText;
	
	@FindBy(xpath = "//a[text()='Continue']")
	private WebElement continueButton;

	public boolean isAccountCreationDisplayed() {
		waitForVisibility(accountCreationText);
		return accountCreationText.isDisplayed();
	}
	public AccountCreatedPage clickContinueBotton()
	{
		click(continueButton);
		return this;
	}
}
