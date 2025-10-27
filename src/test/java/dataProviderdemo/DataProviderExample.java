package dataProviderdemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExample {
	
	WebDriver driver;
  @BeforeClass
  public void login()  {
	  driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	  
	 
  }
  
  @AfterClass
  public void logout() {
	  
	  driver.close();
  }
  
  
  @Test(dataProvider="dp")
  public void set_Data(String email, String password) throws InterruptedException
  {
	  driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(3000);
  }
  
  @DataProvider(name="dp", indices= {0,3})
  Object[][] data()
  {
	  Object s[][]= 
			  
			  {{"Drtyu","poiu"},{"werty","jkl"},{"Admin","admin123"}};
			  
			  return s;
			  
	  }
  }
  
  

