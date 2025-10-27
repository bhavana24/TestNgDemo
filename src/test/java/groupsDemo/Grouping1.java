package groupsDemo;

import org.testng.annotations.Test;

public class Grouping1 {
	
	@Test(groups= {"regression"})
	void test4()
	{
		System.out.println("reg test4");
	}
	
	@Test(groups= {"regression"})
	void test5()
	{
		System.out.println("reg test5");
	}

	@Test(groups= {"regression"})
	void test6()
	{
		System.out.println("reg test6");
	}


}
