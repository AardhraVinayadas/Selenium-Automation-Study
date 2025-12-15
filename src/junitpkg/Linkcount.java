package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcount {
	
	ChromeDriver driver ;
	
	@Before
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://www.amazon.in/gp/bestsellers/?ref_=nav_cs_bestsellers");
		driver.manage().window().maximize();
	}
	
	@Test
	public void linkCount (){
		
	List <WebElement> Li = driver.findElements(By.tagName("a"));
	int linkCount = Li.size();
	System.out.println("The number of links : "+linkCount);
	}
	
	@After
	
	public void tearDown () {
		
		driver.close();
	}
	

}
