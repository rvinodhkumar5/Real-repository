package config;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass {
	public WebDriver driver;
	public static WebDriver sdriver;
	public PropertyUtility plib=new PropertyUtility();
	public ExcelUtility elib=new ExcelUtility();
	public JavaUtility jlib=new JavaUtility();
	public WebDriverUtility wlib=new WebDriverUtility();
	
	@BeforeSuite (groups = {"smoke","regression"})
	public void beforeSuite() {
		Reporter.log("DB connection",true);
	}
	@AfterSuite (groups = {"smoke","regression"})
	public void afterSuite() {
		Reporter.log("closing DB connection",true);
	}
	@BeforeTest (groups = {"smoke","regression"})
	public void beforeTest() {
		Reporter.log("used for parallel connection",true);
	}
	@AfterTest (groups = {"smoke","regression"})
	public void afterTest() {
		Reporter.log("used for parallel connection",true);
	}
	//@Parameters("BROWSER")
	@BeforeClass (groups = {"smoke","regression"})
	public void beforeClass() throws IOException {
		//String BROWSER=plib.toReadDataFromPropertiesFile("browser");
		//String BROWSER=browser;
		String BROWSER=System.getProperty("browser");
		if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();

		} else if (BROWSER.equalsIgnoreCase("chrome")) {

			ChromeOptions settings = new ChromeOptions();
			driver = new ChromeDriver(settings);

		} else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		sdriver=driver;
		wlib.toMaximize(driver);
		wlib.implicitlyWait(driver);
		
	}
	@AfterClass (groups = {"smoke","regression"})
	public void afterClass() {
		
		driver.close();
		
	}
	@BeforeMethod (groups = {"smoke","regression"})
	public void beforeMethod() throws IOException {
		
		String URL=plib.toReadDataFromPropertiesFile("url");
		String USERNAME=plib.toReadDataFromPropertiesFile("username");
		String PASSWORD=plib.toReadDataFromPropertiesFile("password");
		driver.get(URL);
		
		//login
		LoginPage lp=new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBUTTON().click();
		//lp.login(URL, USERNAME, PASSWORD); (business library)

		
	}
	@AfterMethod (groups = {"smoke","regression"})
	public void afterMethod() {
		HomePage hp=new HomePage(driver);
		WebElement icon =hp.getUSERICON();
		wlib.ClickOnElement(driver, icon);
		hp.getLOGOUT();
		
	}

}


