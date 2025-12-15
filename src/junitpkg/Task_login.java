package junitpkg;

import java.util.Scanner;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task_login {
	
	ChromeDriver driver ;
	
	@Before
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://keralaproperty.in/member/login/");
		
	}
	
	@Test
	public void login_Klproperty  () throws Exception {
		Scanner ob = new Scanner (System.in);
		WebElement email = driver.findElement(By.xpath("//input[(@name ='ulogin')]"));
		//System.out.println("Enter Email address");
		email.sendKeys("Leenapk@gmail.com");
		
		WebElement pass = driver.findElement(By.xpath("//input[(@name ='upass')]"));
		//System.out.println("Enter password");
		pass.sendKeys("Leena@123");
		
		driver.findElement(By.xpath("//input[(@id ='sub_logbtn')]")).click();
		Thread.sleep(3000);
		
		String url = driver.getCurrentUrl();
		String loginurl = "https://keralaproperty.in/member/myhome/";
		if(url.equals(loginurl)) {
			System.out.println("Login succesfull");
		}
		else {
			System.out.println("Login Failed");
		}
		
		
		String title =driver.getTitle();
		System.out.println("Page title "+title);
		
		driver.findElement(By.xpath("//a[contains(@href, 'https://keralaproperty.in/member/add-property/')]")).click();
		WebElement District = driver.findElement(By.xpath("//select[(@name ='district')]"));
		
		Select drp = new Select (District);
		drp.selectByContainsVisibleText("Ernakulam");
		
		WebElement logoele =  driver.findElement(By.xpath("//img[contains(@src, 'logo')]"));
		//String logo = logoele.getAttribute("src");
		
		if(logoele.isDisplayed()) {
			System.out.println("Logo present");
		}
		else {
			System.out.println("No logo");
		}
		
		
		
			
	}
	
	@After
	public void tearDown () {
		
		driver.close();
	}

}
