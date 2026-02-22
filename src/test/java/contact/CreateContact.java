package contact;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BaseClass;
import listener_utility.ListImpl;
import object_repository.ContactPage;
import object_repository.VarificationPage;

@Listeners(ListImpl.class)
public class CreateContact extends BaseClass {

	@Test
	public void createContact() throws EncryptedDocumentException, IOException, InterruptedException {
		String firstName = file.getDataFromExcelFile("demo", 1, 3);
		String lastName = file.getDataFromExcelFile("demo", 1, 4);

		ContactPage cp = new ContactPage(driver);
		cp.getContact().click();
		cp.getCreateBtn().click();
		WebElement title = cp.getTitle();
		Select sel = new Select(title);
		sel.selectByIndex(1);
		Thread.sleep(2000);
		cp.getFirstName().sendKeys(firstName);
		cp.getLastName().sendKeys(lastName);

		cp.getSaveBtn().click();

//		varification

		VarificationPage vp = new VarificationPage(driver);
		WebElement actCont = vp.getActualCont();

		if (actCont.isDisplayed()) {
			System.out.println("contact created successfully!!!!!!");
		}

	}

}
