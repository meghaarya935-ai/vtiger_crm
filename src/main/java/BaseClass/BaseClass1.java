package BaseClass;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class BaseClass1 {
	
	public WebDriver driver;
	
	public void openBro()
	{
		driver=new ChromeDriver();
	
	}
}
