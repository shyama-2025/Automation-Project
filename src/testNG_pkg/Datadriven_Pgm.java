package testNG_pkg;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven_Pgm 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup() 
	{
	driver=new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	driver.manage().window().maximize();
	}
	@Test
	public void display() throws Exception 
	{
		FileInputStream f=new FileInputStream("C:\\Users\\USER\\OneDrive\\Desktop\\Demo.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f); //excel workbook
		XSSFSheet sh=wb.getSheet("login");   // sheet Details
		int rowcount=sh.getLastRowNum();     // row count
		
		for(int i=1;i<=rowcount;i++) {
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("Username="+username);
			System.out.println("password="+password);
			
			driver.navigate().refresh();
			
			WebElement usrname=driver.findElement(By.xpath("//input[@name='username']"));
			usrname.sendKeys(username);
			
			WebElement pass=driver.findElement(By.xpath("//*[@id=\'password']"));
			pass.sendKeys(password);
			
			WebElement submitbtn=driver.findElement(By.xpath("//*[@id=\'submit\']"));
			submitbtn.click();
			
			String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
			String actualurl=driver.getCurrentUrl();
			System.out.println(actualurl);
			if (expectedurl.equals(actualurl)) {
				System.out.println("Login successfuly");
			}else {
				System.out.println("Login failed");	}
			
			//XSSFCell cell=sh.getRow(i).createCell(2);
			//if (expectedurl.equals(actualurl)) {
			//System.out.println("Login successfuly");
			//cell.setCellValue("Pass");
			//}else {
			//System.out.println("Login failed");
			//cell.setCellValue("Fail");
			
			//FileOutputStream outputstream=new FileOutputStream("C:\\Users\\USER\\OneDrive\\Desktop\\Demo.xlsx");
			//wb.write(outputstream);
		//}
			
	}
	
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

	

}
