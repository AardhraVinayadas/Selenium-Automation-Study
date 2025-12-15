package testng_pkg;




import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertion_ebay {
	
	
	ChromeDriver driver ;
	
	
	@BeforeTest 
	public void setUp () {
		
		driver = new ChromeDriver ();
		
		driver.get("https://www.ebay.com/");
		
	}
	
	
	@Test
	public void ebay_Assertion () {
		
		String expTitle = "Electronics, Cars, Fashion, Collectibles & More | eBay";
		String actTitle = driver.getTitle();
		System.out.println("Title : "+actTitle);
		Assert.assertEquals(actTitle, expTitle); // if fails
		System.out.println("Title verification success"); //this will not execute
		
	}
		
		@Test
		
		public void ebay_Logoverification () {
			
			boolean logo = driver.findElement(By.id("gh-logo")).isDisplayed();
			Assert.assertTrue(logo);
			System.out.println("Logo verification success");
			
		}
		
		
		@AfterTest
		
		public void close () {
			
			driver.close();
		}
		 
}
		
		

//		if (actTitle.equalsIgnoreCase(expTitle)) {
//			
//			System.out.println("Title matches and Title : "+actTitle );
//		}else {
//			System.out.println("Title does not match and Title : "+actTitle);
//			
//		}
//		
//		
//		System.out.println("Next Topic");
		
				
	


