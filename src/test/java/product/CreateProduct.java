package product;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BaseClass;
import listener_utility.ListImpl;
import object_repository.MorePage;
import object_repository.ProductPage;
import object_repository.VarificationPage;

@Listeners(ListImpl.class)
public class CreateProduct extends BaseClass{
	
	
	@Test
	public void createProductTest() throws EncryptedDocumentException, IOException {
		String productName = file.getDataFromExcelFile("demo", 1, 6)+(int)Math.random()*1000;
		
		ProductPage product = new ProductPage(driver);
		product.getProduct().click();
		product.getCreateProduct().click();
		product.getProductName().sendKeys(productName);
		product.getSaveBtn().click();
		
//		verification
		VarificationPage vp = new VarificationPage(driver);
		
		WebElement actProductName = vp.getActualProductName();
		if(actProductName.isDisplayed()) {
			System.out.println("product is created successfully with product name :" + productName);
		}
		
		
	}
	
	@Test
	public void createProductWithVendorTest() throws EncryptedDocumentException, IOException {
		String productName = file.getDataFromExcelFile("demo", 1, 6)+(int)Math.random()*1000;
		
		ProductPage product = new ProductPage(driver);
		product.getProduct().click();
		product.getCreateProduct().click();
		product.getProductName().sendKeys(productName);
		product.getVendor().click();
		Set<String> set = driver.getWindowHandles();
		Iterator<String> itr = set.iterator();
		
		while(itr.hasNext()) {
			String winId = itr.next();
			driver.switchTo().window(winId);
			
			String actUrl = driver.getCurrentUrl();
			if(actUrl.contains("module=Vendors")) {
				break;
			}
		}
		
		MorePage more = new MorePage(driver);
		more.getSearchField().sendKeys(productName);
		driver.findElement(By.linkText("newVendor")).click();
		
		product.getSaveBtn().click();
		
	}

}
