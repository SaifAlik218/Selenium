package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl {

	public static void main(String[] args) {
		//Object created of ChromeDriver with ref as driver of webdriver interface
		WebDriver driver = new ChromeDriver();
		//to trigger Selenium Url using get()
		driver.get("https://www.selenium.dev/");
		//Selenium Url using getCurrenURL()
		System.out.println("SeleniumURL: "+driver.getCurrentUrl());
	}
}
