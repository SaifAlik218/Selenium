package automationExercise;

import org.testng.annotations.Test;

public class VerifySubscriptionHomePage extends VerifySearchProduct 
{
	@Test
	public void subscriptionHomePage()
	{
		scrollWebPage();
	}
	@Override
	@Test(enabled = false)
	public void searchProduct() {
		
	}
	@Override
	@Test(enabled = false)
	public void allProductPage()
	{
		
	}
}
