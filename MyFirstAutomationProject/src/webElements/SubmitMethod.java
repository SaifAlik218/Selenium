package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SubmitMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.vtiger.com/vtigercrm/");
		WebElement usernameField = driver.findElement(By.id("username"));
		usernameField.clear();
		usernameField.sendKeys("ADMIN");
		WebElement pwdField = driver.findElement(By.id("password"));
		pwdField.clear();
		pwdField.sendKeys("ADMIN");
		WebElement submitButton = driver.findElement(By.xpath("//button[text()='Sign in']"));
		submitButton.submit();
		driver.manage().window().minimize();
		driver.quit();
	}

}
