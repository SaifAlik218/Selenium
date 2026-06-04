package testNG;

import org.testng.annotations.DataProvider;

import data_driven_testing.ExcelUtility;

public class DataProviderWIthExcel {

	String excel_Path = "/Users/testuser/Desktop/Selenium/Selenium2026/src/data_driven_testing/utils/Dummy_DataDriven_TestData.xlsx";
	String sheet_Name = "LoginData";

	@DataProvider(name = "ExcelData")
	public String[][] getData() throws Exception {
		ExcelUtility excel = new ExcelUtility(excel_Path);
		int rowCount = excel.getRowCount(excel_Path, sheet_Name);
		int cellCount = excel.getCellCount(sheet_Name, excel_Path, 1);
		String[][] data = new String[rowCount+1][cellCount];
		for (int i = 1; i < rowCount; i++) {
			for (int j = 0; j < cellCount; j++) {
				data[i][j] = excel.getCellData(sheet_Name, excel_Path, i, j);
			}
		}
		return data;
	}
}
