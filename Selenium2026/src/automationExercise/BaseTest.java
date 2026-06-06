package automationExercise;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
	protected WebDriver driver;
	protected WebDriverWait explicitWait;
	protected JavascriptExecutor js;
	protected FluentWait<WebDriver> fluentwait;
	protected Actions action;
	protected static String configPath = "src/automationExercise/configDataAutomationExercise.properties";
	protected static Properties property;

	public static void loadConfig() throws Exception {
		if(property == null)
		{
			FileInputStream fileInputStream = new FileInputStream(configPath);
			property = new Properties();
			property.load(fileInputStream);
//			String value = property.getProperty(key);
			fileInputStream.close();
		}
	}
	public static String getConfig(String key) throws Exception
	{
		loadConfig();
		return property.getProperty(key);
	}

	@BeforeClass
	public void setupBrowser() throws Exception {
		ChromeOptions options = new ChromeOptions();
//		options.addArguments("user-data-dir=/Users/testuser/ChromeAutomationProfile");
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));
		js = (JavascriptExecutor) driver;
		action = new Actions(driver);
		fluentwait = new FluentWait<>(driver).withTimeout(Duration.ofMillis(500)).pollingEvery(Duration.ofSeconds(2))
				.ignoring(Exception.class);
		driver.get(getConfig("url"));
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
