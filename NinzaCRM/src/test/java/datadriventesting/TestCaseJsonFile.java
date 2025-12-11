package datadriventesting;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestCaseJsonFile {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub
		
		JSONParser jsonparse=new JSONParser();
		FileReader reader=new FileReader("./src\\test\\resources\\commondata.json");
		Object javaobj=jsonparse.parse(reader);
		JSONObject obj=(JSONObject)javaobj;
		String BROWSER=obj.get("browser").toString();
		String URL=obj.get("url").toString();
		String USERNAME=obj.get("username").toString();
		String PASSWORD=obj.get("username").toString();
		
		WebDriver driver=null;
		if(BROWSER.equals("edge")) {
			driver = new ChromeDriver();
		    
		}else if(BROWSER.equals("chrome")) {
			driver=new EdgeDriver();
		}else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		

	}

}
