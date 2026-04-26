package TypeOfExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ContactTest {
	@Test(groups="create")
	public void CreateContactTest() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		Thread.sleep(2000);	
		driver.quit();
		}
@Test(enabled=false)
	public void DeleteContactTest() throws InterruptedException
	{
		WebDriver driver=  new ChromeDriver();
		Thread.sleep(2000);
		driver.quit();
	}
}
