package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Kerala_Property2 {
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
		WebElement username=driver.findElement(By.id("ulogin"));
		username.sendKeys("Abcd");
		
		WebElement password=driver.findElement(By.name("upass"));
		password.sendKeys("12336");
		
		WebElement login=driver.findElement(By.id("sub_logbtn"));
		login.click();
		
		System.out.println("Login Successful");
		
	}
   @After
   public void teardown()
   {
	   driver.quit();
   }

}
