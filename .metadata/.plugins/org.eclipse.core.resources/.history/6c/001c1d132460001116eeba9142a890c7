package data_driven_testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	public FileInputStream fileInputStream;
	public XSSFWorkbook book;
	public String ExcelPath;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public FileOutputStream fileOutputStream;

	public ExcelUtility(String ExcelPath) {
		this.ExcelPath = ExcelPath;
	}

	public void loadTestDataSheet(String ExcelPath, String sheetName) throws Exception {
		fileInputStream = new FileInputStream(ExcelPath);
		book = new XSSFWorkbook(fileInputStream);
		sheet = book.getSheet(sheetName);
	}

	public int getRowCount(String ExcelPath, String sheetName) throws Exception {
		loadTestDataSheet(ExcelPath, sheetName);
		int rowCount = sheet.getLastRowNum();
		tearDown();
		return rowCount;
	}

	public int getCellCount(String ExcelPath, String sheetName, int rowNum) throws Exception {
		loadTestDataSheet(ExcelPath, sheetName);
		row = sheet.getRow(rowNum);
		int cellCount = row.getLastCellNum();
		tearDown();
		return cellCount;
	}

	public String getCellData(String ExcelPath, String sheetName, int rowNum, int cellNum) throws Exception {
		loadTestDataSheet(ExcelPath, sheetName);
		row = sheet.getRow(rowNum);
		cell = row.getCell(cellNum);
		String data = cell.getStringCellValue();
		tearDown();
		return data;
	}

	public void setCellData(String ExcelPath, String sheetName, int rowNum, int cellNum, String data) throws Exception {
		loadTestDataSheet(ExcelPath, sheetName);
		if (sheet == null) {
			sheet = book.createSheet(sheetName);
		}
		row = sheet.getRow(rowNum);
		if (row == null) {
			row = sheet.createRow(rowNum);
		}

		cell = row.getCell(cellNum);
		if (cell == null) {
			cell = row.createCell(cellNum);
		}
		cell.setCellValue(data);
		fileOutputStream = new FileOutputStream(ExcelPath);
		book.write(fileOutputStream);
		tearDown();
		fileOutputStream.close();
	}

	public void tearDown() throws IOException {
		book.close();
		fileInputStream.close();
	}

}
