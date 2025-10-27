package groupsDemo;

import org.testng.annotations.Test;

public class Grouping {
	
	@Test(groups= {"sanity"})
	void test1()
	{
		System.out.println("sanity test1");
	}
	
	@Test(groups= {"sanity"})
	void test2()
	{
		System.out.println("sanity test2");
	}

	@Test(groups= {"sanity"})
	void test3()
	{
		System.out.println("sanity test3");
	}


}
