package practiceTestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class BatchContactTest {
	@Test(groups = "CreateContact")
	public void CreateContacTestt() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		System.out.println("Hii");
		Thread.sleep(2000);
		driver.quit();
	}

	@Test(groups = "CreateModifyTest")
	public void CreateModifyTest() {
		WebDriver driver = new EdgeDriver();
		System.out.println("Hello");
		driver.quit();

	}
}
