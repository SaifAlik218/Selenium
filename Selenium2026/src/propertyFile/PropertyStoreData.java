package propertyFile;

import org.testng.annotations.Test;

public class PropertyStoreData 
{
	@Test
	public void data()throws Exception
	{
		GenericStoreProperty gsp = new GenericStoreProperty();
		gsp.setData("email","saifali1223@xyz.com");
	}
}
