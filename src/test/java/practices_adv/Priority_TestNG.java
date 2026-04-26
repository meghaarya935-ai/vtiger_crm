package practices_adv;

import org.testng.annotations.Test;

public class Priority_TestNG {
	
	@Test(priority=-1)
	public void CreateContectTest()
	{
		System.out.println("Hi..");
	}
	
	@Test(priority=1)
	public void ModifyContactTest()
	{
		System.out.println("Hello");
	}
	
@Test(priority=0)
	public void deleteContactTest()
	{
		System.out.println("Hye...");
	}
}
