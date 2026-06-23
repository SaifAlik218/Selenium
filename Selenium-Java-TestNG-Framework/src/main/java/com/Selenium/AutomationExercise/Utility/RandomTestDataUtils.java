package com.Selenium.AutomationExercise.Utility;

public class RandomTestDataUtils 
{
	public String createEmailAddress() {
		return "saif" + System.currentTimeMillis() + "@gmail.com";
	}
	
	public String getLorem() {
		return "Lorem ipsum dolor sit amet, consectetur adipiscing elit, "
				+ "sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.";
	}
}
