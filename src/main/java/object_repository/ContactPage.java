package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {

	WebDriver driver;

	public ContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Contacts")
	private WebElement contact;

	public WebElement getContact() {
		return contact;
	}

	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createBtn;

	public WebElement getCreateBtn() {
		return createBtn;
	}

	@FindBy(name = "salutationtype")
	private WebElement title;

	public WebElement getTitle() {
		return title;
	}

	@FindBy(name = "firstname")
	private WebElement firstName;

	public WebElement getFirstName() {
		return firstName;
	}

	@FindBy(name = "lastname")
	private WebElement lastName;

	public WebElement getLastName() {
		return lastName;
	}

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	@FindBy(xpath = "//img[@src='themes/softed/images/select.gif']")
	private WebElement orgImg;

	public WebElement getOrgImg() {
		return orgImg;
	}

	@FindBy(name = "search_text")
	private WebElement searchField;

	public WebElement getSearchField() {
		return searchField;
	}

	@FindBy(name = "search")
	private WebElement searchBtn;

	public WebElement getSearchBtn() {
		return searchBtn;
	}

}
