package SelectMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VerifyTheDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/signup");
		//date
		WebElement dateDropdown = driver.findElement(By.id("day"));
		Thread.sleep(500);
		Select daySelect = new Select(dateDropdown);
		daySelect.selectByIndex(21);
		Thread.sleep(500);
		Select dateselect = new Select(dateDropdown);
		dateselect.selectByValue("19");
		Thread.sleep(500);
		Select dateSelectByVisibletext = new Select(dateDropdown);
		dateSelectByVisibletext.selectByVisibleText("22");
		Thread.sleep(500);
		//month
		WebElement monthDropDown = driver.findElement(By.id("month"));
		Select monthByIndex=new Select(monthDropDown);
		monthByIndex.selectByIndex(8);
		Thread.sleep(500);
		Select monthByValue = new Select(monthDropDown);
		monthByValue.selectByValue("12");
		Thread.sleep(500);
		Select monthByVisible = new Select(monthDropDown);
		monthByVisible.selectByVisibleText("Jul");
		Thread.sleep(500);
		//year
		WebElement yeardropDown = driver.findElement(By.id("year"));
		Thread.sleep(500);
		Select yearByIndex = new Select(yeardropDown);
		yearByIndex.selectByIndex(7);
		Thread.sleep(500);
		Select yearByValue = new Select(yeardropDown);
		yearByValue.selectByValue("2013");
		Thread.sleep(400);
		Select yearByVisibletext = new Select(yeardropDown);
		yearByVisibletext.selectByVisibleText("2014");
		driver.manage().window().minimize();
		driver.quit();

	}

}
