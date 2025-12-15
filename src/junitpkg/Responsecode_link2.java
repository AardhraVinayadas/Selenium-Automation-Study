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

public class Responsecode_link2 {
	
	ChromeDriver driver;
	
 @Before
 public void setUp () {
	 
	 driver = new ChromeDriver ();
	 driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	 //driver.findElement(By.xpath("html/body/div[3]/div[2]/div/div/div/div/div[3]/div[2]/div/div/div[2]/div/div/div/span/span")).click();
	 
	 driver.manage().window().maximize();
 }
 
 @Test	 
 public void linkdis () throws Exception {
		
		 List <WebElement> li = driver.findElements(By.tagName("a"));
		 int Linkcount = li.size();
		 System.out.println(Linkcount);
		 
		 
		 for (WebElement ele : li) {
			 String link;
			 String linktext; 
			 link = ele.getAttribute("href");
			 linktext = ele.getText();
			 	 
			 URI ob = new URI (link);
			 HttpURLConnection con  = (HttpURLConnection)ob.toURL().openConnection();
			 int resCode = con.getResponseCode();
			 
			 System.out.println(linktext+"--->"+link);
			 if (resCode == 200) {
				 System.out.println(+resCode+" Link is successfull");
			 }
				 else if (resCode == 404) {
					 System.out.println(+resCode+" Link is broken"); 
				 }
				 else {
					 System.out.println(+resCode+" others");
				 }
				 
			 }
			 
		 }
 
 
	@After
	public void tearDown () {
		
	driver.close();	
		
	}
  



	 
	 
	
 }


