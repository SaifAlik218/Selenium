package com.AutomationExercise.BaseTest;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

public class BaseTest {
	protected WebDriver driver;
	protected final String URL = "https://www.selenium.dev/selenium/docs/api/rb/index.html";
	protected WebDriverWait explicitWait;
	protected JavascriptExecutor js;
	protected FluentWait<WebDriver> fluentwait;
	protected Actions action;
	protected static String configPath = "src/automationExercise/configDataAutomationExercise.properties";
	protected static Properties property;
	protected SoftAssert softAssert;
	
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

	@BeforeMethod(alwaysRun = true)
	@Parameters("Browser")
	public void setup(String browser) {
		switch (browser) {
		case "Chrome":
			driver = new ChromeDriver();
			break;
		case "Safari":
			driver = new SafariDriver();
			break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + browser);
		}
		driver.manage().window().maximize();
		driver.get(URL);
	}

	@AfterMethod(alwaysRun = true)
	public void teardown() {
		if (driver != null) {
			driver.quit();

		}
	}

}
