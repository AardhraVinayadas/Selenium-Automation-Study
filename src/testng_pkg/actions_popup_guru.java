package testng_pkg;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class actions_popup_guru {
	
	
	ChromeDriver driver ;
	
	
	@BeforeTest
	public void setUp (){
		driver = new ChromeDriver ();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
	}
	
	@Test
	public void actionsPopup () throws InterruptedException {
		
		WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		
		Actions act = new Actions(driver) ;
		act.contextClick(rightclick);//right click
		act.perform();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]")).click();//edit
		driver.switchTo().alert().accept();
		
		act.doubleClick(doubleclick);//doubleclick
		act.perform();
		
		Alert al = driver.switchTo().alert();
		System.out.println("alert text  is "+al.getText());
		
		al.accept();
		
		
		
	}
	
	
	@AfterTest
	public void tearDown () {
		
		driver.close();
	}
	

}
