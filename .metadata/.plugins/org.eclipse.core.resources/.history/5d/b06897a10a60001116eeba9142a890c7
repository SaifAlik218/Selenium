package automationExercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import automationExercise.DataProviderUtilsAutomationExercise.DataProviderUtils;
import automationExercise.DataProviderUtilsAutomationExercise.SignupTestData;

public class VerifyUserIsAbleToEnterNameAndAdress extends VerifyUserIsAbleToSignIn {

	static String className = VerifyUserIsAbleToEnterNameAndAdress.class.getSimpleName();

	@Test(dataProvider = "Signup_Page", dataProviderClass = DataProviderUtils.class)
	public void enterUserAndEmailAddress(SignupTestData data) {
		newUserSignup();
		try {
			explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Name']")))
					.sendKeys(data.userName);
			explicitWait
					.until(ExpectedConditions
							.visibilityOfElementLocated(By.xpath("(//input[@placeholder='Email Address'])[2]")))
					.sendKeys(createEmailAddress());
			WebElement signUpButton = explicitWait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Signup']")));
//				TakeScreenShot.sucessTakeScreenShot(driver, className);
			signUpButton.click();
			System.out.println("User details entered successfully");
			WebElement accountInfoText = explicitWait.until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//b[text()='Enter Account Information']")));
			System.out.println("User successfully landed on sign up page");
//					TakeScreenShot.sucessTakeScreenShot(driver, className);
		} catch (Exception e) {
			throw new RuntimeException("Failed while entering signup details", e);
		}
	}

}
