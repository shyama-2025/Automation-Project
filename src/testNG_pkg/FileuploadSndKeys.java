package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileuploadSndKeys {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void upload()
	{
		WebElement textbox=driver.findElement(By.xpath("//input[@id=\'uploadfile_0\']"));
		textbox.sendKeys("\"C:\\Users\\USER\\OneDrive\\Desktop\\demo.pdf\"");
		System.out.println("Upload successfully");
	}

}
