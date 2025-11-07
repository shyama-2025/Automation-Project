package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropPgm 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
		
	}
	@Test
	public void display()
	{
		WebElement src=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement des=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p"));
		Actions act=new Actions(driver);
		act.dragAndDrop(src, des);
		act.perform();
		System.out.println("Dropped");
		
	}
	
	@AfterTest
	public void teardown() 
	{
		driver.quit();
	}
	

}
