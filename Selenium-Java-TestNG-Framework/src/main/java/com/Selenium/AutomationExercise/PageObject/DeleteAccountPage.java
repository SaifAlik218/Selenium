package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class DeleteAccountPage extends BasePage 
{
	
	public DeleteAccountPage(WebDriver driver)
	{
		super(driver);
	}
	@FindBy(xpath = "//a[contains(text(),' Logged in as ')]")
	private WebElement logginAs;
	
	@FindBy(xpath = "//a[text()=' Delete Account']")
	private WebElement deleteAccount;
	
	@FindBy(xpath = "//b[text()='Account Deleted!']")
	private WebElement isAccountDeletedDisplayed;
	
	public boolean isLogginAsDisplayed()
	{
		waitForVisibility(logginAs);
		return logginAs.isDisplayed();
	}
	public DeleteAccountPage clickDeleteAccBotton()
	{
		click(deleteAccount);
		return this;
	}
}
