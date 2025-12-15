package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Reddif_checkavailalibity {
	
	
	ChromeDriver driver;
	
	@Before
	public void  setUp() {
	 driver = new ChromeDriver ();
	 driver.get("https://register.rediff.com/register/register.php?FormName=user_details");		
	}
	
	@Test
	public void check_availabilty () {
		
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div[1]/div[3]/div/input")).sendKeys("aardhra235");
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div[1]/div[4]/input")).click();	
		
	}

}
