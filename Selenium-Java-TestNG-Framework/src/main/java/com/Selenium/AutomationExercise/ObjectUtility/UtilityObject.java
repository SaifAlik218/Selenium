package com.Selenium.AutomationExercise.ObjectUtility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class UtilityObject {

	public static Actions mouseActions(WebDriver driver)
	{
		Actions action = new Actions(driver);
		return action;
	}
	public static JavascriptExecutor javaScriptActions(WebDriver driver)
	{
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		return jse;
	}
	public static Select handleDropdown(WebElement element)
	{
		Select select = new Select(element);
		return select;
	}
}
