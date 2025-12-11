package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	
	public CreateCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="campaignName")
	private WebElement CAMPAIGNNAME;
	
	@FindBy(name="campaignStatus")
	private WebElement CAMPAIGNSTATUS;
	
	@FindBy(name="targetSize")
	private WebElement TARGETSIZE;
	
	@FindBy(name="expectedCloseDate")
	private WebElement EXPECTEDCLOSEDATE;
	
	@FindBy(xpath="//button[text()='Create Campaign']")
	private WebElement CREATECAMPAIGNBUTTON;

	public WebElement getCAMPAIGNNAME() {
		return CAMPAIGNNAME;
	}

	public WebElement getCAMPAIGNSTATUS() {
		return CAMPAIGNSTATUS;
	}

	public WebElement getTARGETSIZE() {
		return TARGETSIZE;
	}

	public WebElement getEXPECTEDCLOSEDATE() {
		return EXPECTEDCLOSEDATE;
	}

	public WebElement getCREATECAMPAIGNBUTTON() {
		return CREATECAMPAIGNBUTTON;
	}

}
