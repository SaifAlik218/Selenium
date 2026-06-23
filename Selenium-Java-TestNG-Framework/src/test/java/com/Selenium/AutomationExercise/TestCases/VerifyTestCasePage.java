package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.TestCasePage;

public class VerifyTestCasePage extends BaseTest {
	protected static String testCasePage = "https://automationexercise.com/test_cases";
	@Test
	public void testCasePage() throws InterruptedException {
		TestCasePage testcasepage = new TestCasePage(driver);
		driver.navigate().to(testCasePage);
		testcasepage.waitForVisibilityTestCaseFont().scrollToFooter();
		System.out.println("Footer verified: " + testcasepage.getVerificationText());
	}
}
