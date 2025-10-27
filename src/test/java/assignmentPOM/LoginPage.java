package assignmentPOM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {
	
	WebDriver driver;
	WebDriverWait wait;
	//constructor
	
	LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	}

	
	//LOcators
	
	@FindBy(xpath="//select[@id='country']")
	WebElement dropdown_loc;
	
	@FindBy(xpath="//a[normalize-space()='About']")
	WebElement About_loc;
	
	
	//Action Methods
	
	public void selectDropdown(String text)
	{
		wait.until(ExpectedConditions.elementToBeClickable(dropdown_loc));
		new Select(dropdown_loc).selectByVisibleText(text);
	}
	
	public void click_About()
	{
		About_loc.click();
		
	}
}
