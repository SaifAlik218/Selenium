package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		WebElement googleSearchBar = driver.findElement(By.id("APjFqb"));
		googleSearchBar.sendKeys("flipkart");
		Thread.sleep(500);
		WebElement googleSearchButton = driver.findElement(By.className("gNO89b"));
		googleSearchButton.click();
		Thread.sleep(500);
		WebElement flipkartLink = driver.findElement(By.xpath("//a[@href='https://www.flipkart.com/']"));
		flipkartLink.click();
		Thread.sleep(200);
		WebElement flipkartSearchBox = driver
				.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
		flipkartSearchBox.sendKeys("mobiles");
		Thread.sleep(200);
		WebElement flipkartSubmitButton = driver.findElement(By.className("_2iLD__"));
		flipkartSubmitButton.click();
		Thread.sleep(200);
		driver.manage().window().minimize();
		driver.quit();
	}

}
