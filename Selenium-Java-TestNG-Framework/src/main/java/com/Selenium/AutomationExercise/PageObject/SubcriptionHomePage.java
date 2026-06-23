package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class SubcriptionHomePage extends BasePage
{
	public SubcriptionHomePage(WebDriver driver) {
		super(driver);
//		PageFactory.initElements(driver,
	}
	
	@FindBy(id = "susbscribe_email")
	private WebElement enterEmail;
	
	@FindBy(id = "subscribe")
	private WebElement arrowButton;
	
	@FindBy(xpath = "//div[text()='You have been successfully subscribed!']")
	private WebElement sucessfulMsg;
	
	public SubcriptionHomePage enterEmailAddress(String email)
	{
		waitForVisibility(enterEmail).sendKeys(email);
		return this;
	}
	public SubcriptionHomePage clickArrowButton()
	{
		click(arrowButton);
		return this;
	}
	public SubcriptionHomePage successfullySubcribed()
	{
		waitForVisibility(sucessfulMsg).isDisplayed();
		return this;
	}
}
