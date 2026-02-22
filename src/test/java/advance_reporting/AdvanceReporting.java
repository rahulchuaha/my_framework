package advance_reporting;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class AdvanceReporting {
	
	@Test
	public void advanceReporting() {
		ExtentSparkReporter spark = new ExtentSparkReporter("E:\\my_framework\\my_framework\\advance_reporting\\report.html");
		
		spark.config().setDocumentTitle("advance reporting");
		spark.config().setReportName("test report");
		spark.config().setTheme(Theme.DARK);
		
		ExtentReports er = new ExtentReports();
		er.attachReporter(spark);
		er.setSystemInfo("winndow", "11");
		er.setSystemInfo("browser", "chrome");
//		ExtentTest test = er.createTest("advanceReporting");
//		test.log(Status.FAIL, "test is fail");
		er.flush();
		
	}

}
