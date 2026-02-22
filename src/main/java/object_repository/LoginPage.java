package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "user_name")
	private WebElement username;
	public WebElement getUsername() {
		return username;
	}
	
	@FindBy(name = "user_password")
	private WebElement password;
	public WebElement getPassword() {
		return password;
	}
	
	@FindBy(id = "submitButton")
	private WebElement loginBtn;
	public WebElement getLoginBtn() {
		return loginBtn;
	}

}
