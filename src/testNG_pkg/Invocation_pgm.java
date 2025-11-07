package testNG_pkg;

import org.testng.annotations.Test;

public class Invocation_pgm {
	
	@Test (priority=2,invocationCount = 2) // invocationCount is used to run the same test 2 times.
	public void abc() {
		System.out.println("Method abc");
	}
	
	@Test (priority=3)
	public void xyz() {
		System.out.println("Method xyz");
	}
	
	@Test (priority=1)
	public void lmn() {
		System.out.println("Method lmn");
	}


}
