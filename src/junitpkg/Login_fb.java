package junitpkg;

import java.time.Duration;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_fb {
	
 ChromeDriver driver;
	
 @Before
 
 public void setUp () {
	 
	 driver = new ChromeDriver ();
	 driver.get("https://www.facebook.com/");
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     // need to click on cookie settings
 } 
 
 @Test
 public void loginValidation () {
	 
	 driver.findElement(By.id("email")).sendKeys("abcdQgmail.com");
	 driver.findElement(By.id("pass")).sendKeys("Abc@1234");
	 driver.findElement(By.name("login")).click();
 }
 
 
 

}
