package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoHw_Alert 
	
	{
		ChromeDriver driver;
		
		@Before
		public void setup()
		{
			driver=new ChromeDriver();
			driver.get("https://demo.automationtesting.in/Alerts.html");
			driver.manage().window().maximize();
		}
		
		@Test
	    public void alert() throws Exception 
		{
			WebElement btn1=driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]"));
			btn1.click();
			Thread.sleep(2000);

		    Alert a=driver.switchTo().alert();
			a.accept();
			
			Thread.sleep(2000);

			WebElement mainbtn1=driver.findElement(By.xpath("//a[@href=\"#OKTab\"]"));
			mainbtn1.click();
			Thread.sleep(2000);

			
			WebElement btn2=driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]"));
			btn2.click();
			Thread.sleep(2000);

			Alert b=driver.switchTo().alert();
			b.dismiss();
			Thread.sleep(2000);

			
			WebElement mainbtn2=driver.findElement(By.xpath("//a[@href=\"#Textbox\"]"));
			mainbtn2.click();
			Thread.sleep(2000);

			WebElement btn3=driver.findElement(By.xpath("//button[@onclick=\"promptbox()\"]"));
			btn3.click();
			Thread.sleep(2000);

			Alert c=driver.switchTo().alert();
			c.sendKeys("Iam a user");
			c.accept();
			
			
			Thread.sleep(2000);
			
			System.out.println("success");
		}
		@After
		public void teardown() {
			driver.quit();
		}

	}


