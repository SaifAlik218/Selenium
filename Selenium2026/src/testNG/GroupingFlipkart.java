package testNG;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class GroupingFlipkart extends BaseTest
{
	@Test(groups = "Smoke")
	public void searchProduct()
	{
		driver.get(Flipkart_URL);
//		alert.dismiss();
		driver.findElement(By.name("q")).sendKeys("shoes");
	}
}
