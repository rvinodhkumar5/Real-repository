package testng;

import java.lang.ref.SoftReference;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
	
	@Test
	public class SofetAssertion {
		public void sample() {
		String ExpectedTitle="Shop";
		WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.instagram.com/");
			String actualTitle=driver.getTitle();
			SoftAssert soft=new SoftAssert();
			soft.assertEquals(actualTitle, ExpectedTitle);
			System.out.println("step1");	
			soft.assertAll();

}
	}
