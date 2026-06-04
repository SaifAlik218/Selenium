package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoTesting2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://magento.softwaretestingboard.com/what-is-new.html");
		WebElement sweatShirt = driver.findElement(By.xpath("//img[@alt='Phoebe Zipper Sweatshirt']"));
		sweatShirt.click();
		WebElement sizeList = driver.findElement(By.xpath("//div[@aria-label='XS']"));
		sizeList.click();
		WebElement colorList = driver.findElement(By.xpath("//div[@option-label='Purple']"));
		colorList.click();
		WebElement addToCartButton = driver.findElement(By.id("product-addtocart-button"));
		addToCartButton.submit();
		WebElement cartLink = driver
				.findElement(By.xpath("//div[@data-block='minicart']//a[@class='action showcart']"));
		wait.until(ExpectedConditions.elementToBeClickable(cartLink));
		cartLink.click();
		WebElement proceedToCheckOutLink = driver.findElement(By.id("top-cart-btn-checkout"));
		proceedToCheckOutLink.submit();
		driver.manage().window().minimize();
		driver.quit();

	}

}
