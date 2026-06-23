package com.Selenium.AutomationExercise.Utility;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotUtils {

	public static String failure(WebDriver driver,String filename) throws Exception {
		Date d = new Date();
		String date = d.toString().replace(":", "_");
		File screenshotfolder = new File(ConfigReader.getConfig("screenshot"));
		if (!screenshotfolder.exists()) 
		{
			screenshotfolder.mkdirs();	
		}
		TakesScreenshot source = (TakesScreenshot) driver;
		File temp = source.getScreenshotAs(OutputType.FILE);
		String targetFile = ConfigReader.getConfig("screenshot")+"/" + filename
				+"_"+ date + ".png";
		File destination = new File(targetFile);
		FileHandler.copy(temp, destination);
		return targetFile;
	}
}
