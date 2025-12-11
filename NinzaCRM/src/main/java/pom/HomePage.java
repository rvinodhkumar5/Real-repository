package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText="Campaigns")
	private WebElement CAMPAIGNS;
	
	@FindBy(linkText= "Products")
	private WebElement PRODUCTS;
	
	@FindBy(xpath="//span[text()='Create Campaign']")
	private WebElement CREATECAMPAIN;
	
	@FindBy(xpath="//div[@role='alert']")
	private WebElement TOASTMSG;
	
	@FindBy(xpath="//div[@class='user-icon']")
	private WebElement USERICON;
	
	@FindBy(xpath="//div[text()='Logout ']")
	private WebElement LOGOUT;
	
	@FindBy(xpath="//button[@aria-label='close']")
	private WebElement CLOSEMSG;

	public WebElement getCAMPAIGNS() {
		return CAMPAIGNS;
	}

	public WebElement getPRODUCTS() {
		return PRODUCTS;
	}

	public WebElement getCREATECAMPAIN() {
		return CREATECAMPAIN;
	}

	public WebElement getTOASTMSG() {
		return TOASTMSG;
	}

	public WebElement getUSERICON() {
		return USERICON;
	}

	public WebElement getLOGOUT() {
		return LOGOUT;
	}

	public WebElement getCLOSEMSG() {
		return CLOSEMSG;
	}

}
