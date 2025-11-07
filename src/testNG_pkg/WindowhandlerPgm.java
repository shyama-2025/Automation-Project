package testNG_pkg;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowhandlerPgm {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void text() throws Exception
	{
		String parentwindow=driver.getWindowHandle();
		System.out.println("Title of goodle "+driver.getTitle());
		
		//driver.swithTo().newWindow(WindowType.WINDOW);
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		System.out.println(driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		System.out.println(driver.getTitle());
		
		ArrayList<String>windowdetails=new ArrayList<>(driver.getWindowHandles()); // to store all open browser
		
		driver.switchTo().window(windowdetails.get(1));
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		driver.switchTo().window(parentwindow);
	}

}
