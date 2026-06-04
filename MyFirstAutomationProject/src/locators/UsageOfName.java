package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsageOfName {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/login/identify/?ctx=recover&ars=facebook_login&from_login_screen=0");
		driver.manage().window().maximize();
		// Below line of code is finding the element from webpage which doesn't include
		// ID,name,class name, • Link test
		// Partial link text
		// Tag Name in that case we have to use css selector
		WebElement emailOrMobileNo = driver
				.findElement(By.cssSelector("Input[placeholder='Email address or mobile number']"));
		emailOrMobileNo.sendKeys("QSP");
	}

}
