package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class EqForSafariBrowser {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new SafariDriver();
		driver.manage().window().maximize();
		driver.get("https://www.dassault-aviation.com/en/");
		Thread.sleep(500);
		driver.manage().window().minimize();
		driver.quit();
	}
}
