package takeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CreateNewAccountLinkScreenShot {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new SafariDriver();
		driver.manage().window().maximize();
		String timeStamp = LocalDateTime.now().toString().replace(':', '-');
		driver.get("https://www.facebook.com/");
		WebElement CreateNewAccountLink = driver
				.findElement(By.xpath("//a[@data-testid='open-registration-form-button']"));
		File tempFile = CreateNewAccountLink.getScreenshotAs(OutputType.FILE);
		File permFile = new File("./errorscreenshot/"+timeStamp+"/CreateNewAccountLinkScreenShot.png");
		FileUtils.copyFile(tempFile, permFile);
		driver.manage().window().minimize();
		driver.quit();
	}

}
