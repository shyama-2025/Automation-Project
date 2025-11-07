package testNG_pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TrivagoDtPicker_Pgm 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.trivago.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void checkinout() throws Exception
	{
		
		WebElement checkdtd=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/fieldset/button/span/span[2]/span[2]"));
		checkdtd.click();
		Thread.sleep(2000);
		
		WebElement checkindtd=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[2]/div/div/div[1]/div[2]/button[33]/time"));
		checkindtd.click();
		
		
		{
			System.out.println("Checkin date selected");
		}
		
		WebElement checkoutdtd=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[2]/div/div/div[2]/div[2]/button[11]/time"));
		checkoutdtd.click();
		{
			System.out.println("Checkout date selected");
		}
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
	
	
	
		
		
	
	

}
