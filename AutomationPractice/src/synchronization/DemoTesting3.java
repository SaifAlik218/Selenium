package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoTesting3 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		WebElement emailTextField = driver.findElement(By.id("user-name"));
		emailTextField.sendKeys("standard_user");
		WebElement pwdTextField = driver.findElement(By.id("password"));
		pwdTextField.sendKeys("secret_sauce");
		WebElement loginButton = driver.findElement(By.id("login-button"));
		loginButton.submit();
		WebElement product1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
		product1.click();
		WebElement addToCart = driver.findElement(By.id("add-to-cart"));
		addToCart.click();
		WebElement cartLink = driver.findElement(By.xpath("//a[@class='shopping_cart_link']"));
		wait.until(ExpectedConditions.elementToBeClickable(cartLink));
		cartLink.click();
		WebElement checkoutButton = driver.findElement(By.id("checkout"));
		wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
		checkoutButton.click();
		WebElement firstNameTextField = driver.findElement(By.id("first-name"));
		firstNameTextField.sendKeys("SaifAli");
		WebElement lastNameTextField = driver.findElement(By.id("last-name"));
		lastNameTextField.sendKeys("Khan");
		WebElement zipcodeField = driver.findElement(By.id("postal-code"));
		zipcodeField.sendKeys("560076");
		WebElement continueButton = driver.findElement(By.id("continue"));
		continueButton.submit();
		WebElement finishOpt = driver.findElement(By.id("finish"));
		wait.until(ExpectedConditions.elementToBeClickable(finishOpt));
		finishOpt.click();
		driver.manage().window().minimize();
		driver.quit();
	}

}
