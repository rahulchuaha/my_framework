package listener_utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import generic_utility.BaseClass;

public class ListImpl implements ISuiteListener, ITestListener {

	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onStart(ISuite suite) {

		ExtentSparkReporter spark = new ExtentSparkReporter(
				"E:\\my_framework\\my_framework\\advance_reporting\\report2.html");
		spark.config().setDocumentTitle("my report");
		spark.config().setReportName("test report");
		spark.config().setTheme(Theme.DARK);

		reports = new ExtentReports();
		reports.attachReporter(spark);
		reports.setSystemInfo("window", "11");
		reports.setSystemInfo("browser", "chrome");

//		ISuiteListener.super.onStart(suite);
	}

	@Override
	public void onFinish(ISuite suite) {
		reports.flush();

//		ISuiteListener.super.onFinish(suite);
	}

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		test = reports.createTest(methodName);

//		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		test.log(Status.PASS, methodName + " is passed");
//		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		TakesScreenshot tks = (TakesScreenshot) BaseClass.sdriver;
		File src = tks.getScreenshotAs(OutputType.FILE);
		File dest = new File("E:\\my_framework\\my_framework\\errorShot\\error.jpg");
		try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.log(Status.FAIL, methodName + " is failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		String methodName = result.getMethod().getMethodName();
		test.log(Status.SKIP, methodName + " is skiped");
	}

}
