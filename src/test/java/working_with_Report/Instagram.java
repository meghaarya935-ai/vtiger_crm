package working_with_Report;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Instagram {
	@Test
	public void LoginIns() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./vtiger_crm_pro_m6/Reports/DummyIns.html");
		spark.config().setDocumentTitle("Instagram");
		spark.config().setReportName("Analysis");
		spark.config().setTheme(Theme.STANDARD);

		ExtentReports report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("TesterName", "Megha");
		report.setSystemInfo("System", "Window10");
		report.setSystemInfo("OS", "Operating");

		ExtentTest test = report.createTest("Documents File");
		test.log(Status.PASS, "Passsss");
		test.log(Status.FAIL, "Faillll....");
		test.log(Status.WARNING, "Warning...");
		test.log(Status.SKIP, "skip...");
		test.log(Status.INFO, "Information");

		WebDriver driver = new ChromeDriver();
		driver.quit();
		report.flush();

	}

}
