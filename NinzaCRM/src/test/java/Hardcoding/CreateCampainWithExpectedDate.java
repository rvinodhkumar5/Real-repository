package Hardcoding;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampainWithExpectedDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 WebDriver driver = new EdgeDriver();
	     driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("NinzaCRMvidd");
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
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		 if (msg.contains("NinzaCRMvidd")) {
	            System.out.println("campaign is created");
	        } else {
	            System.out.println("campaign not created");
	        }
		
		 WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
	        Actions act = new Actions(driver);
	        act.moveToElement(icon).click().perform();

	        WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));
	        act.moveToElement(logout).click().perform();

	}

}
