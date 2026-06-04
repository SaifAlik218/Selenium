package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSIzeHeightWidthOfEmailAndPwd {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailAddressTextField = driver.findElement(By.id("email"));
		int heightOfEmailTextField = emailAddressTextField.getSize().getHeight();
		int widthOfEmailTextField = emailAddressTextField.getSize().getWidth();
		System.out.println("heightOfEmailTextField :"+heightOfEmailTextField);
		System.out.println("widthOfEmailTextField :"+widthOfEmailTextField);
		WebElement pwdTextField = driver.findElement(By.id("passContainer"));
		int heightOfPwdTextField = pwdTextField.getSize().getHeight();
		int widthOfPwdTextField = pwdTextField.getSize().getWidth();
		System.out.println("heightOfPwdTextField :"+heightOfPwdTextField);
		System.out.println("widthOfPwdTextField :"+widthOfPwdTextField);
		if(heightOfEmailTextField==heightOfPwdTextField && widthOfEmailTextField==widthOfPwdTextField)
		{
			System.out.println("Pass: The size of email address"
					+ "password text field is matching");
		}
		else
		{
			System.out.println("Fail: The size of email address"
					+ "password text field is not matching");
		}
		driver.manage().window().minimize();
		driver.quit();
	

	}

}
