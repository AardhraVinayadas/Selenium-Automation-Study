package testng_pkg;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven_Pg {
	
	ChromeDriver driver;
	
	
	@BeforeTest
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("html/body/div[3]/div[2]/div/div/div/div/div[3]/div[2]/div/div/div[2]/div/div/div/span/span")).click();
	}
	
	@Test
	public void dataDriven () throws IOException, InterruptedException {
		FileInputStream file = new FileInputStream("C:\\Users\\Aardh\\Documents\\Luminar\\data_driven.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sh = wb.getSheet("Sheet1");
		
		int rowCount = sh.getLastRowNum();
		
		for (int i =1;i<=rowCount;i++) {
			
			String username = sh.getRow(i).getCell(0).getStringCellValue();
			String password = sh.getRow(i).getCell(1).getStringCellValue();
			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(username);
			driver.findElement(By.name("pass")).clear();
			driver.findElement(By.name("pass")).sendKeys(username);
			driver.findElement(By.name("login")).click();
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
			
		}
		
		
		
		
	}

}
