package testNG_pkg;


import java.io.File;
import java.io.FileInputStream;


import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SwagLabs_pgm 
{
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display() throws Exception
	{
		FileInputStream f=new FileInputStream("C:\\Users\\USER\\OneDrive\\Desktop\\Demo1.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet("users");   
		int rowcount=sh.getLastRowNum();   
		
		for(int i=1;i<=rowcount;i++) 
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("Username="+username);
			System.out.println("password="+password);
			
			driver.navigate().refresh();
			
	
			WebElement usrname=driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
			usrname.sendKeys(username);
			
			WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
			pass.sendKeys(password);
			
			WebElement submitbtn=driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
			submitbtn.click();
			
			String expectedurl="https://www.saucedemo.com/inventory.html";
			String actualurl=driver.getCurrentUrl();
			System.out.println(actualurl);
			if (expectedurl.equals(actualurl)) 
			{
				System.out.println("Login successfuly");
				Thread.sleep(4000);
				
			{
				System.out.println("Title :"+driver.getTitle());
			}
				
			WebElement sortlist=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));
			sortlist.click();
			
			WebElement selectopt=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select/option[3]"));
			selectopt.click();
				
			WebElement product=driver.findElement(By.xpath("//*[@id=\"item_1_title_link\"]/div"));
			product.click();
			Thread.sleep(4000);
			
			WebElement addtocart=driver.findElement(By.xpath("//*[@id=\"add-to-cart\"]"));
			addtocart.click();
			Thread.sleep(2000);
			
			WebElement cart=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
			cart.click();
			Thread.sleep(2000);
			
			WebElement checkout=driver.findElement(By.xpath("//*[@id=\"checkout\"]"));
			checkout.click();
			Thread.sleep(2000);
			
			WebElement fname=driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
			fname.sendKeys("Amy");
			
			WebElement lname=driver.findElement(By.xpath("//*[@id=\"last-name\"]"));
			lname.sendKeys("m");
			
			WebElement code=driver.findElement(By.xpath("//*[@id=\"postal-code\"]"));
			code.sendKeys("789565");
			Thread.sleep(2000);
			
			WebElement cont=driver.findElement(By.xpath("//*[@id=\"continue\"]"));
			cont.click();
			Thread.sleep(2000);
			
			WebElement finish=driver.findElement(By.xpath("//*[@id=\"finish\"]"));
			finish.click();
			Thread.sleep(2000);
			

			File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s, new File("./Screenshots/Swaglabs.png"));
			{
				System.out.println("Screenshot saved successfully!");
			}
			
			Thread.sleep(2000);
			
			WebElement backtohome=driver.findElement(By.xpath("//*[@id=\"back-to-products\"]"));
			backtohome.click();
			Thread.sleep(2000);
			
			WebElement hamburgerMenu=driver.findElement(By.xpath("//*[@id=\"react-burger-menu-btn\"]"));
			hamburgerMenu.click();
			
			WebElement logout=driver.findElement(By.xpath("//*[@id=\"logout_sidebar_link\"]"));
			logout.click();
			{
				System.out.println("Logout successfuly");
			}
			
		}else 
			{
				System.out.println("Login failed");	
				}
			
		}
		
		
		
	}
	@AfterTest
	public void teardown() 
	{
		driver.quit();
	}

}
