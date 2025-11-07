package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextVerify {
	
	ChromeDriver driver;
	
	@Before
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void titleverification()
	{
		String actualtitle=driver.getTitle();
		System.out.println("Actual Title: "+actualtitle);
		String expectedtitle="Facebook";
		if (actualtitle.equals(expectedtitle)) {
			System.out.println("Title Matching");
		} else {
			System.out.println("Title Not Matching");
		}
	} 
	
	 @After
	 public void teardown()
	 {
		 driver.quit();
	 }

}
