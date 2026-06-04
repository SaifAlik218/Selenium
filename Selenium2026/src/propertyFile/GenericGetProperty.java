package propertyFile;

import java.io.FileInputStream;
import java.util.Properties;

import org.testng.annotations.Test;

public class GenericGetProperty 
{
	@Test
	public Object getData(String key)throws Exception
	{
		FileInputStream fileInputStream = new FileInputStream("./configData.properties");
		Properties property = new Properties();
		property.load(fileInputStream);
		String value = property.getProperty(key);
		return value;
	}
}
