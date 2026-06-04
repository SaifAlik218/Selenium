package automationExercise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import automationExercise.DataProviderUtilsAutomationExercise.DataProviderUtils;
import automationExercise.DataProviderUtilsAutomationExercise.SignupTestData;

public class VerifyUserIsAbleToEnterDetails extends VerifyUserIsAbleToEnterNameAndAdress {
	protected static String signPageURL = "https://automationexercise.com/signup";
	protected static String targetURL = "https://automationexercise.com/account_created";

	@Test(dataProvider = "Signup_Page", dataProviderClass = DataProviderUtils.class)
	public void enterUserDetails(SignupTestData data) {
		try {
			explicitWait.until(ExpectedConditions.urlToBe(signPageURL));
				enterPersonalDetails(data);
				selectDOB(data);
				enterAddress(data);
				createAccount();
				verifyAccount();
			}
		 catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void enterPersonalDetails(SignupTestData data) {
		WebElement userNameField = fluentwait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
		String enteredUsername = userNameField.getAttribute("value");
		if (enteredUsername.contains(data.userName)) {
			System.out.println(enteredUsername + " User name field has correct name");
		} else {
			System.out.println(enteredUsername + " incorrect user name");
		}
		WebElement titleRadioButton = fluentwait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='Mr']")));
		explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Mr']")));
		titleRadioButton.click();
		WebElement emailAddressField = explicitWait
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
		if (!emailAddressField.isEnabled()) {
			System.out.println("Email address field is disabled");
		} else {
			System.out.println("Email address field is enabled");
		}
		WebElement scroll = driver.findElement(By.xpath("//label[text()='First name ']"));
		Point locationOfFirstName = scroll.getLocation();
		int x = locationOfFirstName.getX();
		int y = locationOfFirstName.getY();
		js.executeScript("window.scrollBy(arguments[0],arguments[1])", x, y);
		WebElement passwordField = fluentwait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		passwordField.sendKeys(data.password);
	}

	public void selectDOB(SignupTestData data) {
		WebElement dayDropdown = fluentwait.until(ExpectedConditions.elementToBeClickable(By.id("days")));
		Select selectDayDropDown = new Select(dayDropdown);
		selectDayDropDown.selectByVisibleText(data.dayIndex);
		;
		WebElement monthDropDown = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("months")));
		Select selectMonthDropDown = new Select(monthDropDown);
		selectMonthDropDown.selectByVisibleText(data.month);
		WebElement yearDropDown = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("years")));
		Select selectYearDropDown = new Select(yearDropDown);
		selectYearDropDown.selectByVisibleText(data.year);
		WebElement newsLetterCheckBox = explicitWait
				.until(ExpectedConditions.elementToBeClickable(By.id("newsletter")));
		WebElement receiveOptionsCheckBox = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("optin")));
		receiveOptionsCheckBox.click();
		newsLetterCheckBox.click();
	}

	public void enterAddress(SignupTestData data) {
		WebElement firstNameTextField = explicitWait
				.until(ExpectedConditions.elementToBeClickable(By.id("first_name")));
		js.executeScript("arguments[0].scrollIntoView(true);", firstNameTextField);
		firstNameTextField.sendKeys(data.userName);
		WebElement lastNameTextField = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("last_name")));
		lastNameTextField.sendKeys(data.lastName);
		WebElement companyName = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("company")));
		companyName.sendKeys(data.companyDomainName);
		WebElement address1 = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("address1")));
		address1.sendKeys(data.address);
		WebElement address2 = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("address2")));
		address2.sendKeys(data.address);
		WebElement countryDropDown = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("country")));
		Select selectCountryDropdown = new Select(countryDropDown);
		selectCountryDropdown.selectByVisibleText(data.country);
		WebElement state = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("state")));
		state.sendKeys(data.stateName);
		WebElement city = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("city")));
		city.sendKeys(data.cityName);
		WebElement zipcode = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("zipcode")));
		zipcode.sendKeys(data.zipCodeValue);
		WebElement mobileNumberField = explicitWait
				.until(ExpectedConditions.elementToBeClickable(By.id("mobile_number")));
		mobileNumberField.sendKeys(data.mobileNumber);
	}

	public void createAccount() {
		WebElement createAccountCTA = explicitWait
				.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-default")));
		js.executeScript("arguments[0].scrollIntoView(true);", createAccountCTA);
		createAccountCTA.click();
		System.out.println("Account has created sucessfully");
	}

	public void verifyAccount() {
		explicitWait.until(ExpectedConditions.urlToBe(targetURL));
		if (driver.getCurrentUrl().equals(targetURL)) {
			System.out.println("User has successfully landed on confirmation page");
		} else {
			throw new RuntimeException("Account creation failed");
		}
	}
//	@Override
//	@Test(enabled = false)
//	public void newUserSignup()
//	{
//		
//	}
}
