package testng_pkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatepickerPg {
	
	ChromeDriver driver ;
	
	@BeforeTest
	public void setup () {
		driver = new ChromeDriver ();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[2]/div[2]/button[2]/p")).click();
		
	}
	
	
	@Test
	public void Datepicker () throws InterruptedException {
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//input[@id='datepicker1']")).click();
		datePickMethod ("December 2025","15" );
		
	}


	private void datePickMethod(String expmonth, String expdate) {
		
		while (true)
		{
		String  month = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
		if (month.equals(expmonth))
				{
			break;
				}
		else {
			
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
		}
		
		}
		
		
		 List <WebElement> dates = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		 
		 for (WebElement d :dates) {
			 String datetext =d.getText();
			 if (datetext.equals(expdate)) {
				 
				 d.click();
			 }
				 
			 
		 }
		 
			
		
		
	}


	
	

}
