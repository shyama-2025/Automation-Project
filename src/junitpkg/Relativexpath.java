package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relativexpath {
	
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement username=driver.findElement(By.xpath("//input[@id='email']"));
		username.sendKeys("abc@gmail.com");
		
		WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
		password.sendKeys("1235");
		
		WebElement loginbutton=driver.findElement(By.xpath("//button[@name='login']"));
		loginbutton.click();
		
		System.out.println("Login successfully");
	}
	
	@After
	public void teardown()
	{
		driver.quit();
	}
	
	

}
