package generic_utility;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import object_repository.LoginPage;
import object_repository.LogoutPage;

public class BaseClass {
	
	public WebDriver driver;
	public static WebDriver sdriver;
	public FileUtility file = new FileUtility(); 
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	ExtentReports reports;
//	@BeforeSuite
//	public void reporting() {
//		ExtentSparkReporter spark = new ExtentSparkReporter("E:\\my_framework\\my_framework\\advance_reporting\\report1.html");
//		spark.config().setDocumentTitle("my report");
//		spark.config().setReportName("org");
//		spark.config().setTheme(Theme.DARK);
//		
//		reports = new ExtentReports();
//		reports.attachReporter(spark);
//		reports.setSystemInfo("window", "11");
//		reports.setSystemInfo("browser", "chrome");
//		
//		ExtentTest test = reports.createTest("createOrg");
//		test.log(Status.PASS, "test is passed");
//		
//	}
	@BeforeClass
	public void openBrowser() throws IOException {
		String browser = file.getDataFromPropertyFile("bro");
		String url = file.getDataFromPropertyFile("url");
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		
		sdriver = driver;
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}
	
	@BeforeMethod
	public void login() throws EncryptedDocumentException, IOException {
		String username = file.getDataFromExcelFile("demo", 1, 0);
		String password = file.getDataFromExcelFile("demo", 1, 1);
		LoginPage lp = new LoginPage(driver);
		lp.getUsername().sendKeys(username);
		lp.getPassword().sendKeys(password);
		lp.getLoginBtn().click();
	}
	
	@AfterMethod
	public void logOut() {
		LogoutPage lo = new LogoutPage(driver);
		WebElement profile = lo.getprofile();
		Actions act = new Actions(driver);
		act.moveToElement(profile).build().perform();
		lo.getSignOut().click();
	}
	
	@AfterClass
	public void closeBro() {
		driver.close();
	}
	
//	@AfterSuite
//	public void saveReport() {
//		reports.flush();
//	}

}
