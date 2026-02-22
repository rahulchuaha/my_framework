package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MorePage {
	
	public WebDriver driver;
	public MorePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText = "More")
	private WebElement more;
	public WebElement getMore() {
		return more;
	}
	
	
	@FindBy(name = "Vendors")
	private WebElement vendor;
	public WebElement getVendor() {
		return vendor;
	}
	
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createVendor;
	public WebElement getCreateVenders() {
		return createVendor;
	}
	
	@FindBy(name = "vendorname")
	private WebElement vendorName;
	public WebElement getVendorName() {
		return vendorName;
	}
	
	@FindBy(xpath = "//input[@title = 'Save [Alt+S]']")
	private WebElement saveBtn;
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	@FindBy(name = "search_text")
	private WebElement searchField;
	public WebElement getSearchField() {
		return searchField;
	}

}
