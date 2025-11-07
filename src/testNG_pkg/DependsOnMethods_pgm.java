package testNG_pkg;

import org.testng.annotations.Test;

public class DependsOnMethods_pgm {
	@Test 
	public void reg() {
		System.out.println("Registraton Method");
	}
	
	@Test (dependsOnMethods = "reg")
	public void log() {
		System.out.println("Login Method");
	}
	
	@Test (dependsOnMethods = {"reg","log"})
	public void home() {
		System.out.println("Home Method");
	}

}
