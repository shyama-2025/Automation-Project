package pomclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FbloginPage 
{ 
	WebDriver driver;
	
	//object repository without using page factory
	By fbemail=By.id("email");
	By fbpassword=By.id("pass");
	By fblogin=By.name("login");
	
	
	//constructors
	
	public FbloginPage(WebDriver driver) 
	{
		this.driver=driver;    // browser details will pass into the instance variable
	}
	public void setvalues(String email, String password) 
	{
		driver.findElement(fbemail).sendKeys(email);
		driver.findElement(fbpassword).sendKeys(password);
		
		
	}
	
	public void login()
	{
		driver.findElement(fblogin).click();
	}
	
}
