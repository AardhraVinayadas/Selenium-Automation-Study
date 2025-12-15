package testng_pkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazon_mouseaction {
	
	ChromeDriver driver ;
	
	@BeforeTest
	public void setUp() {
		
		driver = new ChromeDriver ();
		driver.get("https://www.amazon.in/");
		
		try {  // because ---not sure if it comes or not
		WebElement ele = driver.findElement(By.xpath("//button[(@type='submit')]"));
			ele.click();
		}
		catch (Exception e){
			
		}
	}
	
	@Test
	public void Amazon () throws Exception {
		
		
	  Thread.sleep(2000);
	   WebElement signin =driver.findElement(By.id("nav-link-accountList-nav-line-1")) ;
	   Actions act = new Actions (driver);
	   act.moveToElement(signin).perform();
	   
	   WebElement yourAcc = driver.findElement(By.xpath("//span[(text()=\"Your Account\")]"));
	   yourAcc.click();
	   
	} 
	   
	   @AfterTest
	   public void tearDown () {
		   
		   driver.close();
	   }

}
