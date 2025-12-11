package testng;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderwithmobile {
	@DataProvider 
	public Object[][] iPhoneprice() throws EncryptedDocumentException, IOException{
		
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\VinodhTestCaseExcel.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("mobile");
		int rowcount=sh.getLastRowNum();
		Object[][] objarr=new Object[2][2];
		
		for(int i=0;i<rowcount;i++) {
			 objarr[i][0] = sh.getRow(i + 1).getCell(0).getStringCellValue(); 
		        objarr[i][1] = sh.getRow(i + 1).getCell(1).getStringCellValue(); 	
		}
		
		return objarr;
	}
	
	@Test(dataProvider = "iPhoneprice")
	public void mobile(String brand, String version ) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://www.flipkart.com/");

		    
		    WebElement mobilesearch = driver.findElement(By.name("q")); 
		    mobilesearch.sendKeys(brand);
		    driver.findElement(By.cssSelector("button[type='submit']")).click();

		    
		    String iPhoneprice = "//div[@class='KzDlHZ' and text()='" + version +
		                        "']/following::div[@class='Nx9bqj _4b5DiR'][1]";
		    String price = driver.findElement(By.xpath(iPhoneprice)).getText();

		    Reporter.log(version + " price: " + price, true);

		    driver.quit();
	}
		
	}


