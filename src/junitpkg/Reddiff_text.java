package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Reddiff_text {
	
	
	ChromeDriver driver;
	
	
	@Before
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();	
	}
	
	@Test
	public void Rediff_printtext () {
		
		WebElement ele = driver.findElement(By.xpath("//input[contains(@name,'btnchkavail')]"));
		String text = ele.getAttribute("value");
		System.out.println(text);
	
	}
	@After
	public void tearDown () {
		driver.close();
	}

}
