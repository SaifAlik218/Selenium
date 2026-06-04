package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.dassault-aviation.com/en/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.navigate().to("https://www.dassault-aviation.com/en/group/");
		Thread.sleep(500);
		driver.navigate().to("https://www.dassault-aviation.com/en/defense/");
		Thread.sleep(500);
		driver.navigate().to("https://www.dassault-aviation.com/en/civil/");
		Thread.sleep(500);
		driver.navigate().back();
		Thread.sleep(500);
		driver.navigate().to("https://www.dassault-aviation.com/en/passion/");
		Thread.sleep(500);
		driver.navigate().forward();
		Thread.sleep(500);
		driver.navigate().to("https://www.dassault-aviation.com/en/space/");
		Thread.sleep(500);
		driver.navigate().refresh();
		Thread.sleep(500);
		driver.manage().window().minimize();
		driver.quit();
	}

}
