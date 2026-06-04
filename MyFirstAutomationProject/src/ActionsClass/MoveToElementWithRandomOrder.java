package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import AutomationProject.Chrome;

public class MoveToElementWithRandomOrder {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Actions actions = new Actions(driver);
		driver.get("https://www.myntra.com/");
		WebElement menLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Men']"));
		WebElement womenLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Women']"));
		WebElement kidsLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Kids']"));
		WebElement homeAndLivingLink = driver
				.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Home & Living']"));
		WebElement beautyLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Beauty']"));
		WebElement studioLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Studio']"));
		actions.moveToElement(homeAndLivingLink, 0, 0).pause(Duration.ofSeconds(2))
				.moveToElement(homeAndLivingLink, 190, 0).pause(Duration.ofSeconds(2))
				.moveToElement(studioLink, -435, 0).pause(Duration.ofSeconds(2)).moveToElement(menLink, 147, 0)
				.perform();
		driver.manage().window().minimize();
		driver.quit();
	}

}
