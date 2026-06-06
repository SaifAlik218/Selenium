package automationExercisePOM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignupPage
{
	@FindBy(xpath = "//a[@href='/login']")
	private WebElement signUpLink;
	private WebDriver driver;
	private WebDriverWait explicitwait;
	
	public SignupPage(WebDriver driver)
	{
		this.driver = driver;
		this.explicitwait = new WebDriverWait(driver, Duration.ofSeconds(5)); 
		PageFactory.initElements(driver,this);
	}
//	public WebElement getSignuplink()
//	{
//		return signUpLink;
//	}
	public void clickSignUpLink()
	{
		explicitwait.until(ExpectedConditions.elementToBeClickable(signUpLink)).click();
	}
}
