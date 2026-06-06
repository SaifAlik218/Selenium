package automationExercisePOM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnterNameAndAddressPage {
	protected WebDriver driver;
	protected WebDriverWait explicitwait;
	@FindBy(xpath = "//input[@placeholder='Name']")
	private WebElement username;

	@FindBy(xpath = "(//input[@placeholder='Email Address'])[2]")
	private WebElement emailAddress;

	@FindBy(xpath = "//button[text()='Signup']")
	private WebElement signupButton;

	@FindBy(xpath = "//b[text()='Enter Account Information']")
	private WebElement accountInfo;

	public EnterNameAndAddressPage(WebDriver driver) {
		this.driver = driver;
		this.explicitwait = new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}

	public void userName(String userName) {
		explicitwait.until(ExpectedConditions.visibilityOf(username));
		username.sendKeys(userName);
	}

	public void enterEmailAddress(String email) {
		explicitwait.until(ExpectedConditions.visibilityOf(emailAddress));
		emailAddress.sendKeys(email);
	}

	public void clickSignupButton() {
		explicitwait.until(ExpectedConditions.elementToBeClickable(signupButton));
		signupButton.click();
	}

	public boolean isaccountInfoDisplayed() {
		return explicitwait.until(ExpectedConditions.visibilityOf(accountInfo)).isDisplayed();
	}
}
