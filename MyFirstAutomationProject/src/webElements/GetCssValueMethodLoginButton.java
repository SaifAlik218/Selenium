package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;

public class GetCssValueMethodLoginButton {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement loginButton = driver.findElement(By.name("login"));
		String loginButtonBgcolor = loginButton.getCssValue("background-color");
		System.out.println("loginButtonBgcolor: " + loginButtonBgcolor);
		String convertedHexaValue = Color.fromString(loginButtonBgcolor).asHex();
		System.out.println("convertedHexaValue: " + convertedHexaValue);
		driver.manage().window().minimize();
		driver.quit();

	}

}
