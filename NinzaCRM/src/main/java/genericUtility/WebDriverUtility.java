package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public void toMaximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void implicitlyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void explicitWait(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void selectByIndex(WebElement element, int index) {
		Select sel=new Select(element);
		sel.selectByIndex(index);
	}
	
	public void selectByValue(WebElement element, String value) {
		Select sel=new Select(element);
		sel.selectByValue(value);
	}
	
	public void selectByVisibleText(WebElement element, String text) { 
		  Select sel = new Select(element); 
		  sel.selectByVisibleText(text); 
		 } 
	
	public void mouseHover(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void ClickOnElement(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	
	
	public void doubleClickOnElement(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();	
	}
	
	public void contextClick(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.contextClick(element).perform();	
	}
	
	public void switchToFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame(WebDriver driver, String value) {
		driver.switchTo().frame(value);
	}
	
	public void switchToFrame(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}
	
	public void switchToAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
		
	}
	
	public void switchToAlertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
		
	}
	
	public void switchToAlertAndSendKeys(WebDriver driver, String text) {
		driver.switchTo().alert().sendKeys(text);
		
	}
	
	public String switchToAlertAndGetText(WebDriver driver) {
		String text= driver.switchTo().alert().getText();
		return text;
		
	}
	
	public void switchToWindow(WebDriver driver) { 
		  String parent = driver.getWindowHandle(); 
		  Set<String> allwindowId = driver.getWindowHandles(); 
		  allwindowId.remove(parent); 
		  for(String id:allwindowId) { 
		   driver.switchTo().window(id); 
		  } 
	}
		  
		  public void takesScreenshot(WebDriver driver,String filename) 
				  throws IOException { 
				  TakesScreenshot ts=(TakesScreenshot)driver; 
				  File temp = ts.getScreenshotAs(OutputType.FILE); 
				  File perm=new File("./errorshot/"+filename+".png"); 
				  FileHandler.copy(temp, perm); 
				  
		  }
		  
		  public void passInput(WebDriver driver,WebElement 
				  element,String text) { 
				  Actions act = new Actions(driver); 
				  act.click(element).sendKeys(text).perform(); 
				  } 
		  
		  public void toScrollby(WebDriver driver,int x,int y) { 
			  JavascriptExecutor jse=(JavascriptExecutor)driver; 
			  jse.executeScript("window.scrollBy("+x+","+y+")"); 
			  } 
}
