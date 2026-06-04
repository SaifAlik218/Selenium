package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElementMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.myntra.com/");
		Actions actions = new Actions(driver);
		WebElement menLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Men']"));
		WebElement womenLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Women']"));
		WebElement kidsLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Kids']"));
		WebElement homeAndLivingLink = driver
				.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Home & Living']"));
		WebElement beautyLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Beauty']"));
		WebElement studioLink = driver.findElement(By.xpath("//div[@class='desktop-navLink']//a[text()='Studio']"));
		actions.moveToElement(menLink).pause(Duration.ofSeconds(2)).moveToElement(womenLink)
				.pause(Duration.ofSeconds(2)).moveToElement(kidsLink).pause(Duration.ofSeconds(2))
				.moveToElement(homeAndLivingLink).pause(Duration.ofSeconds(2)).moveToElement(beautyLink)
				.pause(Duration.ofSeconds(2)).moveToElement(studioLink).pause(Duration.ofSeconds(2)).perform();
		driver.manage().window().minimize();
		driver.quit();
	}
}
