package activeElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.switchTo().activeElement().sendKeys("Selenium");
		List<WebElement> allSuggestions = driver.findElements(By.xpath("//div[@role='presentation']/ul/li"));
		for (WebElement Opts : allSuggestions) 
		{
			System.out.println(allSuggestions.size());
			String suggestionText = Opts.getText();
			System.out.println("suggestionText: "+suggestionText);
			if (suggestionText.contains("testing")) 
			{
				Opts.click();
				break;
			}
		}
		driver.manage().window().minimize();
		driver.quit();

	}

}
