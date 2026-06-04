package ActionsClass;

import java.time.Duration;

import org.dataloader.impl.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;

public class ClickAndContextClickMethod {

	public static void main(String[] args) {
		WebDriver driver = new SafariDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Actions actions = new Actions(driver);
		driver.get("https://www.facebook.com/");
		WebElement emailTextField = driver.findElement(By.id("email"));
		actions.contextClick(emailTextField).pause(Duration.ofSeconds(2)).perform();
		WebElement passwordTextField = driver.findElement(By.id("pass"));
		actions.contextClick(passwordTextField).pause(Duration.ofSeconds(2)).perform();
		WebElement loginButton = driver.findElement(By.name("login"));
		actions.contextClick(loginButton).pause(Duration.ofSeconds(2)).perform();
		driver.manage().window().minimize();
		driver.quit();
	}

}
