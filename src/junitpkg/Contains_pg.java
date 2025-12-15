package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contains_pg {
	
	ChromeDriver driver;
	
	@Before
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void Rediff_ () {
		//*contains[(@tagname,'value')]
		WebElement userName = driver.findElement(By.xpath("//input[contains(@name,'name')]"));
		userName.sendKeys("Aardhra Vinyayadas");
		driver.findElement(By.xpath("//input[contains(@value,'Check availability')]")).click();
	
	}
	
	@After
	public void tearDown () {
		
		driver.close();
	}
	

}
