package takeScreenShots;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartLogo {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String timeStamp = LocalDateTime.now().toString().replace(':', '-');
		driver.get("https://www.flipkart.com/");
		WebElement flipkartLogo = driver.findElement(By.xpath("//div[@class='_16ZfEv']//img"));
		File tempFile = flipkartLogo.getScreenshotAs(OutputType.FILE);
		File permFIle = new File("./errorscreenshots/"+timeStamp+"/flipkart.png");
		FileUtils.copyFile(tempFile, permFIle);
		driver.manage().window().minimize();
		driver.quit();
	}

}
