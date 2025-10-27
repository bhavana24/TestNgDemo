package asertionsdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethodsDemo {
  @Test
  public void login() {
	  
	  Assert.assertTrue(false);
  }
  
  @Test(dependsOnMethods={"login"})
 public void search() {
	  
	  Assert.assertTrue(true);
  }
  
 @Test(dependsOnMethods={"login","search"})
 public void adv() {
	  
	  Assert.assertTrue(true);
 }
 
 @Test
 public void logout() {
	  
	  Assert.assertTrue(true);
}
}
