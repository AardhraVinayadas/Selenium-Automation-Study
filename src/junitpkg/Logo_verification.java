package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logo_verification {
	

	ChromeDriver driver;
	
	
	@Before
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();	
	}
	
	@Test
	public void Rediff_printtext () {
				WebElement logo = driver.findElement(By.xpath("//img[contains(@title,'Rediffmail')]"));

		if ( logo.isDisplayed()) {
			
			System.out.println("Logo is displayed = Test passed");
		}
		else {
			
			System.out.println("Logo is not displayed = test Failed");
		}
		
	
	}
	@After
	public void tearDown () {
		driver.close();
	}


}
