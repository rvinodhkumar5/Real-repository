package implementationOfPropertyExcelUsingPOM;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithStatusField {

		public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
			PropertyUtility plib=new PropertyUtility();
			ExcelUtility elib=new ExcelUtility();
			JavaUtility jlib=new JavaUtility();
			WebDriverUtility wlib=new WebDriverUtility();
			String BROWSER=plib.toReadDataFromPropertiesFile("browser");
			String URL=plib.toReadDataFromPropertiesFile("url");
			String USERNAME=plib.toReadDataFromPropertiesFile("username");
			String PASSWORD=plib.toReadDataFromPropertiesFile("password");
			
			String CAMPAIGN_NAME=elib.toreadDataFromExcelFile("sample", 3, 1); 
			String TARGET_SIZE = elib.toreadDataFromExcelFile("sample", 3, 2);
			String STATUS = elib.toreadDataFromExcelFile("sample", 3, 3);
			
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
		hp.getCREATECAMPAIN().click();
		
		//CreateCampain
		CreateCampaignPage ccp=new CreateCampaignPage(driver) ;
		ccp.getCAMPAIGNNAME().sendKeys(CAMPAIGN_NAME+jlib.randomAlphabets());
		ccp.getCAMPAIGNSTATUS().sendKeys(STATUS);
		WebElement size=ccp.getTARGETSIZE();
		size.clear();
		size.sendKeys(TARGET_SIZE);
		ccp.getCREATECAMPAIGNBUTTON().click();
		
		WebElement toastmsg=hp.getTOASTMSG();
		wlib.explicitWait(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(CAMPAIGN_NAME)) {
		System.out.println("campaign created");
		} else {
		System.out.println("campaign not created");
		}
		
		// LOGOUT
		WebElement icon =hp.getUSERICON();
		wlib.ClickOnElement(driver, icon);
		hp.getLOGOUT();
		driver.quit();

	}

}
