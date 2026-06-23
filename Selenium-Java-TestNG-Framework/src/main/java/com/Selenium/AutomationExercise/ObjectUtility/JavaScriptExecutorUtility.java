package com.Selenium.AutomationExercise.ObjectUtility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptExecutorUtility
{
	public void passData(WebDriver driver, WebElement element, String data)
	{
		JavascriptExecutor jse =UtilityObject.javaScriptActions(driver);
		jse.executeScript("arguments[0].value='"+data+"'", element);
	}
	public void clearData(WebDriver driver, WebElement element)
	{
		JavascriptExecutor jse =UtilityObject.javaScriptActions(driver);
		jse.executeScript("arguments[0].value=''", element);
	}
	public void scrollIntoView(WebDriver driver, WebElement element)
	{
		JavascriptExecutor jse =UtilityObject.javaScriptActions(driver);
		jse.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	public void scrollToBottom(WebDriver driver)
	{
		JavascriptExecutor jse =UtilityObject.javaScriptActions(driver);
		jse.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}
	public void scrollToTop(WebDriver driver)
	{
		JavascriptExecutor jse =UtilityObject.javaScriptActions(driver);
		jse.executeScript("window.scrollTo(0,0)");
	}
}
