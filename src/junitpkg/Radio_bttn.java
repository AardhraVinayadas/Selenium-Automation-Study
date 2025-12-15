package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio_bttn {
	
	ChromeDriver driver;
	
	
	@Before 
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
	
	@Test
	public void radioButtonc() {
		WebElement ele = driver.findElement(By.xpath("//input[@value = 'm']"));
		Boolean gendermale = ele.isSelected(); //to check if is in  selected mode
		if (gendermale) { // boolean
			
			System.out.println("gender selected");
		}
		else {
			
			System.out.println("gender not selected");
		}
	
	}
	
	@After
	public void teardown () {
		
		driver.close();
	}
	

}
