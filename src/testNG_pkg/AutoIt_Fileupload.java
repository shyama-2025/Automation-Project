package testNG_pkg;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AutoIt_Fileupload 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	@SuppressWarnings("deprecation")
	@Test
	public void display() throws Exception
	{
	WebElement uploadbtn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
	uploadbtn.click();
	
	Runtime.getRuntime().exec("C:\\Users\\USER\\OneDrive\\Desktop\\Selenium Works\\Auto IT\\File Upload.exe");
	Thread.sleep(5000);
	}

}
