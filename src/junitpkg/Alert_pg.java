package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_pg {
	
	ChromeDriver driver;
	
	
	@Before 
	public void setUP () {
		
	driver = new ChromeDriver ();	
	driver.get("file:///C:/Users/Aardh/Desktop/Alert.html");	
	}
	
	@Test
	public void alert_Handling () throws Exception {
		
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		Thread.sleep(3000);
		Alert a = driver.switchTo().alert();
		String displayalert = a.getText();//alert interface //switching windows//alert method
		a.accept(); // accept method for yes //or dismiss (); -- No
		
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("Aardhra");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("Vinayadas");
		driver.findElement(By.xpath("/html/body/input[4]")).click();
		System.out.println("The alert displayed is --->"+displayalert);
		
	}
	
	@After
	public void tearDown () {
		
		driver.close();
	} 

}
