package document;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import demo.BasClassB;
import object_repository.DocumentPage;

public class CreateDocumentTest extends BasClassB{
	
	
	@Test
	public void createDocumentTest() throws EncryptedDocumentException, IOException {
		String title = file.getDataFromExcelFile("demo", 1, 8)+(int)Math.random()*1000;
		String fileName = file.getDataFromExcelFile("demo", 1, 9)+(int)Math.random()*1000;
		DocumentPage dp = new DocumentPage(driver);
		dp.getDocumentLink().click();
		dp.getCreateDocument().click();
		dp.getTitle().sendKeys(title);
		WebElement type = dp.getDownLoadType();
		
		Select select = new Select(type);
		select.selectByIndex(1);
		dp.getFileName().sendKeys(fileName);
		dp.getSaveBtn().click();
	}
}
