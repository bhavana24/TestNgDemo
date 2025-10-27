package assignmentPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {

	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dropdown");
		driver.manage().window().maximize();
		
		
	}
	
	@Test
	void login()
	{
		LoginPage lp= new LoginPage(driver);
		lp.selectDropdown("Albania");
		lp.click_About();
		Assert.assertEquals(driver.getCurrentUrl(), "https://practice.expandtesting.com/about");
	}
	
	//@AfterClass
	void tearDown()
	{
		driver.quit();
	}
}
