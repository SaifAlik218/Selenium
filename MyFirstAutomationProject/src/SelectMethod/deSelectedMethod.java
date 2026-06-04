package SelectMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class deSelectedMethod {

	public static void main(String[] args) throws Exception {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://127.0.0.1:5500/selen.html");
	WebElement seven = driver.findElement(By.id("seven"));
	Select shauryaSelect = new Select(seven);
	Thread.sleep(500);
	if (shauryaSelect.isMultiple()) 
	{
		shauryaSelect.selectByValue("shaurya1");
		Thread.sleep(500);
		shauryaSelect.selectByIndex(3);
		Thread.sleep(500);
		shauryaSelect.selectByVisibleText("shaurya4");
		Thread.sleep(500);
	}
	else
	{
		System.out.println("The dropdown is single select");
	}
	driver.manage().window().minimize();
	driver.quit();

	}

}
