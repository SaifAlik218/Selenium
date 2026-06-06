package pageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RunnerClass {
	protected WebDriver driver;

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	}

	@AfterMethod
	public void teardown() {
		driver.quit();
	}

	@Test
	public void registerAcc() {
		QspRegisterPOM qsp = new QspRegisterPOM(driver);
		qsp.userName().sendKeys("Saif");
		qsp.email().sendKeys("xyzb@mmd.com");
		qsp.password().sendKeys("admin");
		qsp.registerButton();
	}
}
