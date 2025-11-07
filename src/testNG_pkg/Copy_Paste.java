package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copy_Paste 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception 
	{
		WebElement fullname=driver.findElement(By.xpath("//input[@placeholder='Enter your full name']"));
		fullname.sendKeys("abc");
		
		Actions act=new Actions(driver);
		act.keyDown(fullname,Keys.CONTROL) .sendKeys("a"); // to press the control key we use keys.control
		act.keyUp(Keys.CONTROL);                           // release the control key
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c");  // to copy the text ctrl+c
		act.keyUp(Keys.CONTROL);
		
		WebElement email=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		act.keyDown(email,Keys.CONTROL).sendKeys("v");
		act.keyUp(Keys.CONTROL);
		act.perform();              // to execute the action class methods.
		
		Thread.sleep(2000);
		System.out.println("Successfully copied");
		
	}
	
	@AfterTest
	public void teardown() 
	{
		driver.quit();
	}

}
