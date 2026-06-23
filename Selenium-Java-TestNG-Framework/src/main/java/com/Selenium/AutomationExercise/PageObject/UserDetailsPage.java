package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class UserDetailsPage extends BasePage
{
	@FindBy(id = "name")
	private WebElement userName;
	
	@FindBy(xpath = "//input[@value='Mr']")
	private WebElement titleRadioButton;
	
	@FindBy(id = "email")
	private WebElement email;
	
	@FindBy(xpath = "//label[text()='First name ']")
	private WebElement scrollToFirstName;
	
	@FindBy(id = "password")
	private WebElement password;
	
	@FindBy(id = "days")
	private WebElement days;
	
	@FindBy(id = "months")
	private WebElement months;
	
	@FindBy(id = "years")
	private WebElement years;
	
	@FindBy(id = "newsletter")
	private WebElement newsletter;
	
	@FindBy(id = "optin")
	private WebElement optionsCheckBox;
	
	@FindBy(id = "first_name")
	private WebElement firstName;
	
	@FindBy(id = "last_name")
	private WebElement lastName;
	
	@FindBy(id = "company")
	private WebElement companyDomain;
	
	@FindBy(id = "address1")
	private WebElement address1;
	
	@FindBy(id = "address2")
	private WebElement address2;
	
	@FindBy(id = "country")
	private WebElement country;
	
	@FindBy(id = "state")
	private WebElement state;
	
	@FindBy(id = "city")
	private WebElement city;
	
	@FindBy(id = "zipcode")
	private WebElement zipcode;
	
	@FindBy(id = "mobile_number")
	private WebElement mobileNumber;
	
	@FindBy(css = ".btn.btn-default")
	private WebElement createAccountCTA;
	
	public UserDetailsPage(WebDriver driver)
	{
		super(driver);
	}
	public String getUserName()
	{
		explicitwait.until(ExpectedConditions.visibilityOf(userName));
		return userName.getAttribute("value");
	}
	public void clickTitleRadioButton()
	{
		explicitwait.until(ExpectedConditions.elementToBeClickable(titleRadioButton));
		titleRadioButton.click();
	}
	public boolean isEmailEnabled()
	{
		explicitwait.until(ExpectedConditions.visibilityOf(email));
		return email.isEnabled();
	}
	public UserDetailsPage scrollToFirstName()
	{
		explicitwait.until(ExpectedConditions.visibilityOf(scrollToFirstName));
		js.executeScript("arguments[0].scrollIntoView(true);", scrollToFirstName);
		return this;
	}
	public UserDetailsPage enterPassword(String passWord)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(password));
		password.sendKeys(passWord);
		return this;
	}
	public UserDetailsPage selectDay(String day)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(days));
		Select selectDayDropDown = new Select(days);
		selectDayDropDown.selectByVisibleText(day);
		return this;
	}
	public UserDetailsPage selectMonth(String month)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(months));
		Select monthDropDown = new Select(months);
		monthDropDown.selectByVisibleText(month);
		return this;
	}
	public UserDetailsPage selectYear(String year)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(years));
		Select selectYearDropDown = new Select(years);
		selectYearDropDown.selectByVisibleText(year);
		return this;
	}
	public UserDetailsPage clicknewsletterCheckBox()
	{
		explicitwait.until(ExpectedConditions.elementToBeClickable(newsletter));
		newsletter.click();
		return this;
	}
	public UserDetailsPage clickoptionsCheckBox()
	{
		explicitwait.until(ExpectedConditions.elementToBeClickable(optionsCheckBox));
		optionsCheckBox.click();
		return this;
	}
	public UserDetailsPage enterFirstName(String firstname)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(firstName));
		js.executeScript("arguments[0].scrollIntoView(true);", firstName);
		firstName.sendKeys(firstname);
		return this;
	}
	public UserDetailsPage enterlastName(String lastname)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(lastName));
		lastName.sendKeys(lastname);
		return this;
	}
	public UserDetailsPage enterCompanyDomain(String companyName)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(companyDomain));
		companyDomain.sendKeys(companyName);
		return this;
	}
	public UserDetailsPage enterAddress1(String address_1)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(address1));
		address1.sendKeys(address_1);
		return this;
	}
	public UserDetailsPage enterAddress2(String address_2)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(address2));
		address2.sendKeys(address_2);
		return this;
	}
	public UserDetailsPage selectCountry(String countryName)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(country));
		country.sendKeys(countryName);
		return this;
	}
	public UserDetailsPage enterState(String stateName)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(state));
		state.sendKeys(stateName);
		return this;
	}
	public UserDetailsPage enterCity(String cityName)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(city));
		city.sendKeys(cityName);
		return this;
	}
	public UserDetailsPage enterZipcode(String zipcodeVal)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(zipcode));
		zipcode.sendKeys(zipcodeVal);
		return this;
	}
	public UserDetailsPage enterMobileNumber(String mobile_Number)
	{
		explicitwait.until(ExpectedConditions.visibilityOf(mobileNumber));
		mobileNumber.sendKeys(mobile_Number);
		return this;
	}
	public void clickCreateAccountCTA()
	{
		explicitwait.until(ExpectedConditions.elementToBeClickable(createAccountCTA));
//		js.executeScript("arguments[0].scrollIntoView(true);", createAccountCTA);
		scroll(createAccountCTA);
		createAccountCTA.click();
	}
}
