package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String toreadDataFromExcelFile(String sheetname,int rounum,int cellnum) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\VinodhTestCaseExcel.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheetname);
		String value=sh.getRow(rounum).getCell(cellnum).getStringCellValue();
		return value;
	}
		
		public int togetLastRowNum(String sheetname) throws 
		EncryptedDocumentException, IOException { 
		FileInputStream fis = new 
		FileInputStream("./src\\test\\resources\\VinodhTestCaseExcel.xlsx"); 
		Workbook wb = WorkbookFactory.create(fis); 
		int rownum = wb.getSheet(sheetname).getLastRowNum(); 
		wb.close(); 
		return rownum;
		
	}

}
