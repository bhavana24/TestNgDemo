package pageobjectdemo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class LoginTest {

	WebDriver driver;

	@BeforeClass
	void setUp() {
		driver = new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
	}

	@Test
	void login()  {
		//LoginPage lp = new LoginPage(driver);
		LoginPageUsingPageFatory lp= new LoginPageUsingPageFatory(driver);
		lp.setUsername("Admin");
		lp.setPassword("admin123");
		lp.ClickLogin();
	

	}

	@AfterClass
	void tearDown() {
		driver.quit();
	}
}
