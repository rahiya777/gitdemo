package TestCases;

import org.testng.annotations.Test;



import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;

public class BaseClass {
	WebDriver driver;
	 Properties prop;

  @BeforeMethod
  @Parameters("browser")
  public void beforeMethod(String browserName) throws IOException { 
		{
//   driver=new ChromeDriver();
			loadConfigData();
   
   if (browserName.equals("chrome")) {
		driver = new ChromeDriver();
	}

	else if (browserName.equals("firefox")) {
		driver = new FirefoxDriver();
	}
	else if (browserName.equals("edge")) {
		driver = new EdgeDriver();
	}
//		 driver.get("https://groceryapp.uniqassosiates.com/admin/login");
         driver.get(prop.getProperty("baseurl"));
		 driver.manage().window().maximize();//window maximize
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		}
  }

  @AfterMethod
  public void afterMethod() {
	//driver.quit();
  }
  
  public void loadConfigData() throws IOException
  {
  	try {
  		prop =new Properties();
  	} catch (Exception e) {
  		// TODO Auto-generated catch block
  		e.printStackTrace();
  	}
  	String filePath=System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
  	FileInputStream fc=new FileInputStream(filePath);
  	prop.load(fc);
  		
  	
  }
}
