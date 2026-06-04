package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomRadioButton {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/signup");
		Thread.sleep(1000);
		//below line of code is used to click on custom radio button
		WebElement customRadioButton=driver.findElement(By.xpath("//label[text()='Custom']/..//input[@type='radio']"));
		customRadioButton.click();
		Thread.sleep(1000);
		driver.manage().window().minimize();
		driver.quit();
	}

}
