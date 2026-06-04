package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;

public class GetCSSvalue {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/identify/?ctx=recover&ars=facebook_login&from_login_screen=0");
		WebElement loginButton = driver.findElement(By.xpath("//div[@aria-label='Accessible login button']"));
		String LoginButtonBgColor = loginButton.getCssValue("background-color");
		String HexaValue = Color.fromString(LoginButtonBgColor).asHex();
		System.out.println("HexaValue: "+HexaValue);
		driver.manage().window().minimize();
		driver.quit();
	}

}
