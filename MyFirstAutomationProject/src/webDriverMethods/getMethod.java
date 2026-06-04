package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		//to trigger URL of selenium app
		driver.get("https://www.selenium.dev/");
	}

}
