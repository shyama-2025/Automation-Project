package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCode_FB 
{
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		List <WebElement> li=driver.findElements(By.tagName("a"));        // findElements uses to locate multiply elements. tagname used to locate the specific tag names.
		int linkcount=li.size();
		System.out.println("Number of links available: "+linkcount);
		
		if(linkcount==30) {
			System.out.println("Link count is matching");
		}else {
			System.out.println("Link count is not matching");
		}
		for (WebElement e:li) {
		String link=e.getDomAttribute("href");  //<a href="www.facebook.com">
		String linktext=e.getText();
		//System.out.println(link+" ---- "+linktext);
		verify(link);
		}
	}

	private void verify(String link) {
		try {
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			if(con.getResponseCode()==200)
				{
				System.out.println("Success respnse code is 200---"+link);
				}
			else if(con.getResponseCode()==404)
				{
				System.out.println("Broken link response code is 404---"+link);
				}
		}
		
			
		 catch (Exception e) {
			// TODO: handle exception
		 {
			System.out.println(e.getMessage());
		}
		
	}

		
	}
	}
	

