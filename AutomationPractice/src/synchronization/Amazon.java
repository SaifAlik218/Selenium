package synchronization;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
		try {
			driver.get("https://www.amazon.in/");
		} catch (TimeoutException e) {
			System.out.println("Page is not loaded within specified given period");
		}
		driver.manage().window().minimize();
		driver.quit();
	}

}