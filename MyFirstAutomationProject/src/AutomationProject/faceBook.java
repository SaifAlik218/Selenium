package AutomationProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class faceBook {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/identify/?ctx=recover&ars=facebook_login&from_login_screen=0");
		WebElement emailTextField = driver.findElement(By.name("email"));
		int emailTextFieldHeight = emailTextField.getRect().getHeight();
		int emailTextFieldYaxis = emailTextField.getRect().getY();
		int emailStartPoint = emailTextFieldHeight+emailTextFieldYaxis;
		System.out.println("emailTextFieldHeight: "+ emailTextFieldHeight);
		System.out.println("emailTextFieldYaxis: "+emailTextFieldYaxis);
		System.out.println("emailStartPoint: "+emailStartPoint);
		WebElement passwordTextField = driver.findElement(By.name("pass"));
		int passwordTextFieldHeight = emailTextField.getRect().getHeight();
		int passwordTextFieldYaxis = emailTextField.getRect().getY();
		int passwordStartPoint = passwordTextFieldHeight+passwordTextFieldYaxis;
		System.out.println("passwordTextFieldHeight: "+passwordTextFieldHeight);
		System.out.println("passwordTextFieldYaxis: "+passwordTextFieldYaxis);
		if(emailStartPoint==passwordStartPoint) {
			System.out.println("Pass: Verified that start point of email and password fiels are matching");
		}
		else
		{
			System.out.println("Fail: Verified that start point of email and password fiels are not matching");
		}
		driver.manage().window().minimize();
		driver.quit();
	}

}
