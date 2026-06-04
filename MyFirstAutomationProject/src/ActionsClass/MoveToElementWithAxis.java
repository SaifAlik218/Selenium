package ActionsClass;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElementWithAxis {

	public static void main(String[] args) {
		WebDriver driver = (WebDriver) new ChromeDriver();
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
		actions.moveToElement(menLink, 0, 0).pause(Duration.ofSeconds(1)).moveToElement(menLink, 73, 0)
				.pause(Duration.ofSeconds(1)).moveToElement(womenLink, 74, 0).pause(Duration.ofSeconds(1))
				.moveToElement(kidsLink, 97, 0).pause(Duration.ofSeconds(1)).moveToElement(homeAndLivingLink, 107, 0)
				.pause(Duration.ofSeconds(1)).moveToElement(beautyLink, 83, 0).perform();
		driver.manage().window().minimize();
		driver.quit();

	}

}
