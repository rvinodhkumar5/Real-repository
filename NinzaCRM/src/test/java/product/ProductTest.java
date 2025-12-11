package product;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.HomePage;
import pom.ProductPage;
@Listeners(listener.ListenerImplementation.class)
public class ProductTest extends BaseClass {
	@Test (groups = "regression")
	public void createProductWithMandatoryDetailsTest() throws EncryptedDocumentException, IOException {

		String PRODUCT_NAME = elib.toreadDataFromExcelFile("product", 1, 0); 
		String CATEGORY = elib.toreadDataFromExcelFile("product", 1, 1);
		String QUANTITY = elib.toreadDataFromExcelFile("product", 1, 2);
		String PRICE = elib.toreadDataFromExcelFile("product", 1, 3);
		String VENDOR = elib.toreadDataFromExcelFile("product", 1, 4);
		String product = PRODUCT_NAME+jlib.randomAlphabets();

		
		
				//homepage
				HomePage hp=new HomePage(driver);
				hp.getPRODUCTS().click();
				
		//Products	
			ProductPage pp=new ProductPage(driver);	
			pp.getADDPRODUCT().click();
			pp.getPRODUCTNAME().sendKeys(product+'q');
			pp.getPRODUCTCATEGORY().sendKeys(CATEGORY);
			pp.getQUANTITY().sendKeys(QUANTITY);
			WebElement price=pp.getPRICE();
			price.clear();
			price.sendKeys(PRICE);
			pp.getVENDORID().sendKeys(VENDOR);
			pp.getADDPRODUCTBUTTON().click();
			

		WebElement toastmsg=hp.getTOASTMSG();
		wlib.explicitWait(driver, toastmsg);

		String msg = toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg, "Product "+product+'q'+" Successfully Added");
		

		
	}

}
