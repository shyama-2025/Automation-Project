package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/USER/OneDrive/Desktop/Java%20programs/Alert.html");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void alertmthd() throws Exception
	{
		WebElement alertbutton=driver.findElement(By.xpath("//input[@value='Display alert box']"));
		alertbutton.click();
		
		Thread.sleep(2000);
		
		Alert a=driver.switchTo().alert(); //Alert is an interface.
		a.accept();
	
		
		WebElement firstname=driver.findElement(By.xpath("//input[@name='firstname']"));
		firstname.sendKeys("Shyama");
		
		WebElement lastname=driver.findElement(By.xpath("//input[@name='lastname']"));
		lastname.sendKeys("Varma");
		
		WebElement submitbutton=driver.findElement(By.xpath("//input[@value='Submit']"));
		submitbutton.click();
		
		System.out.println("Login Successful");
		
	}
	
	@After
	public void teardown()
	{
		//driver.quit();
	}
}
