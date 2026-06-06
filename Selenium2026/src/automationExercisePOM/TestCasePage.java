package automationExercisePOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TestCasePage extends BasePage {
	public TestCasePage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//b[text()='Test Cases']")
	private WebElement testCaseFont;
	
	@FindBy(xpath = "//p[text()='Copyright © 2021 All rights reserved']")
	private WebElement verificationText;
	
	public void waitForVisibilityTestCaseFont() {
		waitForVisibility(testCaseFont);
	}
	public void scrollToFooter()
	{
		scroll(verificationText);
		for (int i = 0; i < 5; i++) {
			js.executeScript("window.scrollBy(0,300);");
		}
		waitForVisibility(verificationText);
	}
	public String getVerificationText()
	{
		return waitForVisibility(verificationText).getText();
	}
}
