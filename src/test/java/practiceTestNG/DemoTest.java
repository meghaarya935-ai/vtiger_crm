package practiceTestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoTest {
			@Test(invocationCount=5,threadPoolSize=5)
			public void createContactTest() throws InterruptedException
			{
				WebDriver driver=new ChromeDriver();
				System.out.println("cct Execution");
				Thread.sleep(1000);
				driver.quit();
			}
			@Test(enabled=false)
			public void ModifyContactTest()
			{
				WebDriver driver=new ChromeDriver();
				System.out.println("mct Execution");
				driver.quit();
			}
			@Test(enabled=false)
			public void deleteContactTest()
			{
				WebDriver driver=new ChromeDriver();
				System.out.println("mct Execution");
				driver.quit();
			}
		  }
