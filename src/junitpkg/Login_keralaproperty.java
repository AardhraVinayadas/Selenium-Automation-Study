package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_keralaproperty {
	
	
	ChromeDriver driver;
	
	@Before
	public void setUp (){
		driver = new ChromeDriver ();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void loginValidation () {
		
		driver.findElement(By.id("ulogin")).sendKeys("sheina@gmail.com");
		driver.findElement(By.id("upass")).sendKeys("Sh@12346");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	
	@After
	
	public void TestDown () {
		
		driver.close();
	}

}
