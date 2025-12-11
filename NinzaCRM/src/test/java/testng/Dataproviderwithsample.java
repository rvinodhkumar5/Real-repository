package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataproviderwithsample {
	@DataProvider
	public Object[][] logindetails(){
		
		Object[][] objarr=new Object[3][2];
		
		objarr[0][0]="vinodh";
		objarr[0][1]="12345";
		
		objarr[1][0]="vinodh1";
		objarr[1][1]="123456";
		
		objarr[2][0]="vinodh2";
		objarr[2][1]="123457";
		return objarr;
		
	}
	@Test(dataProvider = "logindetails")
	public void login(String un, String pwd) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys(un);
		driver.findElement(By.id("inputPassword")).sendKeys(pwd);
		Thread.sleep(2000);
		driver.close();
	}

}
