package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoisdisplayed {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php");
		driver.manage().window().maximize();
		}
	@Test
	public void googlesearch()
	{
		WebElement rediflogo=driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
		//boolean 1=rediflogo.isDisplayed();
		//if(1==true)
		{
			System.out.println("Logo is Present");
		}
		//else {
			System.out.println("Logo is not present");
		}
	}
	
	


