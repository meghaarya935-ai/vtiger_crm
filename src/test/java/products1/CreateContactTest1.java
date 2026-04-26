package products1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateContactTest1 {

	public static void main(String[] args) throws InterruptedException {
		
		//Browser Open
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		// login app
		driver.get("http://localhost:8888/index.php?action=index&module=Home");
		// Enter Username & Password
		
	 WebElement Username= driver.findElement(By.name("user_name"));
	    Username.sendKeys("admin");
	    
	     WebElement Password=driver.findElement(By.name("user_password"));
	     Password.sendKeys("admin");
	     
	     // login click
	     driver.findElement(By.id("submitButton")).click();
	     
	     // click on contact
	     
	     driver.findElement(By.linkText("Contacts")).click();
	     
	     // click plus button
	     driver.findElement(By.cssSelector("img[title='Create Contact...']")).click();
	     
	     // fill the form
	     String ConName="Arya";
	     WebElement ConField=driver.findElement(By.name("lastname"));
	     ConField.sendKeys(ConName);
	     
	     // save 
	     
	     driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
	     
	     // varification data
	    String actConName = driver.findElement(By.id("dtlview_Last Name")).getText();
	     boolean status=actConName.equals(ConName);
	     if(status)
	     {
	    	 System.out.println("Contact Create Successfully");
	     }
	     else
	     {
	    	 System.out.println("Failed");
	     }
	     // logout 
	   WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
	   profile.click();
	   
	   driver.findElement(By.linkText("Sign Out")).click();
	     
	     
		Thread.sleep(10000);
		driver.quit();
		
		
		
	}

}
