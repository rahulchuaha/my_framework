package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrgPage {
	
	public WebDriver driver;
	public OrgPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Organizations")
	private WebElement orgLink;
	public WebElement getOrgLink() {
		return orgLink;
	}
	
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createOrg;
	public WebElement getCreateOrg() {
		return createOrg;
	}
	
	@FindBy(name ="accountname")
	private WebElement orgName;
	public WebElement getOrgName() {
		return orgName;
	}
	
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	@FindBy(id = "phone")
	private WebElement phone;
	public WebElement getPhone() {
		return phone;
	}
	
	@FindBy(id = "search_txt")
	private WebElement searchField;
	public WebElement getSearchField() {
		return searchField;
	}
	
	@FindBy(id = "search")
	private WebElement searchBtn;
	public WebElement getSearchBtb() {
		return searchBtn;
	}

}
