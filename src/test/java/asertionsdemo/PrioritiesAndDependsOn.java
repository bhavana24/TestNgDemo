package asertionsdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class PrioritiesAndDependsOn {

	@Test(priority=1)
	  public void login() {
		  
		  Assert.assertTrue(true);
	  }
	  
	  @Test(priority=2,dependsOnMethods={"login"})
	 public void search() {
		  
		  Assert.assertTrue(true);
	  }
	  
	 @Test(priority=3)
	 public void adv() {
		  
		  Assert.assertTrue(true);
	 }
	 
	 @Test(priority=4)
	 public void logout() {
		  
		  Assert.assertTrue(true);
	}
}
