package practiceTestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContactTest {

	public static void main(String[] args) throws InterruptedException {
		
		// Open Broswer
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost:8888/index.php?action=index&module=Home");
		Thread.sleep(2000);
		
		
		// login username  & password
		
		WebElement UserName=driver.findElement(By.name("user_name"));
		UserName.sendKeys("admin");
		WebElement Password=driver.findElement(By.name("user_password"));
		Password.sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(2000);
		
		
		// click contact 
		
		driver.findElement(By.linkText("Contacts")).click();
		
		// click plus icons
		
		driver.findElement(By.cssSelector("img[title='Create Contact...']")).click();
		Thread.sleep(5000);
		
		
		// fill the data
		String ContactName="Ram";
		 WebElement LastName=driver.findElement(By.name("lastname"));
		 LastName.sendKeys("Ram");
		
		 // save data
		 driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		 Thread.sleep(5000);
		 
		 // validation
		 
		 String conName=driver.findElement(By.id("dtlview_Last Name")).getText();
		 boolean status=conName.equals(conName);
		 if(status)
		 {
			 System.out.println("Sucessfully..");
		 }
		 else
		 {
			 System.out.println("Failed...");
		 }
		 // logout
		 WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
			profile.click();
			
			driver.findElement(By.linkText("Sign Out")).click();
			Thread.sleep(5000);
			 
			driver.quit();
	}

}
