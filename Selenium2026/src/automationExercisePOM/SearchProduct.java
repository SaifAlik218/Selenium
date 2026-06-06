package automationExercisePOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchProduct extends BasePage
{
	public SearchProduct(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//img[@alt='Website for automation practice']")
	private WebElement automationExerciseLogo;

	public void automationExerciseLogo()
	{
		waitForVisibility(automationExerciseLogo);
	}
}
