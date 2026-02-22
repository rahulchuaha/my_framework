package vender;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import demo.BaseClass2;
//import generic_utility.BaseClass;
//import listener_utility.ListImpl;
import listener_utility.ListImpl2;
import object_repository.MorePage;

@Listeners(ListImpl2.class)
public class CreateVendorTest extends BaseClass2{
	
	
	@Test
	public void createVendorTest() throws EncryptedDocumentException, IOException {
		String vendorName = fUtil.getDataFromExcelFile("demo", 1, 7)+(int)Math.random()*1000;
		
		MorePage more = new MorePage(driver);
		WebElement moreLink = more.getMore();
		Actions act = new Actions(driver);
		act.moveToElement(moreLink).build().perform();
		
		more.getVendor().click();
		more.getCreateVenders().click();
		more.getVendorName().sendKeys(vendorName);
		more.getSaveBtn().click();
		Assert.assertTrue(true);
	}

}
