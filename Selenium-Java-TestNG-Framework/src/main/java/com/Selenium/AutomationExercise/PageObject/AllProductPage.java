package com.Selenium.AutomationExercise.PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class AllProductPage extends BasePage 
{	
	public AllProductPage(WebDriver driver)
	{
		super(driver);
	}
	@FindBy(xpath = "//h2[text()='Blue Top']")
	private WebElement blueTopProduct;
	
	@FindBy(xpath = "//p[text()='Category: Women > Tops']")
	private WebElement category;
	
	@FindBy(xpath = "//span[text()='Rs. 500']")
	private WebElement productPrice;
	
	@FindBy(xpath = "//b[text()='Availability:']")
	private WebElement productAvailability;
	
	@FindBy(xpath = "//p[contains(text(),'In Stock')]")
	private WebElement productStock;
	
	@FindBy(xpath = "//b[text()='Condition:']")
	private WebElement productCondition;
	
	@FindBy(xpath = "//p[contains(text(),'New')]")
	private WebElement productConditionNew;
	
	@FindBy(xpath = "//b[text()='Brand:']")
	private WebElement brand;
	
	@FindBy(xpath = "//p[contains(text(),'Polo')]")
	private WebElement brandName;
	
	@FindBy(xpath = "//a[@href='/product_details/1']")
	private WebElement viewBlueTopProduct;
	
	@FindBy(xpath = "(//i[@class='fa fa-shopping-cart'])[2]")
	private WebElement addToCartblueTop;
	
	@FindBy(xpath = "//a[@href='/products']")
	private WebElement productionButton;
	
	@FindBy(xpath = "//h2[text()='All Products']")
	private WebElement allProductText;
	
	@FindBy(xpath = "//div[@class='productinfo text-center']")
	private List<WebElement> allProducts;
	
	public String isAllProductDisplayed()
	{
		allProductText.isDisplayed();
		return allProductText.getText();	 
	}
	
	public AllProductPage clickProductButton()
	{
		click(productionButton);
		return this;
	}
	public List<WebElement> isAllProductsDisplayed()
	{
		return waitForVisibilityElements(allProducts);	 
	}
	public AllProductPage scrollToBlueTop()
	{
		scroll(viewBlueTopProduct);
		return this;
	}
	public AllProductPage clickBlueTopProduct()
	{
		click(viewBlueTopProduct);
		return this;
	}
	public boolean isBlueTopProductDisplayed()
	{
		waitForVisibility(blueTopProduct);
		return blueTopProduct.isDisplayed();
	}
	public boolean isCategoryDisplayed()
	{
		waitForVisibility(category);
		return category.isDisplayed();
	}
	public String getProductAvailability()
	{
		waitForVisibility(productAvailability);
		return productAvailability.getText();
	}
	public boolean isPriceDisplayed()
	{
		waitForVisibility(productPrice);
		return productPrice.isDisplayed(); 
	}
	public String getProductCondition()
	{
		waitForVisibility(productCondition);
		waitForVisibility(productConditionNew);
		productCondition.isDisplayed();
		return productConditionNew.getText();
	}
	public AllProductPage isBrandDisplayed()
	{
		waitForVisibility(brand);
		brand.isDisplayed();
		return this;
	}
	public String getBrandName()
	{
		waitForVisibility(brandName);
		return brandName.getText();	 
	}
//	public AllProductPage isBrandDisplayed()
//	{
//		waitForVisibility(productAvailability);
//		productAvailability.isDisplayed();
//		return this;
//	}
//	public AllProductPage isBrandDisplayed()
//	{
//		waitForVisibility(productAvailability);
//		productAvailability.isDisplayed();
//		return this;
//	}
}

