package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
	
	WebDriver driver;
	public LogoutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profile;
	public WebElement getprofile() {
		return profile;
	}
	
	@FindBy(linkText = "Sign Out")
	private WebElement signOut;
	public WebElement getSignOut() {
		return signOut;
	}
	
//	public void logOut() {
//		Actions act = new Actions(driver);
//		WebElement profile = getprofile();
//		act.moveToElement(profile).build().perform();
//		getSignOut().click();
//	}

}
