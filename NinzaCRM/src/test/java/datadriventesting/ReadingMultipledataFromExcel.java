package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingMultipledataFromExcel {


			public static void main(String[] args) throws EncryptedDocumentException, IOException {
				// TODO Auto-generated method stub
				
				FileInputStream fis=new FileInputStream("./src\\test\\resources\\VinodhTestCaseExcel.xlsx");
				Workbook wb=WorkbookFactory.create(fis);
				Sheet sh=wb.getSheet("product");
				int rowcount=sh.getLastRowNum();
				for(int i=1;i<=rowcount;i++) {
					String name=sh.getRow(i).getCell(0).getStringCellValue();
					
					
				
				System.out.println(name);
				}
			}

}
