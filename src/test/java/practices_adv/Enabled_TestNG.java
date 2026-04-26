package practices_adv;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled_TestNG {

	@Test
	public void CreateContactTest() 
	{
		Reporter.log("Hello Delhi");
	}
	@Test(enabled=false)
	public void CreateModifyTest()
	{
		Reporter.log("Hello Goa");
	}
	@Test(alwaysRun=true)
	public void CreateDeleteTest()
	{
		Reporter.log("Hello Mumbai");
	}
}
