package contacts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import page.contact.ContactPage;

public class CreateContactTestWithTestNG {
	@Test
	public void createContact() throws InterruptedException {

		// browser opening
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//				login
		driver.get("http://localhost:8888/");

		ContactPage contPage = new ContactPage(driver);
//		enter username and password 
		WebElement username = driver.findElement(By.name("user_name"));
		username.sendKeys("admin");
		WebElement password = driver.findElement(By.name("user_password"));
		password.sendKeys("admin");

////		click on login button
//		driver.findElement(By.id("submitButton")).click();
		contPage.getSubmitButton().click();

//		create one contact
//		click on contacts link
		driver.findElement(By.linkText("Contacts")).click();

//		click on plus icon
		driver.findElement(By.cssSelector("img[title='Create Contact...']")).click();

//		fill the form
		String orgName = "Sharma";
		WebElement orgField = driver.findElement(By.name("lastname"));
		orgField.sendKeys(orgName);

//		save 
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

//		verification
		String actOrgName = driver.findElement(By.id("dtlview_Last Name")).getText();
		boolean status = actOrgName.equals(orgName);
		if (status) {
			System.out.println("Contact created successfully!!!");
		} else {
			System.out.println("Failed.....");
		}

//		logout
		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		profile.click();
		driver.findElement(By.linkText("Sign Out")).click();

//		browser closing
		Thread.sleep(3000);
		driver.quit();

	}

}
