package listenerdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Testcases {
	
	@Test
	public void a_method() {
		
		Assert.assertEquals(123, 123);
		
	}
	
	@Test
	public void b_method() {
		
		Assert.assertEquals(123, 456);
		
	}
	
	@Test(dependsOnMethods= {"b_method"})
	public void c_method() {
		
		Assert.assertEquals(123, 123);
		
	}

}
