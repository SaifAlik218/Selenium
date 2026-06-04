package testNG;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import testNG.DataProvider.DataProviderUtils;

public class SignUpPage extends BaseTest {
	@Test(dataProvider = "SignInpage", dataProviderClass = DataProviderUtils.class)
	public void signUp(String username, String email, String password) {
		driver.get(QspDemp_App);
		driver.findElement(By.xpath("//input[@type='text' and @name='name']")).sendKeys(username);
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.xpath("//button[text()='Register']")).click();
	}
}
