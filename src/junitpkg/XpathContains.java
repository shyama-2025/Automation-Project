package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathContains {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void register() {
	WebElement mail=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
	mail.sendKeys("abc");
	
	WebElement home=driver.findElement(By.xpath("//a[contains(text(),'Rediff Home')]"));
	home.click();
	
		
	}

}
