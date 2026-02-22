package contact;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BaseClass;
import generic_utility.WebDriverUtility;
import listener_utility.ListImpl;
import object_repository.ContactPage;
@Listeners(ListImpl.class)
public class CreateContactWithOrgTest extends BaseClass {

	
	@Test
	public void createContWithOrgTest() throws EncryptedDocumentException, IOException {
		WebDriverUtility wUtil = new WebDriverUtility(driver);

		String firstname = file.getDataFromExcelFile("demo", 1, 3);
		String lastname = file.getDataFromExcelFile("demo", 1, 4);
		String orgname = file.getDataFromExcelFile("demo", 2, 2);

		ContactPage cp = new ContactPage(driver);
		cp.getContact().click();
		cp.getCreateBtn().click();
		WebElement element = cp.getTitle();
		Select sel = new Select(element);
		sel.selectByIndex(0);
		cp.getFirstName().sendKeys(firstname);
		cp.getLastName().sendKeys(lastname);
		cp.getOrgImg().click();

		wUtil.switchToTabOnTitle(driver, "module=Accounts");

		cp.getSearchField().sendKeys(orgname);
		cp.getSearchBtn().click();

		driver.findElement(By.xpath("//a[text() = '" + orgname + "']")).click();

		wUtil.switchToTabOnTitle(driver, "module=Contacts");

	}

}
