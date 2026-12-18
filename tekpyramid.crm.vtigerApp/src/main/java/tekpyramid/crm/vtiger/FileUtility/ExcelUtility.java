package tekpyramid.crm.vtiger.FileUtility;

import java.io.FileInputStream;


import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String getDataFromExcel(String sheetName, int row, int cell) throws Throwable {
		FileInputStream fis = new FileInputStream("src/main/resources/Workbook.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetName);
		String excelData = sheet.getRow(row).getCell(cell).toString();
		wb.close();
		return excelData;
	}
}
