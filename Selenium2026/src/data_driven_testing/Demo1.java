package data_driven_testing;

public class Demo1 {

	public static String Dummy_DataDriven_TestData_Path = "/Users/testuser/Desktop/Selenium/Selenium2026/src/data_driven_testing/utils/Dummy_DataDriven_TestData.xlsx";
	public static void main(String[] args) throws Exception {
		ExcelUtility ex1 = new ExcelUtility(Dummy_DataDriven_TestData_Path);
		ex1.getCellCount(Dummy_DataDriven_TestData_Path, Dummy_DataDriven_TestData_Path, 0);

	}

}
