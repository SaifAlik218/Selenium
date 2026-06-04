package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTagNameMethod 
{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailTextField = driver.findElement(By.id("email"));
		String emailTextFieldTagName = emailTextField.getTagName();
		if(emailTextFieldTagName.equals("input"))
		{
			System.out.println("Pass: Email text field follows the creteria of required tag and verified");
		}
		else
		{
			System.out.println("Fail: Found that email text field doesn't follows the creteria of required tag");
		}
		driver.manage().window().minimize();
		driver.quit();
	}

}
