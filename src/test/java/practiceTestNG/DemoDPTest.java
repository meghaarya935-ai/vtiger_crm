package practiceTestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoDPTest {
  @Test(dataProvider="getData")
	public void loginFBTest(String userName,String password)
	{
		String Username= "Admin";
		String Password="Admin@123";
		System.out.println(Username +":"+ Password);
	}
  @DataProvider
  public String[][]getData()
  {
	  String[][]cred= new String[2][2];
	  cred[0][0]="Megha";
	  cred[0][1]="megj@123";
	  cred[1][0]="Ram";
	  cred[1][1]="Ram@123";
	  return cred;
  }
}
