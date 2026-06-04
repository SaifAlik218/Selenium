package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEmptyMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.vtiger.com/vtigercrm/");
		WebElement usernameTextField = driver.findElement(By.id("username"));
		String value = usernameTextField.getAttribute("value");
		System.out.println("value: "+value);
		if(value.isEmpty())
		{
			usernameTextField.sendKeys("QSP");
		}
		else
		{
			usernameTextField.clear();
			usernameTextField.sendKeys("Qspiders");
		}
		driver.manage().window().minimize();
		driver.quit();
	}
}
