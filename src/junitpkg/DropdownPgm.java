package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.junit.internal.Checks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPgm {
	
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?");
		driver.manage().window().maximize();
	}
	
	@Test
	public void dropdown()
	{
	WebElement day=driver.findElement(By.xpath("//select[@class='day']"));
	Select se=new Select(day);
	
	//se.selectByIndex(3);
	//se.selectByValue("05");
	se.selectByVisibleText("23");
	
	WebElement month=driver.findElement(By.xpath("//select[@class='middle month']"));
	Select se1=new Select(month);
	se1.selectByVisibleText("APR");
	
	WebElement year=driver.findElement(By.xpath("//select[@class='year']"));
	Select se2=new Select(year);
	se2.selectByVisibleText("1997");
	
	
	}
	
	

}
