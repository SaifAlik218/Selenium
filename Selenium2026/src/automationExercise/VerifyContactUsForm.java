package automationExercise;

import java.time.Duration;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import automationExercise.DataProviderUtilsAutomationExercise.DataProviderUtils;
import automationExercise.DataProviderUtilsAutomationExercise.SignupTestData;
import locator.PreCondition;

public class VerifyContactUsForm extends BaseTest {
	protected static String expectedText = "Success! Your details have been submitted successfully.";
	protected static String contactUs_URL = "https://automationexercise.com/contact_us";

	@Test(dataProvider = "Signup_Page", dataProviderClass = DataProviderUtils.class)
	public void contactUsForm(SignupTestData data) {
		explicitWait.until(ExpectedConditions.urlToBe(contactUs_URL));
		driver.navigate().to(contactUs_URL);
		try {
			WebElement nameTextField = explicitWait.until(ExpectedConditions.elementToBeClickable(By.name("name")));
			nameTextField.sendKeys(data.userName);
			WebElement emailTextField = explicitWait.until(ExpectedConditions.elementToBeClickable(By.name("email")));
			emailTextField.sendKeys(createEmailAddress());
			WebElement subjectTextField = explicitWait
					.until(ExpectedConditions.elementToBeClickable(By.name("subject")));
			subjectTextField.sendKeys(getLorem());
			explicitWait
					.until(ExpectedConditions.elementToBeClickable(By.name("message"))).sendKeys(getLorem());
			WebElement uploadFile = explicitWait.until(ExpectedConditions.elementToBeClickable(By.name("upload_file")));
			js.executeScript("arguments[0].scrollIntoView(false)", uploadFile);
			uploadFile.sendKeys("/Users/testuser/Desktop/Screenshot 2026-05-17 at 6.23.56 PM.png");
			explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='submit']"))).click();
			Alert alert = explicitWait.until(ExpectedConditions.alertIsPresent());
			alert.accept();
			WebElement successText = driver
					.findElement(By.xpath("(//div[contains(text(),'Success! Your details have')])[1]"));
			if (successText.getText().contains(expectedText)) {
				System.out.println("User has submitted the contact us form sucessfully");
			} else {
				System.out.println("user failed to submit the contact us form");
			}
		} catch (Exception e) {
			System.out.println("No alert popup continuing....");
		}
	}

	public static String getLorem() {
		return "Lorem ipsum dolor sit amet, consectetur adipiscing elit, "
				+ "sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.";
	}
}
