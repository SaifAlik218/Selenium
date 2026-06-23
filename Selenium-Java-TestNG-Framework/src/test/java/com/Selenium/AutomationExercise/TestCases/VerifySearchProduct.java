package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.SearchProduct;

public class VerifySearchProduct extends BaseTest {
	protected static String productShirt = "Shirt";
//	protected static String productShirtURL = "https://automationexercise.com/products?search=shirt";
	protected String className = this.getClass().getSimpleName();
	protected int i = 1;
	SearchProduct search;
	@Test
	public void searchProduct() throws Exception {
		search = new SearchProduct(driver);
		search.automationExerciseLogo();
		searchProductBar();
	}

	public void searchProductBar() throws Exception {
//		search = new SearchProduct(driver);
		driver.navigate().to(getConfig("productPageURL"));
		explicitWait.until(ExpectedConditions.urlToBe(getConfig("productPageURL")));
//		search.searchField(productShirt).clickSearchButton();
		try {
			search.searchField(productShirt).clickSearchButton();
//			WebElement searchField = explicitWait
//					.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
//			searchField.sendKeys(productShirt);
//			WebElement searchButton = explicitWait
//					.until(ExpectedConditions.elementToBeClickable(By.id("submit_search")));
//			searchButton.click();
			searchResult();
//			scrollWebPage();
		} catch (Exception e) {
			throw new RuntimeException("Search product bar interaction failed", e);
		}
	}

	public void searchResult() {
		search.isSearchProductDisplayed();
//		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Searched Products']")));
//		List<WebElement> allProducts = explicitWait.until(ExpectedConditions
//				.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='productinfo text-center']/p")));
		System.out.println("Total products: " + search.allProducts().size());
		for (WebElement products : search.allProducts()) {
			if (products.isDisplayed()) {
				System.out.println(i + " Product is visible: " + products.getText());
				i++;
			} else {
				System.out.println(i + " Product is not visible: " + products.getText());
				i++;
			}
		}
		scrollWebPage();
	}

	public void scrollWebPage() {
		search.scrollToSubscriptionText();
//		WebElement subscriptionText = explicitWait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Subscription']")));
//		js.executeScript("arguments[0].scrollIntoView(true)", subscriptionText);
		System.out.println("Scrolled till expected: " + search.getSubscriptionText());
	}
}
