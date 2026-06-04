package propertyFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.testng.annotations.Test;

public class GetProperties {
	@Test(enabled = false)
	public void data() throws Exception {
		FileInputStream fis = new FileInputStream("./configData.properties");
		Properties property = new Properties();
		property.load(fis);
		String userName = property.getProperty("userName");
		System.out.println(userName);
	}
	@Test
	public void getData() throws Exception
	{
		GenericGetProperty gsp = new GenericGetProperty();
		System.out.println(gsp.getData("name"));
	}

}
