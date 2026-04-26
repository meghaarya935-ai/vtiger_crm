package practices_adv;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion {
	@Test
	public void nullnotNull() {
		
		 
		Object obj1 = null;
		Object obj2 = new Object();
										//Assert assert = new Assert();
		Assert.assertNull(obj2);
		Assert.assertNotNull(obj1);

	}
}
