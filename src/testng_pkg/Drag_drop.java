package testng_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Drag_drop {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp () {
		
		driver= new ChromeDriver ();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
	}
	
	@Test
	public void Dragdrop () {
		WebElement Bank = driver.findElement(By.xpath("//a[(text()=' BANK ')]"));
		WebElement amt1 = driver.findElement(By.xpath("//a[(text()=' 5000 ')]"));
		WebElement sales = driver.findElement(By.xpath("//a[(text()=' SALES ')]"));
		WebElement amt2 = driver.findElement(By.xpath("//a[(text()=' 5000')]"));
		WebElement accDebBank = driver.findElement(By.xpath("//ol[(@id='bank')]/li"));
		WebElement amtDeb = driver.findElement(By.xpath("//ol[contains(@id,'amt7')]/li"));
		WebElement accCredSales = driver.findElement(By.xpath("//ol[(@id='loan')]/li"));
		WebElement amtCred = driver.findElement(By.xpath("//ol[contains(@id,'amt8')]/li"));
		
		
		Actions act = new Actions (driver);
		act.dragAndDrop(Bank, accDebBank);
		act.dragAndDrop(amt1, amtDeb);
		act.dragAndDrop(sales, accCredSales);
		act.dragAndDrop(amt2, amtCred);
		act.perform();
	
		WebElement comment = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[5]"));
		String CommentText = comment.getText();
		System.out.println("The final remark : "+CommentText);
		
		
	}

}
