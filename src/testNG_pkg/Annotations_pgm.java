package testNG_pkg;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations_pgm {
	
	@BeforeTest
	public void setup() {
		System.out.println("Before Test Method");
	}
	
	@BeforeMethod
	public void display() {
		System.out.println("Before Method Content");
	}
	
	@Test
	public void test1() {
		System.out.println("Test 1 Method");
	}
	
	@Test
	public void test2() {
		System.out.println("Test 2 Method");
	}
	
	@Test
	public void test3() {
		System.out.println("Test 3 Method");
	}
	
	@AfterMethod
	public void display2 () {
		System.out.println("After Method Content");
		}
	
	@AfterTest
	public void teardown() {
		System.out.println("After Test Content");
	}


}
