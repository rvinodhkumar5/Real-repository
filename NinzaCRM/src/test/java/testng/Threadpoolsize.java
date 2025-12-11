package testng;


	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Reporter;
	import org.testng.annotations.Test;

	public class Threadpoolsize {
		@Test(invocationCount = 10, threadPoolSize = 3)
		public void sample() {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.facebook.com/");
			String title=driver.getTitle();
			Reporter.log(title, true);
			driver.close();
		}

	}



