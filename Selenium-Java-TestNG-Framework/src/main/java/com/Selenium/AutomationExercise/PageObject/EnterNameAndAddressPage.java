package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class EnterNameAndAddressPage extends BasePage {
	@FindBy(xpath = "//input[@placeholder='Name']")
	private WebElement username;

	@FindBy(xpath = "(//input[@placeholder='Email Address'])[2]")
	private WebElement emailAddress;

	@FindBy(xpath = "//button[text()='Signup']")
	private WebElement signupButton;

	@FindBy(xpath = "//b[text()='Enter Account Information']")
	private WebElement accountInfo;

	public EnterNameAndAddressPage(WebDriver driver) {
		super(driver);
	}

	public EnterNameAndAddressPage enterUserName(String userName) {
		explicitwait.until(ExpectedConditions.visibilityOf(username));
		username.sendKeys(userName);
		return this;
	}

	public EnterNameAndAddressPage enterEmailAddress(String email) {
		explicitwait.until(ExpectedConditions.visibilityOf(emailAddress));
		emailAddress.sendKeys(email);
		return this;
	}

	public EnterNameAndAddressPage clickSignupButton() {
		explicitwait.until(ExpectedConditions.elementToBeClickable(signupButton));
		signupButton.click();
		return this;
	}

	public boolean isaccountInfoDisplayed() {
		return explicitwait.until(ExpectedConditions.visibilityOf(accountInfo)).isDisplayed();
	}
}
