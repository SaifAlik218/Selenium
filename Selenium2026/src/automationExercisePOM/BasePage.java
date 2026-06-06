package automationExercisePOM;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait explicitwait;
	protected JavascriptExecutor js;
	protected WebElement element;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.explicitwait = new WebDriverWait(driver, Duration.ofSeconds(5));
		this.js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
	}

	public void scroll(WebElement element) {
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void click(WebElement element) {
		explicitwait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	public WebElement waitForVisibility(WebElement element) {
		return explicitwait.until(ExpectedConditions.visibilityOf(element));
	}
}
