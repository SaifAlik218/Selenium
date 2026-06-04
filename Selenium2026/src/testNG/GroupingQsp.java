package testNG;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class GroupingQsp extends BaseTest
{
	@Test (groups = "Sanity")
	public void registerAcc()
	{
		driver.get(QspDemp_App);
		driver.findElement(By.id("name")).sendKeys("Saif");
		driver.findElement(By.id("email")).sendKeys("saifali221@gmail.com");
		driver.findElement(By.id("password")).sendKeys("1234");
		driver.findElement(By.xpath("//button[text()='Register']")).click();
	}
}
