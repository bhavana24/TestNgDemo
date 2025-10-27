package asertionsdemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Hard_Soft_Assertions {
  @Test
  public void hard() {
	  
	  Assert.assertEquals(123, 345);
	  System.out.println("Hard Assertion");
  }
  
  @Test
  public void soft()
  {
	  SoftAssert sa= new SoftAssert();
	  sa.assertEquals(123, 456);
	  System.out.println("Soft Assertion");
	  sa.assertAll();
  }
  
}
