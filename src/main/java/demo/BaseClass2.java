package demo;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import generic_utility.FileUtility;
import object_repository.LoginPage;
import object_repository.LogoutPage;

public class BaseClass2 {

	public WebDriver driver;
	public static WebDriver sdriver;
	public FileUtility fUtil = new FileUtility();
	public ExtentReports report;

	@BeforeSuite
	public void bs() {
		ExtentSparkReporter spark = new ExtentSparkReporter(
				"E:\\my_framework\\my_framework\\advance_reporting\\report.html");
		spark.config().setDocumentTitle("my report");
		spark.config().setReportName("demo report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("window", "11");
		report.setSystemInfo("browser", "chrome");
		ExtentTest test = report.createTest("createVendorTest");
		test.log(Status.PASS, "passed");

	}

	@BeforeTest
	public void bt() {
		System.out.println("bt");
	}

	@BeforeClass
	public void bc() throws IOException {
		String browser = fUtil.getDataFromPropertyFile("bro");
		String url = fUtil.getDataFromPropertyFile("url");

		if (browser.contentEquals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver = driver;

		driver.get(url);

	}

	@BeforeMethod
	public void bm() {
		LoginPage lp = new LoginPage(driver);
		lp.getUsername().sendKeys("admin");
		lp.getPassword().sendKeys("admin");
		lp.getLoginBtn().click();
	}

	@AfterMethod
	public void am() {
		LogoutPage lOut = new LogoutPage(driver);
		WebElement profile = lOut.getprofile();
		Actions act = new Actions(driver);
		act.moveToElement(profile).build().perform();
	}

	@AfterClass
	public void ac() {
		driver.close();
	}

	@AfterTest
	public void at() {
		System.out.println("post condition");
	}

	@AfterSuite
	public void as() {
		report.flush();
	}

}
