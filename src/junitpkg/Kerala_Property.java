package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Kerala_Property {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		}
	@Test
	public void login()
	{
		System.out.println("Login Page");
		driver.findElement(By.id("ulogin")).sendKeys("Shyama");
		driver.findElement(By.name("upass")).sendKeys("qwedsa");
		driver.findElement(By.id("sub_logbtn")).click();
		
	}
   @After
   public void teardown()
   {
	   driver.quit();
   }
}
