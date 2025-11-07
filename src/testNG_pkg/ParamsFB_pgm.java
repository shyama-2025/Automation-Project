package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamsFB_pgm 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Parameters({"username","password"})
	@Test
	public void login(String username, String password) 
	{
		System.out.println(username);
		System.out.println(password);
		WebElement un=driver.findElement(By.xpath("//input[@id='email']"));
		un.sendKeys(username);
	
		
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys(password);
	
		
		WebElement loginbtn=driver.findElement(By.xpath("//button[@name='login']"));
		loginbtn.click();
		
		System.out.println("Login Successfully");
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
	
	

}
