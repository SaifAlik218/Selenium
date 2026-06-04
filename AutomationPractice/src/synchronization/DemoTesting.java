package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoTesting {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://magento.softwaretestingboard.com/");
		WebElement createAccLink = driver
				.findElement(By.xpath("//div[@class='panel wrapper']//a[text()='Create an Account']"));
		createAccLink.click();
		WebElement firstNameTextField = driver.findElement(By.id("firstname"));
		firstNameTextField.click();
		firstNameTextField.sendKeys("SaifAli");
		WebElement lastNameTextField = driver.findElement(By.id("lastname"));
		lastNameTextField.click();
		lastNameTextField.sendKeys("Khan");
		WebElement emailAddressField = driver.findElement(By.id("email_address"));
		emailAddressField.click();
		emailAddressField.sendKeys("saihanak47@gmail.com");
		WebElement pwdTextField = driver.findElement(By.id("password"));
		pwdTextField.click();
		pwdTextField.sendKeys("Sadikakhan@123");
		WebElement confirmationPwdField = driver.findElement(By.id("password-confirmation"));
		confirmationPwdField.click();
		confirmationPwdField.sendKeys("Sadikakhan@123");
		WebElement createAccButton = driver
				.findElement(By.xpath("//button[@title='Create an Account']//span[text()='Create an Account']"));
		createAccButton.submit();
		System.out.println("New account created successfully");
		driver.manage().window().minimize();
		driver.quit();
	}

}
