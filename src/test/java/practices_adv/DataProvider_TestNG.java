package practices_adv;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_TestNG {
	@Test(dataProvider="getData")
	public void FbLogin(String username,String password)
	{
		String Username="Admin";
		String Password="Admin@123";
		System.out.println(Username +":"+Password);
	}
	@DataProvider
	public String[][] getData()
	{
		String[][] cred = new String[2][2];
		cred[0][0]="Abhi";
		cred[0][1]="Abhi@123";
		
		cred[1][0]="nema";
		cred[1][1]="nema@123";
		
		return cred;
	}

}
