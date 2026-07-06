
package com.Selenium.AutomationExercise.BaseTest;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;
import com.Selenium.AutomationExercise.Utility.ConfigReader;
import org.testng.ITestContext;

public class BaseTest extends ConfigReader {
	public static WebDriver driver;
	protected WebDriverWait explicitWait;
	protected JavascriptExecutor js;
	protected FluentWait<WebDriver> fluentwait;
	protected Actions action;
//	protected static String configPath = "src/automationExercise/configDataAutomationExercise.properties";
//	protected static Properties property;
	protected SoftAssert softAssert;

//	public static void loadConfig() throws Exception {
//		if(property == null)
//		{
//			FileInputStream fileInputStream = new FileInputStream(configPath);
//			property = new Properties();
//			property.load(fileInputStream);
////			String value = property.getProperty(key);
//			fileInputStream.close();
//		}
//	}
//	public static String getConfig(String key) throws Exception
//	{
//		loadConfig();
//		return property.getProperty(key);
//	}
	@Parameters("browser")
	@BeforeClass(groups = { "Smoke", "Sanity", "Regression" })
	public void setupBrowser(@Optional("Chrome")String browser,ITestContext context)  throws Exception{ 

//		options.addArguments("user-data-dir=/Users/testuser/ChromeAutomationProfile");
//		String browsername = browser;
		switch (browser) {
		case "Chrome":
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-notifications");
			options.addArguments("--incognito");
			
			if (Boolean.parseBoolean(getConfig("headless"))) 
			{
				options.addArguments("--headless=new");
			}
//			System.out.println("Creating ChromeDriver");
			driver = new ChromeDriver(options);
//			System.out.println("ChromeDriver Created");
//			driver = new ChromeDriver(options);
			break;
		case "Safari":
			SafariOptions safariOptions = new SafariOptions();
			safariOptions.setAutomaticInspection(false);
			safariOptions.setAutomaticProfiling(false);
			driver = new SafariDriver(safariOptions);
			break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + browser);
		}

		driver.manage().window().maximize();
		explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));
		js = (JavascriptExecutor) driver;
		action = new Actions(driver);
//		fluentwait = new FluentWait<>(driver).withTimeout(Duration.ofMillis(500)).pollingEvery(Duration.ofSeconds(2))
//				.ignoring(Exception.class);
		softAssert = new SoftAssert();
		driver.get(getConfig("url"));
		context.setAttribute("driver", driver);
	}
	@AfterClass(alwaysRun = true)
	public void teardown()
	{
		if (driver!=null) 
		{
			driver.quit();
			
		}
	}

//	public static String createEmailAddress() {
//		return "saif" + System.currentTimeMillis() + "@gmail.com";
//	}
}
