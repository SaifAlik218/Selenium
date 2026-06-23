package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import com.Selenium.AutomationExercise.PageObject.SignupPage;
import com.Selenium.AutomationExercise.PageObject.UserDetailsPage;
import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.AccountCreatedPage;
import com.Selenium.AutomationExercise.PageObject.DeleteAccountPage;
import com.Selenium.AutomationExercise.PageObject.EnterNameAndAddressPage;

import com.Selenium.AutomationExercise.Utility.DataProviderUtils;
import com.Selenium.AutomationExercise.Utility.RandomTestDataUtils;
import com.Selenium.AutomationExercise.Utility.SignupTestData;

public class VerifyUserIsAbleToEnterDetails extends BaseTest {
//	protected static String signPageURL = "https://automationexercise.com/signup";
//	protected static String targetURL = "https://automationexercise.com/account_created";
	protected UserDetailsPage userDetails;

	@BeforeMethod
	public void navigateToSignupPage(Object[] args) {

		SignupPage signup = new SignupPage(driver);
		RandomTestDataUtils utils = new RandomTestDataUtils();
		SignupTestData data = (SignupTestData) args[0];// this is used to point to data provider that only 1st object
														// value needs to be fetched
		signup.clickSignUpLink();// because email address gets generated during runtime randomly
		EnterNameAndAddressPage nameAddressPage = new EnterNameAndAddressPage(driver);
		nameAddressPage.enterUserName(data.userName).enterEmailAddress(utils.createEmailAddress()).clickSignupButton();
		userDetails = new UserDetailsPage(driver);
	}

	@Test(dataProvider = "Signup_Page", dataProviderClass = DataProviderUtils.class)
	public void enterUserDetails(SignupTestData data) {

		try {
			explicitWait.until(ExpectedConditions.urlToBe(getConfig("signPageURL")));
			enterPersonalDetails(data);
			selectDOB(data);
			enterAddress(data);
			createAccount();
			verifyAccountPage();
			deleteAccount();
		} catch (Exception e) {
			throw new RuntimeException("Test failed: " + e.getMessage(), e);
		}
	}

	public void enterPersonalDetails(SignupTestData data) {
		String enteredUsername = userDetails.getUserName();
		softAssert.assertTrue(enteredUsername.contains(data.userName), "Username - mismatched, Expected to contain: "
				+ data.userName + " but current userName:" + enteredUsername);
//		if (enteredUsername.contains(data.userName)) {
//			System.out.println(enteredUsername + " User name field has correct name");
//		} else {
//			System.out.println(enteredUsername + " incorrect user name");
//		}
		userDetails.clickTitleRadioButton();
		softAssert.assertFalse(userDetails.isEmailEnabled(),
				"Email address field is disabled, But found: " + userDetails.isEmailEnabled());
		userDetails.scrollToFirstName().enterPassword(data.password);
//		userDetails.enterPassword(data.password);
	}

	public void selectDOB(SignupTestData data) {
		userDetails.selectDay(data.dayIndex).selectMonth(data.month).selectYear(data.year).clicknewsletterCheckBox()
				.clickoptionsCheckBox();
//		userDetails.selectMonth(data.month);
//		userDetails.selectYear(data.year);
//		userDetails.clicknewsletterCheckBox();
//		userDetails.clickoptionsCheckBox();
	}

	public void enterAddress(SignupTestData data) {
		userDetails.enterFirstName(data.userName).enterlastName(data.lastName)
				.enterCompanyDomain(data.companyDomainName).enterAddress1(data.address).enterAddress2(data.address)
				.selectCountry(data.country).enterState(data.stateName).enterCity(data.cityName)
				.enterZipcode(data.zipCodeValue).enterMobileNumber(data.mobileNumber);
//		userDetails.enterlastName(data.lastName);
//		userDetails.enterCompanyDomain(data.companyDomainName);
//		userDetails.enterAddress1(data.address);
//		userDetails.enterAddress2(data.address);
//		userDetails.selectCountry(data.country);
//		userDetails.enterState(data.stateName);
//		userDetails.enterCity(data.cityName);
//		userDetails.enterZipcode(data.zipCodeValue);
//		userDetails.enterMobileNumber(data.mobileNumber);
	}

	public void createAccount() {
		userDetails.clickCreateAccountCTA();
		System.out.println("Account has created sucessfully");
	}

	public void verifyAccountPage() throws Exception {
		AccountCreatedPage acp = new AccountCreatedPage(driver);
		explicitWait.until(ExpectedConditions.urlToBe(getConfig("accountCreatedURL")));
		softAssert.assertEquals(driver.getCurrentUrl(), getConfig("accountCreatedURL"), "Account creation failed");
		System.out.println("User has successfully landed on confirmation page");
		softAssert.assertTrue(acp.isAccountCreationDisplayed(), "Failed to display the account text");
		acp.clickContinueBotton();
		softAssert.assertAll();
	}

	public void deleteAccount() 
	{
		DeleteAccountPage delete = new DeleteAccountPage(driver);
		AccountCreatedPage acp = new AccountCreatedPage(driver);
		softAssert.assertTrue(delete.isLogginAsDisplayed(), "Failed to display loggin as button");
		Assert.assertEquals(delete.clickDeleteAccBotton(), "Failed to delete user account");
		acp.clickContinueBotton();
		softAssert.assertAll();
	}
}
