package practice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class FetchTheElement {
	protected static WebDriver driver;
	protected static JavascriptExecutor js;

	public static void main(String[] args) throws IOException {
		driver = new ChromeDriver();
		driver.get("https://www.zomato.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			WebElement googleLogo = driver
					.findElement(By.xpath("(//img[@alt='App Download Logo' and @loading='lazy'])[10]"));
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true)", googleLogo);
			takeScreenshot();
			driver.quit();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void takeScreenshot() throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = new File("/Users/testuser/Desktop/Selenium/Selenium2026/ScreenShots.png");
		File dest = ts.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, dest);
	}

}
