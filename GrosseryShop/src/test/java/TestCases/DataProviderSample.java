package TestCases;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderSample {
	
  @Test(dataProvider = "logindata")
  
  public void login(String username, String password) {
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://groceryapp.uniqassosiates.com/admin/login");
		 driver.manage().window().maximize();//window maximize
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		 
		 
	  WebElement txtUsername = driver.findElement(By.name("username")); //to get username
		txtUsername.sendKeys(username);	 
		WebElement txtPassword = driver.findElement(By.name("password")); //to get password
		txtPassword.sendKeys(password);	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
  }
  
  @DataProvider(name="logindata")
  public Object[][] getData()
  {
	  return new Object[][] {
		  {"admin","admin"},
		  {"user2","user2"},
		  {"user3","user3"}
	  };
  }
}
