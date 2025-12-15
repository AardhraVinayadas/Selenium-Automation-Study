package testng_pkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileuploadPg {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup () {
		driver = new ChromeDriver ();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		
		
		
	}
	
	@Test
	public void Robotcls () throws AWTException, InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span")).click();
		Thread.sleep(2000);
		fileupload ("\"C:\\Users\\Aardh\\Documents\\Aardhra CV things\\Aardhra_Cover Letter_opta data.odt\"");
		driver.findElement(By.xpath("//*[@id=\"processTaskTextBtn\"]")).click();
	
		
	}

	private void fileupload(String Filepath) throws AWTException {
		StringSelection str = new StringSelection (Filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
		Robot robo = new Robot ();
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		robo.delay(2000);
		
		robo.keyRelease(KeyEvent.VK_CONTROL);
		robo.keyRelease(KeyEvent.VK_V);
		robo.delay(2000);
		
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
		robo.delay(2000);
		
	}
	
	
	@AfterTest 
	public void teardown () {
		
		driver.close();
	}
	

}
