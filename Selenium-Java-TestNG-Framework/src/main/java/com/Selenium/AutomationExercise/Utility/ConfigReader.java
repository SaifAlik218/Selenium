package com.Selenium.AutomationExercise.Utility;

import java.io.FileInputStream;
import java.util.Properties;
public class ConfigReader 
{
	protected static Properties property;
	protected static final String configPath= "./src/test/resources/config.properties";
	public static void loadConfig() throws Exception {
		if(property == null)
		{
			FileInputStream fileInputStream = new FileInputStream(configPath);
			property = new Properties();
			property.load(fileInputStream);
//			String value = property.getProperty(key);
			fileInputStream.close();
		}
	}
	public static String getConfig(String key) throws Exception
	{
		loadConfig();
		return property.getProperty(key);
	}

}
