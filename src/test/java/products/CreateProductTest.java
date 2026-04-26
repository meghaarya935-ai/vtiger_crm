package products;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateProductTest {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//Login
		
		driver.get("http://localhost:8888/index.php?module=Products&action=index");
		
		//enter username and password 
		
		WebElement Username=driver.findElement(By.name("user_name"));
		
		Username.sendKeys("admin");
		
		WebElement password=driver.findElement(By.name("user_password"));
		
		password.sendKeys("admin");
		
		//Login
		
		driver.findElement(By.id("submitButton")).click();
		
		// Click & Create Product
		
		driver.findElement(By.linkText("Products")).click();
		
		//click add product
		
		driver.findElement(By.cssSelector("img[title='Create Product...']")).click();
		
		// fill data
		
		String product1="boat";
		
		WebElement productName=driver.findElement(By.name("productname"));
		
		productName.sendKeys(product1);
		
		//save 
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

//		verification
		
		String productName1 = driver.findElement(By.id("dtlview_Product Name")).getText();
		
		boolean status = productName1.equals(product1);
		
		if (status) {
			
			System.out.println("product created successfully!!!");
			
		} 
		else {
			
			System.out.println("Failed.....");
		}

//		logout
		
		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		
		profile.click();
		
		driver.findElement(By.linkText("Sign Out")).click();


		Thread.sleep(5000);
		
		driver.quit();

	}

}
