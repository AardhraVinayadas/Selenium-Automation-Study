package junitpkg;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class Dropdown_handling {
	
	
	ChromeDriver driver;
	
	@Before
	public void setUp () {
		driver = new ChromeDriver ();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void dropdownSelection() {
		
		WebElement day = driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		Select datedtls = new Select (day) ;
		datedtls.selectByValue("03");
		
		WebElement month = driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		Select monthdtls = new Select (month);
		monthdtls.selectByContainsVisibleText("APR");
		
		WebElement year = driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
		Select yeardtls = new Select (year);
		yeardtls.selectByValue("1998");
		
	}
	
	@After
	
	public void tearDown () {	
		driver.close();
	}

}
