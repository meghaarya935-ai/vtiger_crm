package practices_adv;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocationCount_TestNG {
	@Test(invocationCount=5,threadPoolSize=4)
	public void CreateContactTest() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		System.out.println("create Executed");
		Thread.sleep(2000);
		driver.quit();
	}
	@Test(enabled=false)
	public void CreateModifyTest()
	{
		WebDriver driver=new ChromeDriver();
		System.out.println("mct Executed");
		driver.quit();
	}
	@Test(alwaysRun=true)
	public void CreateDeleteTest()
	{
		WebDriver driver = new ChromeDriver();
		System.out.println("ddt Executed");
				driver.quit();
	}

}
