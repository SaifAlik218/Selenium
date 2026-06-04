package webDriverMethods;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandlesMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		//Below line of code is maximize the selenium url
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev");
		//Below line is switching to new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		//below line is triggering the url of YT application
		driver.get("https://www.youtube.com");
		//below line is generating the window codes of multiple windows and it is storing in allWindows
		Set<String> allWindows = driver.getWindowHandles();
		System.out.println(allWindows);
		System.out.println(allWindows.size());
		driver.manage().window().minimize();
		driver.quit();
	}
}
