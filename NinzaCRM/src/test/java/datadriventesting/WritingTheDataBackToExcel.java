package datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingTheDataBackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		FileInputStream fis=new FileInputStream("C:\\Users\\shant\\Desktop\\VinodhTestCaseExcel.xlsx"); 
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("sample");
		Row r=sh.getRow(0);
		Cell c=r.createCell(3);
		c.setCellValue("Hello");
		FileOutputStream fos=new FileOutputStream("C:\\Users\\shant\\Desktop\\VinodhTestCaseExcel.xlsx");
		wb.write(fos);
		wb.close();

	}

}
