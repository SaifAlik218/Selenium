package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRectMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailTextField = driver.findElement(By.id("email"));
		int emailTextFieldXaxis = emailTextField.getRect().getX();
		int emailTextFieldWidth = emailTextField.getRect().getWidth();
		int emailTextFieldEndpoint = emailTextFieldXaxis + emailTextFieldWidth;
		WebElement passwordTextfield = driver.findElement(By.id("passContainer"));
		int passwordTextfieldXaxis = passwordTextfield.getRect().getX();
		int passwordTextfieldWidth = passwordTextfield.getRect().getWidth();
		int passwordTextfieldEndpoint = passwordTextfieldXaxis + passwordTextfieldWidth;
		System.out.println("emailTextFieldEndpoint: "+emailTextFieldEndpoint);
		System.out.println("passwordTextfieldEndpoint: "+passwordTextfieldEndpoint);
		if (emailTextFieldEndpoint == passwordTextfieldEndpoint) {
			System.out.println("Pass: Verified and validated the endpoint of email and passwords are matching");
		} else {
			System.out.println("Fail: Verified and validated the endpoint of email and passwords are not matching");
		}
		driver.manage().window().minimize();
		driver.quit();
	}

}
