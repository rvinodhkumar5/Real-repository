package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test
public class IfElse {
	public void sample() {
	String ExpectedTitle="Shop";
	WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		
		if(ExpectedTitle.equals(actualTitle)) {
			System.out.println("pass");
		}
		else {
			
		}
		System.out.println("fail");	
		

}
	
}
