package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyText {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();   // to max. the browser window
		String src=driver.getPageSource();
		String expectedtext="Google";
		
		
		if(src.contains(expectedtext)) {
			System.out.println("Text is Present");
		} else {
			System.out.println("Text is not Present");
		}
		
		driver.quit();
		

	}

}
