package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class AddToCartPage extends BasePage
{
	public AddToCartPage(WebDriver driver)
	{
		super(driver);
	}
	@FindBy(id = "quantity")
	private WebElement quantity;
	
	@FindBy(className = "disabled")
	private WebElement quantityCount;
	
	@FindBy(xpath = "//button[@type='button']")
	private WebElement addtoCart;
	
	public AddToCartPage setQuantity(String count) 
	{
		waitForVisibility(quantity);
		quantity.sendKeys(count);
		return this;
	}
	public boolean verifyQuantity()
	{
		waitForVisibility(quantityCount);
		return quantityCount.isDisplayed();
	}
	public AddToCartPage clickAddToCart()
	{
		click(addtoCart);
		return this;
	}
}
