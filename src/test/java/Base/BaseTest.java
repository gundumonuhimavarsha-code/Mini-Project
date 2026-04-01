package Base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BaseTest {
	WebDriver driver;
	
	//constructor
	public BaseTest(WebDriver driver)
	{
		this.driver = driver;	
	}
	
	//Locator
	By username = By.xpath("//input[@name='username']");
	By password = By.xpath("//input[@name='password']");
	By Loginbtn = By.xpath("//input[@type='submit']");
	
	//Action Method
	public void setUsername(String user)
	{
		driver.findElement(username).sendKeys(user);
		
	}
	
	public void setPassword(String passwords)
	{
		driver.findElement(password).sendKeys(passwords);
	}
	
	public void login()
	{
		driver.findElement(Loginbtn).click();
	}
	
	

}
