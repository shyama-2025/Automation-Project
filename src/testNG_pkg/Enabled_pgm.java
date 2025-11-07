package testNG_pkg;

import org.testng.annotations.Test;

public class Enabled_pgm {
	@Test (priority=2, enabled=false) // this method is disabled.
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
