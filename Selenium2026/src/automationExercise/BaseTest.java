package automationExercise;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
	protected static String URL = "https://automationexercise.com/";
	protected WebDriver driver;
	protected WebDriverWait explicitWait;
	protected JavascriptExecutor js;
	protected FluentWait<WebDriver> fluentwait;
	protected By automationExercise = By.xpath("//img[@alt='Website for automation practice']");
	protected Actions action;

	@BeforeClass
	public void setupBrowser() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("user-data-dir=/Users/testuser/ChromeAutomationProfile");
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));
		js = (JavascriptExecutor) driver;
		fluentwait = new FluentWait<>(driver).withTimeout(Duration.ofMillis(500)).pollingEvery(Duration.ofSeconds(2))
				.ignoring(Exception.class);
		driver.get(URL);
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	public static String createEmailAddress() {
		return "saif" + System.currentTimeMillis() + "@gmail.com";

	}
}
