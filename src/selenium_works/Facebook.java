package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		String scr=driver.getPageSource();
		String expectedtitle="facebook";
		String actualtitle=driver.getTitle();
		System.out.println(actualtitle);
		
		if (scr.contains(expectedtitle)) {
			System.out.println("Text is Present");
		} else {
			System.out.println("Text is Not Present");
		}
        driver.quit();
	}

}
