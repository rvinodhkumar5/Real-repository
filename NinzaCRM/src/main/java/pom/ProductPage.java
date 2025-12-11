package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Add Product']")
	private WebElement ADDPRODUCT;
	
	@FindBy(name="productName")
	private WebElement PRODUCTNAME;
	
	@FindBy(name="productCategory")
	private WebElement PRODUCTCATEGORY;
	
	@FindBy(name="quantity")
	private WebElement QUANTITY;
	
	@FindBy(name="price")
	private WebElement PRICE;
	
	@FindBy(name="vendorId")
	private WebElement VENDORID;
	
	@FindBy(xpath="//button[text()='Add']")
	private WebElement ADDPRODUCTBUTTON;

	public WebElement getADDPRODUCT() {
		return ADDPRODUCT;
	}

	public WebElement getPRODUCTNAME() {
		return PRODUCTNAME;
	}

	public WebElement getPRODUCTCATEGORY() {
		return PRODUCTCATEGORY;
	}

	public WebElement getQUANTITY() {
		return QUANTITY;
	}

	public WebElement getPRICE() {
		return PRICE;
	}

	public WebElement getVENDORID() {
		return VENDORID;
	}

	public WebElement getADDPRODUCTBUTTON() {
		return ADDPRODUCTBUTTON;
	}
			

}
