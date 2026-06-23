package com.Selenium.AutomationExercise.ObjectUtility;

import org.openqa.selenium.WebElement;

public class HandlingDropDown 
{
	public void selectOptions(WebElement element, Object value)
	{
		if (value instanceof Integer) 
		{
			UtilityObject.handleDropdown(element).selectByIndex((int)value);
			
		}
		else if (value instanceof String) {
			try {
				UtilityObject.handleDropdown(element).selectByValue((String)value);
			}
			catch (Exception e) {
				try {
				UtilityObject.handleDropdown(element).selectByVisibleText((String)value);
				}
				catch (Exception e1) {
					UtilityObject.handleDropdown(element).selectByContainsVisibleText((String)value);
				}
			}
		}
		
	}
	public void deselectOptions(WebElement element, Object value)
	{
		if (value instanceof Integer) 
		{
			UtilityObject.handleDropdown(element).deselectByIndex((int)value);
			
		}
		else if (value instanceof String) {
			try {
				UtilityObject.handleDropdown(element).deselectByValue((String)value);
			}
			catch (Exception e) {
				try {
				UtilityObject.handleDropdown(element).deselectByVisibleText((String)value);
				}
				catch (Exception e1) {
					UtilityObject.handleDropdown(element).deSelectByContainsVisibleText((String)value);
				}
			}
		}
		else  if (value == null) {
			UtilityObject.handleDropdown(element).deselectAll();
		}
	}
}
