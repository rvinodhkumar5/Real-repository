package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


	

@Test
public class HardAssertion {
	public void sample() {
	String ExpectedTitle="Shop";
	WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String actualTitle=driver.getTitle();
		Assert.assertEquals(actualTitle, ExpectedTitle);
		System.out.println("step1");	
		


}
}
