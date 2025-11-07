package testNG_pkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker_pgm {
	ChromeDriver driver;
	@BeforeTest
	public void setup() 
	{
	driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Datepicker.html");
	driver.manage().window().maximize();
	}
	@Test
	public void date() throws Exception {
		WebElement datepick=driver.findElement(By.xpath("//input[@id='datepicker2']"));
		datepick.sendKeys("17/10/2025");
		Thread.sleep(2000);
		System.out.println("Date Selected");
		
		WebElement dt=driver.findElement(By.xpath("//input[@id='datepicker1']"));
		dt.click();
		
		datepicker("August 2026","14");
		
		
		
	}
	private void datepicker(String Expmonth, String expdate) throws Exception 
	{
	
	
	while (true)
	{
		WebElement txt=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div"));
		String month= txt.getText();
		
		System.out.println(month);
		if(month.equalsIgnoreCase(Expmonth))
		{
			break;
		}
		else
		{
			WebElement arrow=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span"));
			arrow.click();  // click the next button to move to the next months
			Thread.sleep(2000);
		}
	} // month selected
	
	//select date
	List<WebElement> date = driver.findElements (By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
	for(WebElement d:date) {
		String datetext=d.getText();
		if (datetext.equals(expdate)) {
			d.click();
			System.out.println("Date selected");
			break;
		}
	}
	
	
	
	}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
