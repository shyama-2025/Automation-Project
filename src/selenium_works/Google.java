package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		String actualtitle=driver.getTitle();   //Retrieve the page title
		System.out.println(actualtitle);
		
		String expectedtitle = "google";
		 if (actualtitle.equals(expectedtitle)) //
		 {
			 System.out.println("Title Matched");
		 } 
		 else
		 {
			 System.out.println("Not Matching");
		 }
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//driver.close();            // to close the browser particular tab
		driver.quit();              // save action as of close.
	}

}
