package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class verficationAndValidation {

	public static void main(String[] args) {
		WebDriver driver = new SafariDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://trello.com/");
		WebElement loginLink = driver
				.findElement(By.xpath("//div[contains(@class,'Buttonsstyles__ButtonGroup')]/a[text()='Log in']"));
		loginLink.click();
		String expectedLoginPage = driver.getTitle();
		System.out.println("expectedLoginPage = " + expectedLoginPage);
		WebElement emailTextField = driver.findElement(By.id("username"));
		emailTextField.sendKeys("saifalik218@gmail.com");
		WebElement continueButton = driver
				.findElement(By.xpath("//button[@id='login-submit']/span[text()='Continue']"));
		continueButton.submit();
		WebElement passwordTextField = driver
				.findElement(By.xpath("//div[@role='presentation']/input[@id='password']"));
		passwordTextField.sendKeys("Sadikakhan@123");
		WebElement continueKey = driver.findElement(By.id("login-submit"));
		continueKey.submit();
		String expectedBoardTitle = driver.getTitle();
		System.out.println("expectedBoardTitle = "+expectedBoardTitle);
		WebElement createNewBoard = driver.findElement(By.xpath("//span[text()='Create new board']"));
		createNewBoard.click();
		WebElement boardTextField = driver.findElement(By.xpath("//input[@type='text']"));
		boardTextField.sendKeys("M7_M5 batch");
		WebElement createBoardButton = driver.findElement(By.xpath("//button[text()='Create']"));
		createBoardButton.click();
		String expectedBoardPage = driver.getTitle();
		System.out.println("expectedBoardPage = "+expectedBoardPage);
		driver.manage().window().minimize();
		driver.quit();
		}

}