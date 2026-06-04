package testNG;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	protected static WebDriver driver;
	protected static String Facebook_URL = "https://www.facebook.com/login";
	protected static String Automation_exercise_URL = "https://automationexercise.com/login";
	protected static String Flipkart_URL = "https://www.flipkart.com/";
	protected static String QspDemp_App = "https://demoapps.qspiders.com/ui?scenario=1";
	protected static Alert alert;
	@BeforeMethod(alwaysRun = true)
	public void setupBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}

}
