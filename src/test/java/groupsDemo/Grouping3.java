package groupsDemo;

import org.testng.annotations.Test;

public class Grouping3 {

	@Test(groups= {"functional", "sanity","regression"})
	void test7()
	{
		System.out.println("fun test7");
	}
	
	@Test(groups= {"functional", "sanity","regression"})
	void test8()
	{
		System.out.println("fun test8");
	}

	
}
