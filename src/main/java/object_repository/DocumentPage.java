package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DocumentPage {
	
	public WebDriver driver;
	public DocumentPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Documents")
	private WebElement documentLink;
	public WebElement getDocumentLink() {
		return documentLink;
	}
	
	@FindBy(xpath = "//img[@src = 'themes/softed/images/btnL3Add.gif']")
	private WebElement createDocument;
	public WebElement getCreateDocument() {
		return createDocument;
	}
	
	@FindBy(name = "notes_title")
	private WebElement title;
	public WebElement getTitle() {
		return title;
	}
	
	@FindBy(name = "filelocationtypes")
	private WebElement downloadType;
	public WebElement getDownLoadType() {
		return downloadType;
	}
	
	@FindBy(id = "filename_E__")
	private WebElement fileName;
	public WebElement getFileName() {
		return fileName;
	}
	
	@FindBy(xpath = "//input[title='Save [Alt+S]']")
	private WebElement saveBtn;
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	

}
