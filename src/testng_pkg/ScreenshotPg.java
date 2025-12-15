package testng_pkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScreenshotPg {
	
	
	ChromeDriver driver ;
	
	@BeforeTest
	public void setUP () {
		
		driver = new ChromeDriver ();
		
		driver.get("file:///C:/Users/Aardh/Desktop/Alert.html");
		
	}
	
	@Test
	public void Screenshot () throws IOException {
		
		File  c = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("C:\\Users\\Aardh\\Documents\\Luminar\\Selenium screenshot\\alertsc.png"));
		
		WebElement button = driver.findElement(By.xpath("//input[(@type='button')]"));
		File buttonImg = button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(buttonImg, new File("./Screenshots/buttonimg.png")); //--->./ is current place
			
		
	}
	
	
	@AfterTest
	public void tearDown () {
		
		driver.close();
	}
 
}
