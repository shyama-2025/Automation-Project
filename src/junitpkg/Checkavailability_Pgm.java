package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkavailability_Pgm {
	ChromeDriver driver;
	@Before
	public void setupt() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display() {
	WebElement checkavailability=driver.findElement(By.xpath("//input[@value='Check availability']"));
	String expectedtext="Check availability";
	String actualtext=checkavailability.getDomAttribute("Value");
	System.out.println(actualtext);
	if(expectedtext.equals(actualtext))
	{
		System.out.println("text are matching");
	}
	else {
		System.out.println("not matching");
	}
	}

}
