package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.AllProductPage;

public class VerifyAddProductInCart extends BaseTest {
	

	@Test
	public void addProductToCart() {
		try {
			AllProductPage product = new AllProductPage(driver);
			product.clickProductButton();
			explicitWait.until(ExpectedConditions.urlToBe(getConfig("productPageURL")));
			product1();
			product2();
			viewCart();
			viewCart();
		}

		catch (Exception e) {
			throw new RuntimeException("Failed while adding product to cart" + e);
		}
	}

	public void product1() {
		WebElement product1 = explicitWait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='product-image-wrapper'])[1]")));
		js.executeScript("arguments[0].scrollIntoView(true)", product1);
		new Actions(driver).moveToElement(product1).perform();
		explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[text()='Add to cart'])[1]"))).click();
		explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue Shopping']")))
				.click();
	}

	public void product2() {
		WebElement product2 = explicitWait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='product-image-wrapper'])[2]")));
		new Actions(driver).moveToElement(product2).perform();
		explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@data-product-id='2'])[1]"))).click();
		explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//u[text()='View Cart']"))).click();
	}

	public void viewCart() {
		List<WebElement> cartProducts = explicitWait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//tbody/tr")));
		for (WebElement product : cartProducts) 
		{
			String products = product.findElement(By.xpath(".//h4/a")).getText();
			System.out.println(products);
		}
	}
}
