package com.gofood.Utility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.gofood.BasePage.BasePage;
import com.gofood.Factory.DriverFactory;
import com.gofood.PageUtility.SearchRestroPage;
import com.gofood.PageUtility.SelectDishPage;

public class CommonActionUtils extends BasePage {
	public CommonActionUtils() {
		super(DriverFactory.getDriver());
	}

	@FindBy(xpath = "//div[@data-testid='cart-button']")
	private WebElement addToCartButton;

	@FindBy(xpath = "//button[@data-testid='floating-menu-button']")
	private WebElement menuButton;

	@FindBy(xpath = "//button[@data-testid='modal-close-button']")
	private WebElement closeicon;

	@FindBy(xpath = "//button[@data-testid='modal-customization-submit-button']")
	private WebElement modalAddToCartButton;

	@FindBy(xpath = "//a[@type='button' and contains(@href,'/en/login?')]")
	private WebElement loginToPurchaseButton;

	@FindBy(xpath = "//button[@data-testid='stepper-add']")
	private WebElement increaseCountButton;

	@FindBy(xpath = "//*[@data-testid='stepper-subtract']")
	private WebElement decreaseCountButton;

	// To add dish to cart
	public SelectDishPage addToCart() {
		WaitUtils.waitForClickable(addToCartButton, 5);
		addToCartButton.click();
		return new SelectDishPage();
	}

	// To click on menu button
	public SelectDishPage clickMenuButton() {
		WaitUtils.waitForClickable(menuButton, 5);
		menuButton.click();
		return new SelectDishPage();
	}

	// To increase count in add dish page
	public SelectDishPage clickIncreaseCountButton(int clickCount) {
		WaitUtils.waitForClickable(increaseCountButton, 5);
		ActionUtils.scrollToElement(increaseCountButton);
		for (int i = 0; i < clickCount; i++) {
			increaseCountButton.click();
		}
		return new SelectDishPage();
	}

	// To decrease count in add dish page
	public SelectDishPage clickDecreaseCountButton(int clickCount) {
		WaitUtils.waitForClickable(decreaseCountButton, 5);
		ActionUtils.scrollToElement(decreaseCountButton);
		for (int i = 0; i < clickCount; i++) {
			decreaseCountButton.click();
		}
		return new SelectDishPage();
	}
	
	//to close modal dish window
	public SelectDishPage clickCloseModal() {
		WaitUtils.waitForClickable(closeicon, 5);
		closeicon.click();
		return new SelectDishPage();
	}
	
	//to login after clicking add to cart
	public SearchRestroPage loginToPurchaseButton() {
		WaitUtils.waitForClickable(loginToPurchaseButton, 5);
		loginToPurchaseButton.click();
		return new SearchRestroPage();
	}

}
