package testng_pkg;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazon_windowswitch {
	
	ChromeDriver driver;
	
	
	@BeforeTest
	public void setUp() {
		
		driver = new ChromeDriver ();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		try {  // because ---not sure if it comes or not
			WebElement ele = driver.findElement(By.xpath("//button[(@type='submit')]"));
				ele.click();
			}
			catch (Exception e){
				
			}
	}
	
	@Test
	public void addTocart () throws InterruptedException {
		
		String Parentwindow = driver.getWindowHandle();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobiles"+Keys.ENTER);
		driver.findElement(By.xpath("//img[(@data-image-index='1')]")).click();
		Thread.sleep(2000);
		
		Set<String> allwindowdetails = driver.getWindowHandles();
		for(String handle : allwindowdetails) {
			
		if (!handle.equalsIgnoreCase(Parentwindow))	{
			driver.switchTo().window(handle);
			
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,500)");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//*[@id=\"add-to-cart-button\"]"))));
;
			driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]")).click();//issue
		}
		
		
		
		}
		
		
		
		
		
		
	}
	
	
	
	

}
