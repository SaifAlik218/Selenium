package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class SubscriptionOnCartPage extends BasePage {
	public SubscriptionOnCartPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "(//a[@href='/view_cart'])[1]")
	private WebElement cartLink;

	@FindBy(xpath = "//h2[text()='Subscription']")
	private WebElement subscriptionText;

	public void clickCartLink() {
		click(cartLink);
	}

	public String isSubscriptionTextDisplay() {
		return subscriptionText.getText();
	}
	
}
