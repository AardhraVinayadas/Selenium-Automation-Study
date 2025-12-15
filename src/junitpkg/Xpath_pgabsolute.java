package junitpkg;

import java.time.Duration;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_pgabsolute {
	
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
	 
	 driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div[1]/div[1]/form/div[1]/div[1]/input")).sendKeys("abcdQgmail.com");
	 driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div[1]/div[1]/form/div[1]/div[2]/div/input")).sendKeys("Abc@1234");
	 driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div[1]/div[1]/form/div[2]/button")).click();
 }
 
 
 

}

