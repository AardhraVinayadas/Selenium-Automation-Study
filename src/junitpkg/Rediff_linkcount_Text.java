package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediff_linkcount_Text {
	
	
	ChromeDriver driver;

	
	@Before
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
	
	@Test
	public void linkCount_textverify () {
		
		List <WebElement> linkloc = driver.findElements(By.tagName("a"));
		
		int Licount = linkloc.size();
		System.out.println(Licount);
		
		if (Licount == 30) {
			System.out.println("Link count is 30");
		}
		else {		
			System.out.println("Link count not equal to 30");
		}
		

		WebElement textloc = driver.findElement(By.xpath("//h2"));
		String Text =textloc.getText();
		if (Text.equals("Create a Rediffmail account")) {
			
			System.out.println("Create a Rediffmail account - present");
		}
		else {		
			System.out.println("Create a Rediffmail account is absent");
		}
		
		}
		
	@After	
	public void tearDown () {
		
		driver.close();
	}
	
		
	
	
}
