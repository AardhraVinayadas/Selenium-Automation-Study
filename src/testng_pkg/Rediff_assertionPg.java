package testng_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Rediff_assertionPg {
	
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUP () {
		driver = new ChromeDriver ();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}

	
	@Test
	public void checkAvailability () {
		WebElement check = driver.findElement(By.xpath("//input[(@class='btn_checkavail button')]"));
		String actText = check.getAttribute("value");
		String expText = "Check availability";
		System.out.println("Actual Text : "+actText);
		Assert.assertEquals(actText, expText);
		driver.navigate().back();
		driver.navigate().refresh();
	
	}
	
	@AfterTest 
	public void tearDown () {
		
		driver.close();
	}
}
