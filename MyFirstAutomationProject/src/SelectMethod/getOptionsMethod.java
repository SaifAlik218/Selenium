package SelectMethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class getOptionsMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/signup");
		WebElement dayDropDown = driver.findElement(By.id("day"));
		Select daySelect = new Select(dayDropDown);
		List<WebElement> allDayoptions = daySelect.getOptions();
		System.out.println(allDayoptions.size());
		for(WebElement opt:allDayoptions) {
			String dates = opt.getText();
			System.out.println(dates);
			if(opt.isSelected())
			{
				System.out.println("The Opt is in the selectable format");
			}
			else
			{
				System.out.println("The Opt is not in the selectable format");
			}
		}
		driver.manage().window().minimize();
		driver.quit();

	}

}
