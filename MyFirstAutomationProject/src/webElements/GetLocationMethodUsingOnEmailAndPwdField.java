package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetLocationMethodUsingOnEmailAndPwdField {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/identify/?ctx=recover&ars=facebook_login&from_login_screen=0");
		WebElement emailTextField = driver.findElement(By.xpath("//input[@aria-label='Email or phone']"));
		int emailfieldYaxis = emailTextField.getLocation().getY();
		int emailfieldHeight = emailTextField.getSize().getHeight();
		System.out.println("emailfieldYaxis :"+emailfieldYaxis);
		System.out.println("emailfieldHeight :"+emailfieldHeight);
		WebElement pwdTextField = driver.findElement(By.name("pass"));
		int pwdFieldYaxis = pwdTextField.getLocation().getY();
		int pwdTextFieldHeight = pwdTextField.getSize().getHeight();
		System.out.println("pwdFieldYaxis :"+pwdFieldYaxis);
		System.out.println("pwdTextFieldHeight :"+pwdTextFieldHeight);
		if(emailfieldYaxis==pwdFieldYaxis)
		{
			System.out.println("Pass: The parameters of both the fields are matching");
		}
		else
		{
			System.out.println("Fail: The parameters of both the fields are not matching");
		}
		driver.manage().window().minimize();
		driver.quit();
	}

}
