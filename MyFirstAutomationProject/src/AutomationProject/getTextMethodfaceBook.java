package AutomationProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getTextMethodfaceBook {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement forgotPwdLink = driver
				.findElement(By.xpath("//a[contains(@href,'https://www.facebook.com/recover/initiate/?privacy')]"));
		String forgotPwdLinkTagtext = forgotPwdLink.getText();
		System.out.println("forgotPwdLinkTagtext: " + forgotPwdLinkTagtext);
		driver.manage().window().minimize();
		driver.quit();
	}
}
