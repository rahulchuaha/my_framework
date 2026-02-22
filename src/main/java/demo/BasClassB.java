package demo;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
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

public class BasClassB {

	public FileUtility file = new FileUtility();
	public WebDriver driver;
	ExtentReports report;

	@BeforeSuite
	public void bs() {
		ExtentSparkReporter spark = new ExtentSparkReporter(
				"E:\\my_framework\\my_framework\\advance_reporting\\report3.html");
		spark.config().setDocumentTitle("reporting");
		spark.config().setReportName("test report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("window", "11");
		report.setSystemInfo("browser", "chrome");

		ExtentTest test = report.createTest("productTest");
		test.log(Status.PASS, " test is passed!!!!");

	}

	@BeforeTest
	public void bt() {
		System.out.println("before test");
	}

	@BeforeClass
	public void bc() throws IOException {

		String url = file.getDataFromPropertyFile("url");
		String browser = file.getDataFromPropertyFile("bro");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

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
		LogoutPage lo = new LogoutPage(driver);
		WebElement profile = lo.getprofile();
		Actions action = new Actions(driver);
		action.moveToElement(profile).build().perform();
		lo.getSignOut().click();
	}

	@AfterClass
	public void ac() {
		driver.close();
	}

	@AfterTest
	public void at() {
		System.out.println("after test");
	}

	@AfterSuite
	public void as() {
		report.flush();
	}

}
