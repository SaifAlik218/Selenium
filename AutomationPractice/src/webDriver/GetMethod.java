package webDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethod {

	public static void main(String[] args) {
		//We are creating an object with ref of webdriver ref
		WebDriver driver = new ChromeDriver();
		//below line of code is maximizing the chrome window
		driver.manage().window().maximize();//pre condition
		//below line of code is triggering the URL
		driver.get("https://www.flipkart.com/");
		//below line of code is minimizing the browser window
		driver.manage().window().minimize();//post condition
		//below line of code is terminating the browser window 
		driver.quit();//post condition
	}

}
//In webdriver we have around 11 methods