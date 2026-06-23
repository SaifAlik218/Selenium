package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class SignupPage extends BasePage
{
	@FindBy(xpath = "//a[@href='/login']")
	private WebElement signUpLink;
	@FindBy(xpath = "//a[text()=' Home']")
	private WebElement homeTab;
	public SignupPage(WebDriver driver)
	{
		super(driver);
//		this.driver = driver;
//		this.explicitwait = new WebDriverWait(driver, Duration.ofSeconds(5)); 
//		PageFactory.initElements(driver,this);
	}
//	public WebElement getSignuplink()
//	{
//		return signUpLink;
//	}
	public boolean isHomeTabDisplayed()
	{
		waitForVisibility(homeTab);
		return homeTab.isDisplayed();	
	}
	public SignupPage clickSignUpLink()
	{
//		explicitwait.until(ExpectedConditions.elementToBeClickable(signUpLink));s
		click(signUpLink);
		return this;
	}
}
