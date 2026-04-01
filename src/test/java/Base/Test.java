package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class Test extends BaseTest {
	public static void main(String args[]) {
	
	public Test(WebDriver driver) {
		super(driver);
	}

	WebDriver driver;
 
  @BeforeClass
  public void setUp() {
	WebDriver  driver = new ChromeDriver();
	driver.get(" https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	
	  
  }
  
  
  void testlogin() {
	  BaseTest bt = new BaseTest(driver);
	  bt.setUsername("Admin");
	  bt.setPassword("admin123");
	  bt.login();
	  
  }
  

  @AfterClass
  public void afterClass() {  
	  driver.quit();
  }

}
}
