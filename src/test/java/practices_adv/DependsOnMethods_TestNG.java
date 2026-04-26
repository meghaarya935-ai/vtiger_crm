package practices_adv;

import org.testng.annotations.Test;

public class DependsOnMethods_TestNG {
	
	@Test
	public void CreateContactTest()
	{
		System.out.println("Bhopal");
	}
	@Test(dependsOnMethods="CreateContactTest")
	public void CreateModifyTest()
	{
		System.out.println("Smart Bhopal");
	}
	@Test(dependsOnMethods="CreateModifyTest")
	public void CreateDeleteTest()
	{
		System.out.println("Metro City Bhopal");
	}

}
