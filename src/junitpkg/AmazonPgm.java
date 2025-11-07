package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonPgm {
	ChromeDriver driver;
	@Before
	public void setup() throws Exception {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

	}
	
	@Test
	public void search() throws InterruptedException{
		WebElement searchfield=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchfield.sendKeys("Mobiles",Keys.ENTER);   // keys.Enter the mobile 
		
		WebElement sell=driver.findElement(By.xpath("//div[@id=\"nav-xshop\"]/a[3]"));
		sell.click();
		Thread.sleep(2000);
		
		WebElement topbar=driver.findElement(By.xpath("//a[@href=\"/mobile-phones/b/?ie=UTF8&node=1389401031&ref_=nav_cs_mobiles\"]"));
		topbar.click();
		
		WebElement cart=driver.findElement(By.id("nav-cart-text-container"));
		cart.click();
		
		WebElement signin=driver.findElement(By.xpath("//span[@id=\"nav-link-accountList-nav-line-1\"]"));
		signin.click();
		
		driver.navigate().back();//navigate to back page in browser



		System.out.println("Mobile Search executed successfully");
		
		
	}
	@After
	public void teardown()
	{
		//driver.quit();
	}

}
