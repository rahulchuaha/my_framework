package data_provider;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repository.LoginPage;
import object_repository.LogoutPage;

public class LoginWithDataProvider {

	
	FileUtility file = new FileUtility();
	
	@DataProvider(name = "loginData")
	public Object[][] dataProvider() throws IOException {
		String username = file.getDataFromPropertyFile("username");
		String password = file.getDataFromPropertyFile("password");

		Object[][] data = { { username, password }};
		return data;
	}

	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverUtility wUtil = new WebDriverUtility(driver);
		wUtil.waitForPageToLoad(15);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		String url = file.getDataFromPropertyFile("url");
		driver.get(url);

		LoginPage lp = new LoginPage(driver);
		lp.getUsername().sendKeys(username);
		lp.getPassword().sendKeys(password);
		lp.getLoginBtn().click();

		Thread.sleep(3000);

		LogoutPage lop = new LogoutPage(driver);
		WebElement profile = lop.getprofile();
		Actions act = new Actions(driver);
		act.moveToElement(profile).build().perform();
		lop.getSignOut().click();

		System.out.println(username + " " + password);
		
		driver.close();

	}

}
