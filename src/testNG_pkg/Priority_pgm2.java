package testNG_pkg;

import org.testng.annotations.Test;

public class Priority_pgm2 {
	
	@Test (priority=2)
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
