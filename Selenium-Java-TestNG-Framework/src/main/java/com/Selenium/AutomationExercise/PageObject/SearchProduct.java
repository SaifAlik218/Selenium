package com.Selenium.AutomationExercise.PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class SearchProduct extends BasePage
{
	public SearchProduct(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//img[@alt='Website for automation practice']")
	private WebElement automationExerciseLogo;
	
	@FindBy(id = "search_product")
	private WebElement searchField;
	
	@FindBy(id= "submit_search")
	private WebElement searchButton;
	
	@FindBy(xpath = "//h2[text()='Searched Products']")
	private WebElement searchProductText;
	
	@FindBy(xpath = "//div[@class='productinfo text-center']/p")
	private List<WebElement>allProducts;
	
	@FindBy(xpath = "//h2[text()='Subscription']")
	private WebElement subscriptionText;
	
	public void automationExerciseLogo()
	{
		waitForVisibility(automationExerciseLogo);
	}
	public SearchProduct searchField(String product)
	{
		waitForVisibility(searchField);
		searchField.sendKeys(product);
		return this;
	}
	public SearchProduct clickSearchButton()
	{
		click(searchButton);
		return this;
	}
	public SearchProduct isSearchProductDisplayed()
	{
		waitForVisibility(searchProductText).isDisplayed();
		return this;
	}
	public SearchProduct scrollToSubscriptionText()
	{
		waitForVisibility(subscriptionText);
		scroll(subscriptionText);
		return this;
	}
	public String getSubscriptionText()
	{
		waitForVisibility(subscriptionText);
		return subscriptionText.getText();
	}
	public List<WebElement> allProducts()
	{
		return waitForVisibilityElements(allProducts);	 
	}
}
