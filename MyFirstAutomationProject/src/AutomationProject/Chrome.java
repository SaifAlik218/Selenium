package AutomationProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/signup");
		driver.manage().window().maximize();
		WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
		submitButton.click();
		WebElement AlreadyHaveAnAccount = driver.findElement(By.cssSelector(
				"a[href='/login/?privacy_mutation_token=eyJ0eXBlIjowLCJjcmVhdGlvbl90aW1lIjoxNzA3ODE4NDY0LCJjYWxsc2l0ZV9pZCI6MjY5NTQ4NDUzMDcyMDk1MX0%3D']"));
		AlreadyHaveAnAccount.click();
	}
}
