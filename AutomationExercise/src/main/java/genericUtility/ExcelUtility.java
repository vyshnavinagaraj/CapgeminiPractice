package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String ExcelUtility(String Sheetname, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream efis = new FileInputStream(".\\src\\test\\resources\\Automation.xlsx");
		Workbook wb = WorkbookFactory.create(efis);
		 String data=wb.getSheet("AutomationExercise").getRow(row).getCell(cell).getStringCellValue();
		return data;
		}
	

}
