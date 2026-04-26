package practiceTestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateLeadsTest {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		// login
		
		driver.get("http://localhost:8888/index.php?action=Login&module=Users");
		
		//enter username and password
		
		WebElement username=driver.findElement(By.name("user_name"));
		username.sendKeys("admin");
		
		WebElement Password =driver.findElement(By.name("user_password"));
		Password.sendKeys("admin");
		
		driver.findElement(By.id("submitButton")).click();
		
		// click to leads
		
		driver.findElement(By.linkText("Leads")).click();
		
		// click plus icon
		
		driver.findElement(By.cssSelector("img[title='Create Lead...']")).click();
		
		// fill the from
		
		String Lastname="Yogesh";
		WebElement lastNameField=driver.findElement(By.name("lastname"));
		lastNameField.sendKeys(Lastname);
		
		String comName="HCL";
		WebElement comNameField=driver.findElement(By.name("company"));
		comNameField.sendKeys(comName);
		
		// save data 
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		
		//Verification data
		
		 String actLastName =driver.findElement(By.id("dtlview_Last Name")).getText();
		boolean instatus = actLastName.equals(Lastname);
		
		 String actCompName=driver.findElement(By.id("dtlview_Company")).getText();
		 boolean cnstatus=actCompName.equals(comName);
		 
		 if(instatus && cnstatus)
		 {
			 System.out.println("Leads created successfully");
		 }
		 else
		 {
			 System.out.println("Failed");
		 }
		
		 // logout 
		 WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		 profile.click();
		 
		 driver.findElement(By.linkText("Sign Out"));
		 
		Thread.sleep(5000);
		
		driver.quit();
	}

}
