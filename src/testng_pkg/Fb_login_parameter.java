package testng_pkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Fb_login_parameter {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp () {
		
	driver =new ChromeDriver ();	
		
	driver.get("https://www.facebook.com/");
	driver.findElement(By.xpath("html/body/div[3]/div[2]/div/div/div/div/div[3]/div[2]/div/div/div[2]/div/div/div/span/span")).click();
	}
	
	@Parameters ({"email","password"})
	@Test
	public void fb_login_para (String email,String password) {
		
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.findElement(By.name("login")).click();
	}
	
	
	@AfterTest
	public void tearDown () {
		driver.close();
	}

}
