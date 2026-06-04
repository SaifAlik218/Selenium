package AutomationProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Trello {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://trello.com/en/login");
		driver.manage().window().maximize();
		WebElement emailaddress = driver.findElement(By.cssSelector("Input[placeholder='Enter email']"));
		emailaddress.sendKeys("saifalik218@gmail.com");
		WebElement continueButton = driver.findElement(By.cssSelector("Input[value='Continue']"));
		continueButton.click();
	}
}
