package testng_pkg;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Trivago_datepicker {
	
	ChromeDriver driver;
	
	
	@BeforeTest
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://www.trivago.in/");
	}
	
	@Test
		public void trivagoDate () {
		
		driver.findElement(By.xpath("//span[(text()='Check-in/out')]")).click();
		
	    Date("January 2026","30");//in
		Date("February 2026","5");//out
		
		
		}


	private void Date(String expmonth , String expdate) {
		
		while(true){
			String month = driver.findElement(By.xpath("/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/h3")).getText();
			if(month.equals(expmonth)) {
				
				break;
			}else {
				
				driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/button[2]/span"));
			}	
		}
		
		List <WebElement> date = driver.findElements(By.xpath("//*[@id=\\\"overlay-root\\\"]/div/section/main/div/div/div/div[2]/div[1]/div/button/time"));
		
		for (WebElement d :date) {
			
			String datetext = d.getText();
			
			if (expdate.equals(datetext)) {
			
				d.click();	
			}	
		}
		
	}
		
	



}
