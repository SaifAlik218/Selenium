package automationExercise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import automationExercisePOM.SearchProduct;

public class VerifySearchProduct extends VerifyAllProductPage {
	protected static String productShirt = "Shirt";
	protected static String productShirtURL = "https://automationexercise.com/products?search=shirt";
	protected String className = this.getClass().getSimpleName();
	protected int i = 1;
	@Test
	public void searchProduct() {
		SearchProduct search = new SearchProduct(driver);
		search.automationExerciseLogo();
		driver.navigate().to(productPageURL);
		searchProductBar();
	}

	public void searchProductBar() {
		explicitWait.until(ExpectedConditions.urlToBe(productPageURL));
		try {
			WebElement searchField = explicitWait
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
			searchField.sendKeys(productShirt);
			WebElement searchButton = explicitWait
					.until(ExpectedConditions.elementToBeClickable(By.id("submit_search")));
			searchButton.click();
			searchResult();
			scrollWebPage();
		} catch (Exception e) {
			System.out.println("Incorrect URL.." + e);
		}
	}

	public void searchResult() {
		scrollWebPage();
		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Searched Products']")));
		List<WebElement> allProducts = explicitWait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='productinfo text-center']/p")));
		System.out.println("Total products: " + allProducts.size());
		for (WebElement products : allProducts) {
			if (products.isDisplayed()) {
				System.out.println(i + " Product is visible: " + products.getText());
				i++;
			} else {
				System.out.println(i + " Product is not visible: " + products.getText());
				i++;
			}
		}
	}

	public void scrollWebPage() {
		WebElement subscriptionText = explicitWait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Subscription']")));
		js.executeScript("arguments[0].scrollIntoView(true)", subscriptionText);
		System.out.println("Scrolled till expected: " + subscriptionText.getText());
	}
}
