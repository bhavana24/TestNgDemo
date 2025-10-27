package testng;

import org.testng.annotations.*;

public class AnnotationsDemo {

	@Test
	void login()
	{
	System.out.println("login functinality");
	}
	
	@BeforeTest
	void BTest()
	{
		System.out.println("BeforeTest.xml");
	}
	
	@AfterTest
	void ATest()
	{
		System.out.println("AfterTest.xml");
	}
	
	@BeforeClass
	void BClass()
	{
		System.out.println("BeforeClass");
	}
	
	@AfterClass
	void AClass()
	{
		System.out.println("AfterClass");
	}
	
	
	@BeforeMethod
	void BMethod()
	{
		System.out.println("BeforeMethod");
	}
	
	@AfterMethod
	void Amethod()
	{
		System.out.println("AfterMethod");
	}
	
	
}
