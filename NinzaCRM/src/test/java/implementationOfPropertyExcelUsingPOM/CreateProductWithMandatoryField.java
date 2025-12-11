package implementationOfPropertyExcelUsingPOM;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;
import pom.ProductPage;

public class CreateProductWithMandatoryField {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		PropertyUtility plib = new PropertyUtility();
		ExcelUtility elib = new ExcelUtility();
        JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib = new WebDriverUtility();

		String BROWSER = plib.toReadDataFromPropertiesFile("browser");
		String URL = plib.toReadDataFromPropertiesFile("url");
		String USERNAME = plib.toReadDataFromPropertiesFile("username");
		String PASSWORD = plib.toReadDataFromPropertiesFile("password");

		String PRODUCT_NAME = elib.toreadDataFromExcelFile("product", 1, 0); 
		String CATEGORY = elib.toreadDataFromExcelFile("product", 1, 1);
		String QUANTITY = elib.toreadDataFromExcelFile("product", 1, 2);
		String PRICE = elib.toreadDataFromExcelFile("product", 1, 3);
		String VENDOR = elib.toreadDataFromExcelFile("product", 1, 4);

		WebDriver driver = null;

		if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();

		} else if (BROWSER.equalsIgnoreCase("chrome")) {

			ChromeOptions settings = new ChromeOptions();
			driver = new ChromeDriver(settings);

		} else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}

		wlib.toMaximize(driver);
		wlib.implicitlyWait(driver);

		driver.get(URL);

		//login
				LoginPage lp=new LoginPage(driver);
				lp.getUN().sendKeys(USERNAME);
				lp.getPWD().sendKeys(PASSWORD);
				lp.getLOGINBUTTON().click();
				//lp.login(URL, USERNAME, PASSWORD); (business library)

		
				//homepage
				HomePage hp=new HomePage(driver);
				hp.getPRODUCTS().click();
				
		//Products	
			ProductPage pp=new ProductPage(driver);	
			pp.getADDPRODUCT().click();
			pp.getPRODUCTNAME().sendKeys(PRODUCT_NAME+jlib.randomAlphabets());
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
		if (msg.contains(PRODUCT_NAME)) {
			System.out.println("product is created");
		} else {
			System.out.println("product not created");
		}

		// LOGOUT
		WebElement icon =hp.getUSERICON();
		wlib.ClickOnElement(driver, icon);
		hp.getLOGOUT();

		driver.quit();
	}
}
