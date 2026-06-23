package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.SubscriptionOnCartPage;


public class VerifySubscriptionOnCartPage extends BaseTest {
	protected static String cartPageURL = "https://automationexercise.com/view_cart";
	protected static String className = VerifySubscriptionOnCartPage.class.getSimpleName();

	@Test
	public void subcriptionCartPage() {
		SubscriptionOnCartPage cartPage = new SubscriptionOnCartPage(driver);
		try {
			cartPage.clickCartLink();
			cartPage(cartPage);
		} catch (Exception e) {
			throw new RuntimeException("Failed to find the subcriptionCartPage", e);
		}
	}

	public void cartPage(SubscriptionOnCartPage cartPage) throws IOException {
		try {
			explicitWait.until(ExpectedConditions.urlToBe(cartPageURL));
			softAssert.assertEquals(cartPage.isSubscriptionTextDisplay(), "Failed to find the expected text, But found:",cartPage.isSubscriptionTextDisplay());
//			System.out.println("Expected text is present in the webpage :" + cartPage.isSubscriptionTextDisplay());
//			TakeScreenShot.sucessTakeScreenShot(driver, className);
		} catch (Exception e) {
//			TakeScreenShot.failTakeScreenShot(driver, className);
			System.out.println("Expected text is not present in the webpage: " + driver.getCurrentUrl());
			throw new RuntimeException("Failed to find the subcription on Cart Page", e);
		}
	}
}
