package automationExercise;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import automationExercise.DataProviderUtilsAutomationExercise.DataProviderUtils;
import automationExercise.DataProviderUtilsAutomationExercise.SignupTestData;
import automationExercisePOM.EnterNameAndAddressPage;
import automationExercisePOM.SignupPage;

public class VerifyUserIsAbleToEnterNameAndAdress extends BaseTest {

	static String className = VerifyUserIsAbleToEnterNameAndAdress.class.getSimpleName();
	
	@BeforeMethod
	public void navigateToSignupPage()
	{
		SignupPage signup = new SignupPage(driver);
		signup.clickSignUpLink();
	}

	@Test(dataProvider = "Signup_Page", dataProviderClass = DataProviderUtils.class)
	public void enterUserAndEmailAddress(SignupTestData data) {
		try {
			EnterNameAndAddressPage nameAddressPage = new EnterNameAndAddressPage(driver);
			nameAddressPage.userName(data.userName);
			nameAddressPage.enterEmailAddress(createEmailAddress());
			nameAddressPage.clickSignupButton();
			System.out.println("User details entered successfully");
			System.out.println("status of account info "+ nameAddressPage.isaccountInfoDisplayed());
			System.out.println("User successfully landed on sign up page");
//					TakeScreenShot.sucessTakeScreenShot(driver, className);
		} catch (Exception e) {
			throw new RuntimeException("Failed while entering signup details", e);
		}
	}

}
