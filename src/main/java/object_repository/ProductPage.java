package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	WebDriver driver;
	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Products")
	private WebElement product;
	public WebElement getProduct() {
		return product;
	}
	
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createProduct;
	public WebElement getCreateProduct() {
		return createProduct;
	}
	
	@FindBy(name = "productname")
	private WebElement productName;
	public WebElement getProductName() {
		return productName;
	}
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	@FindBy(xpath = "//img[@src = 'themes/softed/images/select.gif']")
	private WebElement vendor;
	public WebElement getVendor() {
		return vendor;
	}

}
