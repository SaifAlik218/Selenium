package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.Selenium.AutomationExercise.Utility.DataProviderUtils;
import com.Selenium.AutomationExercise.Utility.RandomTestDataUtils;
import com.Selenium.AutomationExercise.Utility.SignupTestData;
import com.Selenium.AutomationExercise.PageObject.SignupPage;
import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.EnterNameAndAddressPage;

public class VerifyUserIsAbleToEnterNameAndAdress extends BaseTest {

//	static String className = VerifyUserIsAbleToEnterNameAndAdress.class.getSimpleName();


	@Test(groups = "Smoke",dataProvider = "Signup_Page", dataProviderClass = DataProviderUtils.class)
	public void enterUserAndEmailAddress(SignupTestData data)
	{
		SignupPage signup = new SignupPage(driver);
		signup.clickSignUpLink();
		try {
			EnterNameAndAddressPage nameAddressPage = new EnterNameAndAddressPage(driver);
			RandomTestDataUtils utils = new RandomTestDataUtils();
			boolean isDisplayed = nameAddressPage.enterUserName(data.userName).enterEmailAddress(utils.createEmailAddress())
					.clickSignupButton().isaccountInfoDisplayed();
			System.out.println("User details entered successfully : " + isDisplayed);
			System.out.println("status of account info " + nameAddressPage.isaccountInfoDisplayed());
			System.out.println("User successfully landed on sign up page");
//					TakeScreenShot.sucessTakeScreenShot(driver, className);
		} catch (Exception e) {
			throw new RuntimeException("Failed while entering signup details", e);
		}
	}

}
