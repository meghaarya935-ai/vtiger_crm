package Testing_extra;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoContactTest {
	@Test(priority = -1)
	public void createContactTest() {
		Reporter.log("Contact create Successfully");
	}

	@Test(priority = 0)
	public void modifyContactTest() {
		Reporter.log("Contact create Successfully");
	}

	@Test(priority = 1)
	public void deleteContactTest() {
		Reporter.log("Contact create Successfully");
	}
}
