package testng_pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mouseover_wait_ebay {
	
	
	ChromeDriver driver ;
	
	@BeforeTest
	public void setUp () {
		driver = new ChromeDriver ();
		driver.get("https://www.ebay.com/");
	}
	
	@Test
	public void mouseOver() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait (driver,Duration.ofSeconds(30));
		WebElement ele = driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[4]/a/span"));
		Actions act = new Actions (driver);
		act.moveToElement(ele).perform();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30)); //implicit wait
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[(text()='Cell Phones & Smartphones')]"))).click();
		//WebElement smartphones = driver.findElement(By.xpath("//a[(text()='Cell Phones & Smartphones')]"));
		//smartphones.click();
		
		
	}
	
	@AfterTest
	public void tearDown () {
		
		driver.close();
	}

}

