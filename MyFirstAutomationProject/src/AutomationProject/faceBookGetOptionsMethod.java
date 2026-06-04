package AutomationProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class faceBookGetOptionsMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/signup");
		WebElement monthDropDown = driver.findElement(By.id("month"));
		Select monthSelect = new Select(monthDropDown);
		List<WebElement> monthAll = monthSelect.getOptions();
		for(WebElement months:monthAll)
		{
			Thread.sleep(1000);
			String optText = months.getText();
			monthSelect.selectByVisibleText(optText);
			System.out.println(optText);
		}
		driver.manage().window().minimize();
		driver.quit();

	}

}
