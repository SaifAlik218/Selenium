package testNG;

import testNG.DataProviderWIthExcel;
import org.testng.annotations.Test;


public class DataProviderUtilityData 
{
	@Test(dataProvider = "ExcelData", dataProviderClass = DataProviderWIthExcel.class)
	public void demo(String testcaseId, String Username)
	{
		System.out.println(testcaseId+" "+Username);
	}

}
