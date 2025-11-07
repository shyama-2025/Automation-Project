package testNG_pkg;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Grouping_pgm2 
{
	@BeforeTest(alwaysRun = true)
	public void display() 
	{
		System.out.println("Before Test Method");
	}
	@Test(priority=2,groups = "Sanity")
	public void test1() 
	{
		System.out.println("Test 1 Method");
	}
	
	@Test(priority=1,groups = "Sanity")
	public void test2() 
	{
		System.out.println("Test 2 Method");
	}
	
	@Test(priority=4,groups = "Smoke")
	public void test3() 
	{
		System.out.println("Test 3 Method");
	}
	
	@Test(priority=3,groups = "Smoke")
	public void test4() 
	{
		System.out.println("Test 4 Method");
	}
	
	@Test(priority=5,groups = {"Regrission","Smoke"})
	public void test5() 
	{
		System.out.println("Test 5 Method");
	}
	
	@AfterTest(alwaysRun = true)
	public void aftertest()
	{
		System.out.println("After Test Method");
	}

}
