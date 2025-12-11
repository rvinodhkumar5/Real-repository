package implementationOfPropertyExcel;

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
		if (BROWSER.equals("edge")) {
		driver = new EdgeDriver();
		} else if (BROWSER.equals("chrome")) {
			ChromeOptions settings = new ChromeOptions();
			Map<String, Object> prefs=new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
		driver = new ChromeDriver(settings);
		} else if (BROWSER.equals("firefox")) {
		driver = new FirefoxDriver();
		}
		
		wlib.toMaximize(driver);
		wlib.implicitlyWait(driver);
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGN_NAME+jlib.randomAlphabets());
		driver.findElement(By.name("campaignStatus")).sendKeys(STATUS+jlib.randomAlphabets());
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys(TARGET_SIZE);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		wlib.explicitWait(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(CAMPAIGN_NAME)) {
		System.out.println("campaign created");
		} else {
		System.out.println("campaign not created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wlib.ClickOnElement(driver, icon);
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();

	}

}
