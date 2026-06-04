package takeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartLogosWithTimeStamp {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String timeStamp = LocalDate.now().toString().replace(':', '-');
		driver.get("https://www.flipkart.com/");
		WebElement flipKartLogos = driver.findElement(By.xpath("//div[@class='_3sdu8W emupdz']"));
		File tempFile = flipKartLogos.getScreenshotAs(OutputType.FILE);
		File permFile = new File("./flipkart/"+timeStamp+"/logos.png");
		FileUtils.copyFile(tempFile, permFile);
		driver.manage().window().minimize();
		driver.quit();
	}

}
