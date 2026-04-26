package work_on_advance_report;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportFacebook {
	@Test
	public void loginFB()
	{
		ExtentSparkReporter spark = new ExtentSparkReporter("./Reports/Dummy.html");
		spark.config().setDocumentTitle("advance_rep_M6");
		spark.config().setReportName("FB report");
		spark.config().setTheme(Theme.DARK);
		
		ExtentReports report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("key1", "value");
		report.setSystemInfo("key2", "value2");
		report.setSystemInfo("key3", "value3");
		
		ExtentTest test =report.createTest("Random");
		test.log(Status.PASS, "Success");
		test.log(Status.FAIL, "Failed..");
		test.log(Status.SKIP, "skipped");
		test.log(Status.WARNING, "Warning");
		test.log(Status.INFO, "Information");
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		
		driver.quit();
		
		report.flush();
		
		
		
	}

}
