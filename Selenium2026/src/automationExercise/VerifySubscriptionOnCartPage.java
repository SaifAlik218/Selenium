package automationExercise;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import locator.PreCondition;
import takeScreenShot.TakeScreenShot;

public class VerifySubscriptionOnCartPage extends BaseTest {
	protected static String cartPageURL = "https://automationexercise.com/view_cart";
	protected static String className = VerifySubscriptionOnCartPage.class.getSimpleName();
	@Test
	public void subcriptionCartPage() {
		try {
			WebElement cartLink = explicitWait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@href='/view_cart'])[1]")));
			cartLink.click();
			cartPage();
		} catch (Exception e) {
			throw new RuntimeException("Failed to find the subcriptionCartPage",e);
		} 
	}

	public void cartPage() throws IOException {
		try {
			explicitWait.until(ExpectedConditions.urlToBe(cartPageURL));
			WebElement subscriptionText = explicitWait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Subscription']")));
			System.out.println("Expected text is present in the webpage :" + subscriptionText.getText());
//			TakeScreenShot.sucessTakeScreenShot(driver, className);
		} catch (Exception e) {
//			TakeScreenShot.failTakeScreenShot(driver, className);
			System.out.println("Expected text is not present in the webpage: " + driver.getCurrentUrl());
			throw new RuntimeException("Failed to find the subcription on Cart Page",e);
		}
	}
}
