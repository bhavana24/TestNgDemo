package pageobjectdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	
	
	//constructor
	
	WebDriver driver;
	
	LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	//Locators
	
By usename_loc=By.xpath("//input[@placeholder='Username']");
By passwordloc=By.xpath("//input[@placeholder='Password']");
By login_button_loc=By.xpath("//button[normalize-space()='Login']");


   //Action Methods


void setUsername(String user)
{
	driver.findElement(usename_loc).sendKeys(user);
}
	
void setPassword(String pass)
{
	driver.findElement(passwordloc).sendKeys(pass);
}
	
void ClickLogin()
{
	driver.findElement(login_button_loc).click();
}


}
