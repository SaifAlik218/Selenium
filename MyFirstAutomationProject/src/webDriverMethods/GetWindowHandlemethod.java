package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import AutomationProject.Chrome;

public class GetWindowHandlemethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		//Below line is used to maximize the webpage of YT app
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com");
		//below line is used to generate the window code in String format
	   String window = driver.getWindowHandle();
	   System.out.println(window);
	}
}
