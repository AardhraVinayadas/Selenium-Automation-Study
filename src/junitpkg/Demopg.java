package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demopg {
	
	ChromeDriver driver ;
	
	@Before  // mouse over after creating method 
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void titleVerification () {
		String expTitle ="Facebook – log in or sign up";
		String actTitle = driver.getTitle();
		if (expTitle.equalsIgnoreCase(actTitle)) {
			
			System.out.println("True");
		}
		
		else {
			System.out.println("False");
		} 
		
	}
	
	@After
	public void tearDown() {
		driver.close();
	}
	
	
	

}
