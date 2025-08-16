package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this); //we need to give this line to make page factory work
	}
	
	@FindBy(name="username") 
    WebElement userNameField;
	@FindBy(name="password")
    WebElement passWordField;
	@FindBy(xpath="//button[text()='Sign In']")
    WebElement signInBtn;
	
	public void login(String userName , String passWord ) //method to login
	{
		userNameField.sendKeys(userName);
		passWordField.sendKeys(passWord);
		signInBtn.click();
	}
	
}
