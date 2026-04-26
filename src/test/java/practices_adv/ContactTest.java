package practices_adv;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ContactTest {

	@Test
	
	public void createContactTest() throws InterruptedException {		 // test case
		
		// open Browser
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		// login
		
		driver.get("http://localhost:8888/index.php?action=index&module=Home");
		
		// login user name & password
		
		WebElement Username =driver.findElement(By.name("user_name"));
         Username.sendKeys("admin");
         
       WebElement   Password=driver.findElement(By.name("user_password"));
       Password.sendKeys("admin");
       
       // click
       
       driver.findElement(By.id("submitButton")).click();
       
       //create one contact
       
       driver.findElement(By.linkText("Contacts")).click();
       
       //click plus 
       
       driver.findElement(By.cssSelector("img[title='Create Contact...']")).click();
       
       // fill the form
       
       String conName="Arya";
       
       WebElement confield =driver.findElement(By.name("lastname"));
       confield.sendKeys(conName);
       
       // save
       
       driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
       
       // varifiy
       
       String actconName =driver.findElement(By.id("dtlview_Last Name")).getText();
       
       boolean status = actconName.equals(conName);
       
       if(status)
       {
    	   System.out.println("Contact create successfully...");
       }
       
       else
       {
    	   System.out.println("Failed...");
    	   
       }
       
       Thread.sleep(5000);
      WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
      
      profile.click();
      
      
      driver.findElement(By.linkText("Sign Out")).click();
      
       Thread.sleep(7000);
       
       driver.quit();
	}

}
