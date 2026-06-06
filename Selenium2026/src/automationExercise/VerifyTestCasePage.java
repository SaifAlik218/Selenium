package automationExercise;

import org.testng.annotations.Test;

import automationExercisePOM.TestCasePage;

public class VerifyTestCasePage extends BaseTest {
	protected static String testCasePage = "https://automationexercise.com/test_cases";
	@Test
	public void testCasePage() throws InterruptedException {
		TestCasePage testcasepage = new TestCasePage(driver);
		driver.navigate().to(testCasePage);
		testcasepage.waitForVisibilityTestCaseFont();
		testcasepage.scrollToFooter();
		System.out.println("Footer verified: " + testcasepage.getVerificationText());
	}
}
