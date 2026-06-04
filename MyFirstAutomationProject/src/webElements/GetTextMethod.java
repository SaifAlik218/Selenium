package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/shop/men");
		WebElement menPage = driver.findElement(By.xpath("//a[@data-group='men']"));
		String tagTextOfMenPage = menPage.getText();
		System.out.println("tagTextOfMenPage: " + tagTextOfMenPage);
		driver.manage().window().minimize();
		driver.quit();
	}

}
