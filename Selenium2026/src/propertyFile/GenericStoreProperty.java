package propertyFile;

import java.io.FileOutputStream;
import java.util.Properties;

public class GenericStoreProperty 
{
	public Object setData(String key, String value) throws Exception
	{
		FileOutputStream fileOutputStream = new FileOutputStream("./configData.properties");
		Properties property = new Properties();
		Object userName = property.setProperty("name", "saif");
		property.store(fileOutputStream, "userNameAdded");
		return userName;
	}
}
