package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.FbloginPF;


public class FbloginPFTest 
{

	WebDriver driver;
	@BeforeTest
	public void flogin() 
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void display() 
	{
		FbloginPF obj=new FbloginPF(driver);
		obj.setValues("abs@gmial.com", "abc@123");
		obj.login();
		
	}

}
