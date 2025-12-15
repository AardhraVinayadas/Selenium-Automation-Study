package junitpkg;



import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecode_link2diff {
	
	ChromeDriver driver;
	
	
	@Before
	public void setUp () {
		
	driver = new ChromeDriver ();
	driver.get("https://www.facebook.com/");
	driver.findElement(By.xpath("html/body/div[3]/div[2]/div/div/div/div/div[3]/div[2]/div/div/div[2]/div/div/div/span/span")).click();
	
	}
	
	
	@Test
	public void fbResponseCode () throws Exception {
		List <WebElement> li = driver.findElements(By.tagName("a"));
		
		for (WebElement ele : li) {
			
			String link = ele.getAttribute("href");
			verifyRC(link);
		}
	
		
	}


	private void verifyRC(String link) throws Exception {
		URI ob = new URI (link);
		HttpURLConnection con =(HttpURLConnection)ob.toURL().openConnection();
		int rescode = con.getResponseCode();
		
		if (rescode == 200) {
			 System.out.println(link+"----> Link is successfull");
		 }
			 else if (rescode == 404) {
				 System.out.println(link+"---->Link is broken"); 
			 }
			 else {
				 System.out.println(link+"-----> others");
			 }	
	}
	
	@After
	public void tearDown () {
		
		driver.close();
	}
	
}

  
