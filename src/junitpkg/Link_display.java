package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_display {
	
	ChromeDriver driver ;
	
	@Before
	public void setUp () {
	driver = new ChromeDriver ();
	driver.get("https://www.amazon.in/gp/bestsellers/?ref_=nav_cs_bestsellers");
	driver.manage().window().maximize();
	//driver.findElement(By.xpath("html/body/div[3]/div[2]/div/div/div/div/div[3]/div[2]/div/div/div[2]/div/div/div/span/span")).click();
		
	}
	
	@Test
	public void linkDisplay () {
		
		List<WebElement> Li = driver.findElements(By.tagName("a"));
		
		int linkCount  = Li.size();
		System.out.println("The number of links : "+linkCount);
		System.out.println(Li);
		//int count = 0;
		
		for (WebElement ele : Li) {
			
			//System.out.println("Count ------>"+count);
			//System.out.println(ele.getAttribute("outerHTML"));
			String link = ele.getAttribute("href");
			String linkText = ele.getText();
			System.out.println(linkText+"------>"+link);
			//count = count + 1;
		}
				
	}
	
	
	@After
	public void tearDown () {
		
		driver.close();
		
	}

}
