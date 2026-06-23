package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.AddToCartPage;
import com.Selenium.AutomationExercise.PageObject.AllProductPage;
import com.Selenium.AutomationExercise.PageObject.SignupPage;

public class VerifyUserIsAbleToAddProductToCart extends BaseTest
{
	@Test
	public void viewProduct()
	{
		SignupPage signup = new SignupPage(driver);
		AllProductPage product = new AllProductPage(driver);
		softAssert.assertTrue(signup.isHomeTabDisplayed(), "Failed to load the home tab");
		product.scrollToBlueTop().clickBlueTopProduct();
		AddToCartPage cart = new AddToCartPage(driver);
		cart.setQuantity("5").clickAddToCart();
	}
	

}
