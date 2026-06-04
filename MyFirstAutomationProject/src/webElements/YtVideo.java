package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class YtVideo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		WebElement allButton = driver.findElement(By.xpath("//a[@id='nav-hamburger-menu']"));
		allButton.click();
		Thread.sleep(1000);
		WebElement ElectronicsButton = driver.findElement(By.xpath("//a[@data-menu-id='5']"));
		ElectronicsButton.click();
		Thread.sleep(2000);
		driver.manage().window().minimize();
		driver.quit();

	}

}
