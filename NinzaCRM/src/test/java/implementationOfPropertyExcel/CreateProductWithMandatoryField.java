package implementationOfPropertyExcel;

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

		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();

		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();

		driver.findElement(By.name("productName")).sendKeys(PRODUCT_NAME+jlib.randomAlphabets());

		// CATEGORY
		WebElement category = driver.findElement(By.name("productCategory"));
		wlib.selectByVisibleText(category, CATEGORY);

		// QUANTITY
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys(QUANTITY);

		// PRICE
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys(PRICE);

		// VENDOR
		WebElement vendor = driver.findElement(By.name("vendorId"));
		wlib.selectByVisibleText(vendor, VENDOR);

		driver.findElement(By.xpath("//button[text()='Add']")).click();

		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		wlib.explicitWait(driver, toastmsg);

		String msg = toastmsg.getText();
		if (msg.contains(PRODUCT_NAME)) {
			System.out.println("product is created");
		} else {
			System.out.println("product not created");
		}

		// LOGOUT
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wlib.ClickOnElement(driver, icon);
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();

		driver.quit();
	}
}
