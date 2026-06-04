package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		//For below line of code is executing the element by name
		//as first priority has to be id, as id was not available so preferring name
//		WebElement loginButton=driver.findElement(By.name("login"));
		//below line of code is executing the element by name as name,id was not available
		// so preferring the linkText
		WebElement forgettenPwdLink=driver.findElement(By.linkText("Forgotten password?"));
		forgettenPwdLink.click();
		Thread.sleep(2000);
		driver.manage().window().minimize();
		driver.quit();
	}

}
