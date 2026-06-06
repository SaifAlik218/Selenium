package automationExercise;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import automationExercise.DataProviderUtilsAutomationExercise.DataProviderUtils;
import automationExercise.DataProviderUtilsAutomationExercise.SignupTestData;
import automationExercisePOM.EnterNameAndAddressPage;
import automationExercisePOM.SignupPage;
import automationExercisePOM.UserDetailsPage;

public class VerifyUserIsAbleToEnterDetails extends BaseTest {
	protected static String signPageURL = "https://automationexercise.com/signup";
	protected static String targetURL = "https://automationexercise.com/account_created";
	protected UserDetailsPage userDetails;

	@BeforeMethod
	public void navigateToSignupPage(Object[] args) {

		SignupPage signup = new SignupPage(driver);
		SignupTestData data = (SignupTestData) args[0];// this is used to point to data provider that only 1st object value needs to be fetched
		signup.clickSignUpLink();// because email address gets generated during runtime randomly
		EnterNameAndAddressPage nameAddressPage = new EnterNameAndAddressPage(driver);
		nameAddressPage.userName(data.userName);
		nameAddressPage.enterEmailAddress(createEmailAddress());
		nameAddressPage.clickSignupButton();
		userDetails = new UserDetailsPage(driver);
	}

	@Test(dataProvider = "Signup_Page", dataProviderClass = DataProviderUtils.class)
	public void enterUserDetails(SignupTestData data) {

		try {
			explicitWait.until(ExpectedConditions.urlToBe(signPageURL));
			enterPersonalDetails(data);
			selectDOB(data);
			enterAddress(data);
			createAccount();
			verifyAccountPage();
		} catch (Exception e) {
			throw new RuntimeException("Test failed: " + e.getMessage(), e);
		}
	}

	public void enterPersonalDetails(SignupTestData data) {
		String enteredUsername = userDetails.getUserName();
		if (enteredUsername.contains(data.userName)) {
			System.out.println(enteredUsername + " User name field has correct name");
		} else {
			System.out.println(enteredUsername + " incorrect user name");
		}
		userDetails.clickTitleRadioButton();
		if (!userDetails.isEmailEnabled()) {
			System.out.println("Email address field is disabled");
		} else {
			System.out.println("Email address field is enabled");
		}
		userDetails.scrollToFirstName();
		userDetails.enterPassword(data.password);
	}

	public void selectDOB(SignupTestData data) {
		userDetails.selectDay(data.dayIndex);
		userDetails.selectMonth(data.month);
		userDetails.selectYear(data.year);
		userDetails.clicknewsletterCheckBox();
		userDetails.clickoptionsCheckBox();
	}

	public void enterAddress(SignupTestData data) {
		userDetails.enterFirstName(data.userName);
		userDetails.enterlastName(data.lastName);
		userDetails.enterCompanyDomain(data.companyDomainName);
		userDetails.enterAddress1(data.address);
		userDetails.enterAddress2(data.address);
		userDetails.selectCountry(data.country);
		userDetails.enterState(data.stateName);
		userDetails.enterCity(data.cityName);
		userDetails.enterZipcode(data.zipCodeValue);
		userDetails.enterMobileNumber(data.mobileNumber);
	}

	public void createAccount() {
		userDetails.clickCreateAccountCTA();
		System.out.println("Account has created sucessfully");
	}

	public void verifyAccountPage() {
		explicitWait.until(ExpectedConditions.urlToBe(targetURL));
		if (driver.getCurrentUrl().equals(targetURL)) {
			System.out.println("User has successfully landed on confirmation page");
		} else {
			throw new RuntimeException("Account creation failed");
		}
	}
}
