package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.FbloginPage;

public class fbloginTest 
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
		FbloginPage obj=new FbloginPage(driver);
		obj.setvalues("abs@gmial.com", "abc@123");
		obj.login();
		
	}

}
