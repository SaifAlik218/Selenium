package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.SignupPage;

public class VerifyUserIsAbleToSignIn extends BaseTest {
	protected String className = this.getClass().getSimpleName();
	@Test(groups = "Smoke")
	public void newUserSignup() {
		try { 
			SignupPage signup = new SignupPage(driver);
			softAssert.assertTrue(signup.isHomeTabDisplayed(),"Failed to displayed the Home tab");
			signup.clickSignUpLink();
			explicitWait.until(ExpectedConditions.urlToBe(getConfig("loginURL")));
			System.out.println("User landed on signin page");
//					TakeScreenShot.sucessTakeScreenShot(driver, className);
			softAssert.assertAll();
		} catch (Exception e) {
			throw new RuntimeException("Failed to navigate to signin page", e);
		}
	}

}