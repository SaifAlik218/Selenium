package com.Selenium.AutomationExercise.TestCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Selenium.AutomationExercise.BaseTest.BaseTest;
import com.Selenium.AutomationExercise.PageObject.AllProductPage;
import com.Selenium.AutomationExercise.Utility.TestData;

public class VerifyAllProductPage extends BaseTest {
//	protected final static String productPageURL = "https://automationexercise.com/products";
//	protected final static String targetProductPageURL = "https://automationexercise.com/product_details/1";
//	protected final static String productAvailablity = "In Stock";
//	protected final static String productCondition = "New";
//	protected final static String brandName = "Polo";

	AllProductPage product;
	int i = 1;

	@Test
	public void allProductPage() {
		product = new AllProductPage(driver);
		try {
			product.clickProductButton();
			explicitWait.until(ExpectedConditions.urlToBe(getConfig("productPageURL")));
			System.out.println(product.isAllProductsDisplayed().size());
			softAssert.assertFalse(product.isAllProductsDisplayed().isEmpty(), "Failed to load all the products");
			for (WebElement item : product.isAllProductsDisplayed()) {
				if (item.isDisplayed()) {
					System.out.println(i+" "+item.getText());
					i++;
				}
			}
//			dismissIfAlertIsPresent();
			product.scrollToBlueTop().clickBlueTopProduct();
			productDetailsPage();
		} catch (Exception e) {
			throw new RuntimeException("Failed to list all the products", e);
		}
	}
//	public void dismissIfAlertIsPresent() {
//		try {
//			Alert alert = new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.alertIsPresent());
//			alert.dismiss();
//			System.out.println("Alert dismissed");
//		} catch (Exception e) {
//			System.out.println("No alert present - continuing...");
//		}
//	}

	public void productDetailsPage() throws Exception {
		explicitWait.until(ExpectedConditions.urlToBe(getConfig("targetProductPageURL")));
		Assert.assertEquals(driver.getCurrentUrl(), getConfig("targetProductPageURL"),
				"Mismatch on the product URL, Expected to be: ");
//		explicitWait.until(ExpectedConditions.urlToBe(targetProductPageURL));
//		System.out.println("User has sucessfully landed on product details page");
		softAssert.assertTrue(product.isBlueTopProductDisplayed(), "Failed to display Blue top product");
		softAssert.assertTrue(product.isCategoryDisplayed(), "Failed to display Blue top category");
		softAssert.assertTrue(product.isPriceDisplayed(), "Failed to display Blue top price");
//		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Blue Top']")));
//		explicitWait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Category: Women > Tops']")));
//		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Rs. 500']")));
		softAssert.assertEquals(product.getProductAvailability().contains(TestData.productAvailablity),
				product.getProductAvailability().contains(TestData.productNewCondition),
				"Failed to display availablity of Blue top");
//		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//b[text()='Availability:']")));
//		softAssert.assertEquals(product.isConditionDisplayed(), "Failed to display condition of Blue top");

		softAssert.assertTrue(product.getProductCondition().contains(TestData.productNewCondition),
				"Failed to display product condition , Expected to be: " + TestData.productNewCondition);
//		WebElement stockAvailability = explicitWait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'In Stock')]")));

//		if (stockAvailability.getText().contains(TestData.productAvailablity)) {
//			System.out.println("Product " + stockAvailability.getText());
//		} else {
//			System.out.println("Product is not available: " + stockAvailability.getText());
//		}
//		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//b[text()='Condition:']")));
//		WebElement productNewCondition = explicitWait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'New')]")));
//		if (productNewCondition.getText().contains(TestData.productNewCondition)) {
//			System.out.println("Product " + productNewCondition.getText());
//		} else {
//			System.out.println("Product " + productNewCondition.getText());
//		}
		softAssert.assertTrue(product.getBrandName().contains(TestData.brandName),
				"Failed to load the brand name, Expected to be" + TestData.brandName);
//		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//b[text()='Brand:']")));
//		WebElement poloBrand = explicitWait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Polo')]")));
//		if (poloBrand.getText().contains(TestData.brandName)) {
//			System.out.println(poloBrand.getText());
//		} else {
//			System.out.println("Brand name not matched : " + poloBrand.getText());
//		}
		softAssert.assertAll();
	}

//	public void dismissAdWindow(String URL) {
//		String landingPageUrl = driver.getCurrentUrl();
//		driver.navigate().to(landingPageUrl);
//	}

//	public void navigateToProductPage() {
//		driver.navigate().to("productPageURL");
//		WebElement productLink = explicitWait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/product_details/1']")));
//	}

//	public void scrollToProduct1() {
//		WebElement scrollToProduct1 = explicitWait.until(
//				ExpectedConditions.visibilityOfElementLocated(By.xpath("(//i[@class='fa fa-shopping-cart'])[2]")));
//		js.executeScript("arguments[0].scrollIntoView(true)", scrollToProduct1);
//	}
//
//	public void clickProduct1() {
//		WebElement productLink = explicitWait
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/product_details/1']")));
//		productLink.click();
//	}

}
