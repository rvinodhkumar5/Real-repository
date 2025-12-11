package implementationOfPropertyExcelUsingPOM;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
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
		driver.findElement(By.name("campaignName")).sendKeys("NinzaCRMProjectvinod");
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys("5");
		
		Date d=new Date();	
		SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
		sim.format(d);
		Calendar cal=sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 15);
		String expecteddate = sim.format(cal.getTime());
		driver.findElement(By.name("expectedCloseDate")).sendKeys(expecteddate);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		if(msg.contains("NinzaCRMProjectvinod")) {
			System.out.println("campaign is created");
			}
		else {
			System.out.println("campaign is not created");
			}
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		        By.xpath("//div[@role='alert']")
		));
		
		driver.findElement(By.xpath("//*[name()='svg' and @role='img']")).click();

		// get parent window
		String parentWindow = driver.getWindowHandle();

		// switch to child window
		for (String win : driver.getWindowHandles()) {
		    if (!win.equals(parentWindow)) {
		        driver.switchTo().window(win);
		        break;
		    }
		}
		
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		driver.findElement(By.name("contactId")).sendKeys("vin415");
		driver.findElement(By.name("organizationName")).sendKeys("Qspiders");
		driver.findElement(By.name("title")).sendKeys("vin");
		driver.findElement(By.name("contactName")).sendKeys("Vinodh");
		driver.findElement(By.name("mobile")).sendKeys("1234567892");
		driver.findElement(By.xpath("//*[name()='svg' and @role='img']")).click();
		
		driver.close();
		driver.switchTo().window(parentWindow);
        
		WebElement usericon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act=new Actions(driver);
		act.moveToElement(usericon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
}
		
								

	}
