package junitpkg;

import java.io.File;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class HwSS_Rediff {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?");
		driver.manage().window().maximize();
	}
	@Test
	public void screenshot() throws Exception
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("./Screenshots/redif.png"));
		System.out.println("Screenshot saved successfully");
		
		WebElement Gender=driver.findElement(By.xpath("//input[@value='f']"));
		Gender.click();
		boolean p=Gender.isSelected();
		if (p==true) {
			System.out.println("radio button is selected");
		}
		else {
			System.out.println("radio button not selected");
		}
		
		
	}
	@After
	public void teardown()
	{
		driver.quit();
	}

}
