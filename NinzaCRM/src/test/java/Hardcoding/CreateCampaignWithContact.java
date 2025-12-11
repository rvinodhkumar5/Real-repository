package Hardcoding;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithContact {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(settings);

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("NinzaCRMvindt");
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys("5");
		
		Date d=new Date();	
		SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
		sim.format(d);
		Calendar cal=sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 2);
		String expecteddate = sim.format(cal.getTime());
		driver.findElement(By.name("expectedCloseDate")).sendKeys(expecteddate);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastmsg1 = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg1));
		String msg1 = toastmsg1.getText();
		if(msg1.contains("NinzaCRMvindt")) {
			System.out.println("campaign is created");
			}
		else {
			System.out.println("campaign is not created");
			}
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		        By.xpath("//div[@role='alert']")
		));
		
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		driver.findElement(By.name("contactId")).sendKeys("vin9540");
		driver.findElement(By.name("organizationName")).sendKeys("Qspiders86");
		driver.findElement(By.name("title")).sendKeys("vin045");
		driver.findElement(By.name("contactName")).sendKeys("Vinodh007");
		driver.findElement(By.name("mobile")).sendKeys("1234567802");
		driver.findElement(By.name("email")).sendKeys("1234555417@gmail.com");
		List<WebElement> svgs = driver.findElements(By.xpath("//*[name()='svg' and @role='img']"));
		svgs.get(1).click();
		
		
		String parentWindow = driver.getWindowHandle();

		
		for (String win : driver.getWindowHandles()) {
		    if (!win.equals(parentWindow)) {
		        driver.switchTo().window(win);
		        break;
		    }
		}
		
		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		
		
		Set<String> handlesAfterClose = driver.getWindowHandles();
		for (String handle : handlesAfterClose) {
		    driver.switchTo().window(handle); 
		}
		
     driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
	   
     WebElement toastmsg2 = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait2=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg2));
		String msg2 = toastmsg2.getText();
		System.out.println("Actual toast message: " + msg2);
		if (msg2.contains("Vinodh")) {
		System.out.println("contact is created");
		} else {
		System.out.println("contact not created");
		}
		
  
		WebElement usericon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act=new Actions(driver);
		act.moveToElement(usericon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
		
	}
	}
