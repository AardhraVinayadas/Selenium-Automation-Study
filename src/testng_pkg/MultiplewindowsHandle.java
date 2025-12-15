package testng_pkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultiplewindowsHandle { 
	
	ChromeDriver driver ;
	
   @BeforeTest
   public void setUp () {
	 driver = new ChromeDriver (); 
	 driver.get("https://demo.guru99.com/popup.php");
	   
   }
   
   @Test
   public void windowhandle () {
	   
	  String parentwndw = driver.getWindowHandle(); //details of first window
	  System.out.println("parent window title "+driver.getTitle());
	  driver.findElement(By.xpath("/html/body/p[1]/a")).click();
	  
	  Set<String> allwindowdetails = driver.getWindowHandles();// all windows details stored as list
	  for(String handle : allwindowdetails) {
		  
		  if(!handle.equals(parentwndw)) {
			driver.switchTo().window(handle);// switch to window  
			driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abc@gmail.com");
			driver.close();
			  
		  }
		  
		  driver.switchTo().window(parentwndw);// switch to parent window
		  	  
	  }
	  
	 }
	  
   @AfterTest
	 public void tearDown () {
		 
		 driver.close();   
   }
	

}
