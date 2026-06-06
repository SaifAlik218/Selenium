package automationExercise;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import automationExercisePOM.SignupPage;

public class VerifyUserIsAbleToSignIn extends BaseTest {
	protected String className = this.getClass().getSimpleName();
	@Test
	public void newUserSignup() {
		String targetURL = "https://automationexercise.com/login";
		try { 
			SignupPage signup = new SignupPage(driver);
			signup.clickSignUpLink();
			explicitWait.until(ExpectedConditions.urlToBe(targetURL));
			System.out.println("User landed on signin page");
//					TakeScreenShot.sucessTakeScreenShot(driver, className);
		} catch (Exception e) {
			throw new RuntimeException("Failed to navigate to signin page", e);
		}
	}

}