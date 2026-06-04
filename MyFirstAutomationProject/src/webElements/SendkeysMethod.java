package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendkeysMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.vtiger.com/vtigercrm/");
		WebElement emailAdresstextField = driver.findElement(By.id("username"));
		emailAdresstextField.sendKeys(Keys.COMMAND+"a");
		emailAdresstextField.sendKeys(Keys.DELETE);
		emailAdresstextField.sendKeys(Keys.chord("admin"));
		Thread.sleep(1000);
		WebElement passwordField = driver.findElement(By.id("password"));
		passwordField.sendKeys(Keys.COMMAND+"a");
		passwordField.sendKeys(Keys.DELETE);
		passwordField.sendKeys(Keys.chord("admin"));
		Thread.sleep(1000);
		WebElement submitButton = driver.findElement(By.xpath("//button[text()='Sign in']"));
		submitButton.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.manage().window().minimize();
		driver.quit();
 
	}

}
