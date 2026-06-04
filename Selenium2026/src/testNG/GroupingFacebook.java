package testNG;

import org.testng.annotations.Test;

public class GroupingFacebook extends BaseTest
{
	@Test(groups = "Smoke")
	public void login()
	{
		driver.get(Facebook_URL);
	}
}
