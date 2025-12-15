package testng_pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowsertesting {
	
	
	WebDriver driver ;
	
	@Parameters("Browser")
	@BeforeTest
	public void BrowserSetUp (String Browser) {
		
		if(Browser.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver ();
		}
		else if (Browser.equalsIgnoreCase("edge")) {
			
			driver = new EdgeDriver ();
		}
	}	
		
	@Test
	public void googleCrossbrowser () {
		
		driver.get("https://www.google.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[3]/div[2]/div[3]/span/div/div/div/div[3]/div[1]/button[1]/div"))).click();
	
		driver.findElement(By.name("q")).sendKeys("Books",Keys.ENTER);
		
		
		
		
	}
	
	
	@AfterTest
	public void tearDown () {
		
		driver.close();
	}
	
		
		
	

}
