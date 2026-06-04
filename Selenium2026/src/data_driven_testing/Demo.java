package data_driven_testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

import locator.PreCondition;

public class Demo {
	protected static WebDriver driver;

	public static void main(String[] args) throws IOException {
//		driver = PreCondition.openBrowser("https://www.zomato.com/");
		FileInputStream fis = new FileInputStream(
				"/Users/testuser/Desktop/Selenium/Selenium2026/src/data_driven_testing/utils/Dummy_DataDriven_TestData.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("LoginData");
		int count = sheet.getLastRowNum();
		for (int i = 0; i < count; i++) {
			XSSFRow row = sheet.getRow(i);
			XSSFCell cell = row.getCell(3);
			String value = cell.getStringCellValue();
			System.out.println(value);
		}
		book.close();
		fis.close();
//		PreCondition.closeBrowser(driver);
	}

}
