package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.SearchProduct;
import com.Selenium.AutomationExercise.PageObject.SubcriptionHomePage;
import com.Selenium.AutomationExercise.Utility.RandomTestDataUtils;

public class VerifySubscriptionHomePage extends BaseTest {
	@Test
	public void subscriptionHome() {
		SearchProduct product = new SearchProduct(driver);
		RandomTestDataUtils utils = new RandomTestDataUtils();
		SubcriptionHomePage subcriptionHomePage = new SubcriptionHomePage(driver);
		try {
			product.scrollToSubscriptionText();
			softAssert.assertEquals(product.getSubscriptionText(), "SUBSCRIPTION",
					"Subscription heading validation failed");
			subcriptionHomePage.enterEmailAddress(utils.createEmailAddress()).clickArrowButton();
			softAssert.assertEquals(subcriptionHomePage.successfullySubcribed(), "Failed to find the sucessful msg");
			softAssert.assertAll();
		} catch (Exception e) {
			throw new RuntimeException("Failed to find the subcription msg", e);
		}
	}
}
