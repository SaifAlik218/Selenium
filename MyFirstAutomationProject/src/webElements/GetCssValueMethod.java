package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;

public class GetCssValueMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement createAccButton = driver.findElement(By.xpath("//a[text()='Create new account']"));
		String createAccButtonBgcolor = createAccButton.getCssValue("background-color");
		System.out.println("createAccButtonBgcolor: " + createAccButtonBgcolor);
		String createAccbuttonFontStyle = createAccButton.getCssValue("font-family");
		System.out.println("createAccbuttonFontStyle: " + createAccbuttonFontStyle);
		String convertedHexaValueOfCreateButton = Color.fromString(createAccButtonBgcolor).asHex();
		System.out.println("convertedHexaValueOfCreateButton :" + convertedHexaValueOfCreateButton);
		driver.manage().window().minimize();
		driver.quit();
	}
}
