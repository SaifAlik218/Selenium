package synchronization;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageLoadTimeOut {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(6));
		try {
			driver.get("https://www.flipkart.com/");
		} catch (TimeoutException e) {
			System.out.println("Page is crossing the expected time to load");
		}
		driver.manage().window().minimize();
		driver.quit();

	}

}
