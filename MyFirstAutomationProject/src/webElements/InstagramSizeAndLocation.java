package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InstagramSizeAndLocation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		WebElement emailTextField = driver
				.findElement(By.cssSelector("input[aria-label='Phone number, username or email address']"));
		int emailTextFieldHeight = emailTextField.getSize().getHeight();
		int emailTextFieldWidth = emailTextField.getSize().getWidth();
		System.out.println("emailTextFieldHeight: " + emailTextFieldHeight);
		System.out.println("emailTextFieldWidth: " + emailTextFieldWidth);
		WebElement pwdTextField = driver.findElement(By.name("password"));
		int pwdTextFieldHeight = pwdTextField.getSize().getHeight();
		int pwdTextFieldWidth = pwdTextField.getSize().getWidth();
		System.out.println("pwdTextFieldHeight: " + pwdTextFieldHeight);
		System.out.println("pwdTextFieldWidth: " + pwdTextFieldWidth);
		if (emailTextFieldHeight == pwdTextFieldHeight && emailTextFieldWidth == pwdTextFieldWidth) {
			System.out.println("Pass: The size of both the elements are verified that matching");
		} else {
			System.out.println("Fail: The size of both the elements are verified that not matching");
		}
		driver.manage().window().minimize();
		driver.quit();
	}
}
