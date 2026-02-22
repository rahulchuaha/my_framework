package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VarificationPage {
	
	public WebDriver driver;
	public VarificationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "dtlview_Organization Name")
	private WebElement actOrgName;
	public WebElement getActualOrgName() {
		return actOrgName;
	}
	
	@FindBy(id = "dtlview_First Name")
	private WebElement actContact;
	public WebElement getActualCont() {
		return actContact;
	}
	
	@FindBy(id = "phone")
	private WebElement actPhone;
	public WebElement getActPhone() {
		return actPhone;
	}
	
	@FindBy(id = "dtlview_Product Name")
	private WebElement actProductName;
	public WebElement getActualProductName() {
		return actProductName;
	}

}
