package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchAlternateElement {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		int i = 0;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> allElements = driver.findElements(By.className("HaReuk"));
		for (WebElement element : allElements) {	
			if (i % 2 == 0) {
				System.out.println(i + " " + element.getText());
			}
			i++;
		}
		driver.quit();
	}
}
