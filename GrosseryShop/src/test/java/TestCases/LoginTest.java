package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.LoginPage;

public class LoginTest extends BaseClass {
	LoginPage log;
	@Test(priority = 1)
	public void PageFactory() //login with page factory
	{
		  log = new LoginPage(driver);
		  log.login("admin", "admin");
	}

  //login without page factory
   @Test(priority = 2)
  
  public void Loginpage() {
	
		WebElement txtUsername = driver.findElement(By.name("username")); //to get username
		txtUsername.sendKeys("admin");	 
		WebElement txtPassword = driver.findElement(By.name("password")); //to get password
		txtPassword.sendKeys("admin");	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		// Locate the element by link text
		WebElement homeLink = driver.findElement(By.linkText("Home"));

		// Get the text of the element
		String Text = homeLink.getText();

		// Print the text
		System.out.println("Get text is: " + Text);

		String expectedtext = "Home";
		Assert.assertEquals("Text Mismatch", Text,expectedtext);
  }
  @Test(priority = 3)
  public void loginFail()
  {
		WebElement txtUsername = driver.findElement(By.name("username")); //to get username
		txtUsername.sendKeys("admin");	 
		WebElement txtPassword = driver.findElement(By.name("password")); //to get password
		txtPassword.sendKeys("admin2");	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));  
  }
}
