package organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import generic_utility.BaseClass;
import generic_utility.FileUtility;
import object_repository.OrgPage;
import object_repository.VarificationPage;

public class CreateOrg extends BaseClass {

	@Test
	public void createOrg() throws EncryptedDocumentException, IOException, InterruptedException {
		String orgName = file.getDataFromExcelFile("demo", 1, 2) + Math.random() * 1000;
		System.out.println(orgName);
//		organization creating

		OrgPage op = new OrgPage(driver);
		op.getOrgLink().click();
		Thread.sleep(2000);
		op.getCreateOrg().click();
		Thread.sleep(2000);

		op.getOrgName().sendKeys(orgName);
		op.getSaveBtn().click();

//		varifying organization
		VarificationPage vp = new VarificationPage(driver);
		String actOrgName = vp.getActualOrgName().getText();

		if (orgName.equals(actOrgName)) {
			System.out.println("organization is created successfylly with name : " + actOrgName);
		} else {
			System.out.println("organization is not created successfully!!!");
		}

	}

	@Test
	public void createOrgWithPhoneTest() throws EncryptedDocumentException, IOException {

		FileUtility fUtil = new FileUtility();
		String orgname = fUtil.getDataFromExcelFile("demo", 3, 2) + Math.random()*1000;
//		String phone = fUtil.getDataFromExcelFile("demo", 1, 5) + Math.random()*1000;
//		System.out.println(phone);

		OrgPage op = new OrgPage(driver);
		op.getOrgLink().click();
		op.getCreateOrg().click();
		op.getOrgName().sendKeys(orgname);
		op.getPhone().sendKeys("7460919921");
		op.getSaveBtn().click();
		
//		varification
		
		VarificationPage vp = new VarificationPage(driver);
		WebElement actPhone = vp.getActPhone();
		
		if(actPhone.isDisplayed()) {
			System.out.println("Organization created successfully with phone no : "+ actPhone);
		}
	}

}
