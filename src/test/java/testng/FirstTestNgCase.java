package testng;
import org.testng.annotations.Test;

public class FirstTestNgCase {
	
	@Test(priority=1)
	void open_url()
	{
		System.out.println("open url");
	}
	@Test(priority=2)
	void login()
	{
		System.out.println("login to app");
	}
	@Test(priority=3)
	void close_url()
	{
		System.out.println("close url");
	}
}
