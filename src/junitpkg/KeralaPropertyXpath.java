package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPropertyXpath {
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
		WebElement username=driver.findElement(By.xpath("//input[@id='ulogin']"));
		username.sendKeys("abcd@gmail.com");
		
		//WebElement username=driver.findElement(By.xpath("//input[@id='log']")); // if any issues in the xpath, name, value then "no such element exception"
		//username.sendKeys("abcd@gmail.com");
		
		WebElement password=driver.findElement(By.xpath("//input[@name='upass']"));
		password.sendKeys("7855");
		
		WebElement loginbutton=driver.findElement(By.xpath("//input[@id='sub_logbtn']"));
		loginbutton.click();
		
		System.out.println("Login Successfully");
	}
	@After
	public void teardown()
	{
		driver.quit();
	}

}
