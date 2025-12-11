package campaign;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;

@Listeners(listener.ListenerImplementation.class)

public class campaignTest extends BaseClass {
	@Test (groups = "smoke")
	public void createCampainWithMandatoryDetailsTest() throws EncryptedDocumentException, IOException {
			
		String CAMPAIGN_NAME=elib.toreadDataFromExcelFile("sample", 2, 1); 
		String TARGET_SIZE = elib.toreadDataFromExcelFile("sample", 2, 2);
		String campaign = CAMPAIGN_NAME+jlib.randomAlphabets();
		
		//homepage
		HomePage hp=new HomePage(driver);
		hp.getCREATECAMPAIN().click();
		
		//CreateCampain
		CreateCampaignPage ccp=new CreateCampaignPage(driver) ;
		ccp.getCAMPAIGNNAME().sendKeys(campaign+'o');
		WebElement size=ccp.getTARGETSIZE();
		size.clear();
		size.sendKeys(TARGET_SIZE);
		
		Date date =new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 2);
		String reqdate = sim.format(cal.getTime());
		ccp.getEXPECTEDCLOSEDATE().sendKeys(jlib.expectedDate());
		ccp.getCREATECAMPAIGNBUTTON().click();
		
		
		WebElement toastmsg=hp.getTOASTMSG();
		wlib.explicitWait(driver, toastmsg);
		
		String msg = toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg, "Campaign "+campaign+'o'+" Successfully Added");
		
	}
	
	
	@Test (groups = "regression")
	public void createCampaignWithStatusTest() throws EncryptedDocumentException, IOException {
		
		String CAMPAIGN_NAME=elib.toreadDataFromExcelFile("sample", 3, 1); 
		String TARGET_SIZE = elib.toreadDataFromExcelFile("sample", 3, 2);
		String STATUS = elib.toreadDataFromExcelFile("sample", 3, 3);
		String campaign = CAMPAIGN_NAME+jlib.randomAlphabets();
	
	//homepage
	HomePage hp=new HomePage(driver);
	hp.getCREATECAMPAIN().click();
	
	//CreateCampain
	CreateCampaignPage ccp=new CreateCampaignPage(driver) ;
	ccp.getCAMPAIGNNAME().sendKeys(campaign +'r');
	ccp.getCAMPAIGNSTATUS().sendKeys(STATUS);
	WebElement size=ccp.getTARGETSIZE();
	size.clear();
	size.sendKeys(TARGET_SIZE);
	ccp.getCREATECAMPAIGNBUTTON().click();
	
	WebElement toastmsg=hp.getTOASTMSG();
	wlib.explicitWait(driver, toastmsg);
	String msg = toastmsg.getText();
	Assert.assertEquals(msg, "Campaign "+campaign+'r'+" Successfully Added");
		
	}
	
	@Test (groups = "smoke")
	public void createCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException {
		
		String CAMPAIGN_NAME=elib.toreadDataFromExcelFile("sample", 2, 1); 
		String TARGET_SIZE = elib.toreadDataFromExcelFile("sample", 2, 2);
		 String campaign = CAMPAIGN_NAME+jlib.randomAlphabets();
		
		//homepage
		HomePage hp=new HomePage(driver);
		hp.getCREATECAMPAIN().click();
		
		//CreateCampain
		CreateCampaignPage ccp=new CreateCampaignPage(driver) ;
		ccp.getCAMPAIGNNAME().sendKeys(campaign +'p');
		WebElement size=ccp.getTARGETSIZE();
		size.clear();
		size.sendKeys(TARGET_SIZE);
		
		Date date =new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 2);
		String reqdate = sim.format(cal.getTime());
		ccp.getEXPECTEDCLOSEDATE().sendKeys(jlib.expectedDate());
		ccp.getCREATECAMPAIGNBUTTON().click();
		
		
		WebElement toastmsg=hp.getTOASTMSG();
		wlib.explicitWait(driver, toastmsg);
		
		String msg = toastmsg.getText();
		Assert.assertEquals(msg, "Campaign "+campaign+'p'+" Successfully Added");
		

		
	}

}
