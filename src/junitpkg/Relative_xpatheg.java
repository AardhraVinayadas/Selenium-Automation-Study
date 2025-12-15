package junitpkg;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_xpatheg {
	
	ChromeDriver driver;
	
	
	@Before
	public void setUp () {
	driver = new ChromeDriver ();
	driver.get("https://www.facebook.com/");
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
	}
	
	
	@Test
	public void fbLogin () {
		// relative xpath --> //tagname [@attributename = value']
		driver.findElement(By.xpath("//input[@name = 'email']")).sendKeys("abcd@gmail.com");
		driver.findElement(By.xpath("//input[@id =\"pass\"]")).sendKeys("abc@1213");
		driver.findElement(By.xpath("//button[@name = 'login']")).click();
	}
	
	
	@After
	public void tearDown () {	
	driver.close();
	}
	
	
}
