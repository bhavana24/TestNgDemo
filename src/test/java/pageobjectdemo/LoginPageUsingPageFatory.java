package pageobjectdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageUsingPageFatory {
	
	WebDriver driver;
	
	//constructor
	LoginPageUsingPageFatory(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//locators
	
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement usename_loc;
	
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement passwordloc;
	
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement login_button_loc;
	
	
	
	//Action Methods
	
	void setUsername(String user)
	{
		(usename_loc).sendKeys(user);
	}
		
	void setPassword(String pass)
	{
		(passwordloc).sendKeys(pass);
	}
		
	void ClickLogin()
	{
		(login_button_loc).click();
	}

	

}
