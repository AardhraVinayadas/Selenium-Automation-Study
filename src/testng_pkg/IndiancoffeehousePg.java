package testng_pkg;



import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class IndiancoffeehousePg {
	
	ChromeDriver driver; 
	
	@BeforeTest
	public void setUp () {
		
		driver = new ChromeDriver ();
		driver.get("https://www.indiancoffeehouse.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void Indian_coffehouse () {

		WebElement logo =driver.findElement(By.xpath("//img[(@class='img-logo')]"));
		if ( logo.isDisplayed()) {
			System.out.println("Logo is present");
		}
		
		else {	
			System.out.println("Logo is not present");
		}
		
		
		WebElement whoweare = driver.findElement(By.xpath("//a[(text()='Who we are')]"));
		whoweare.click();
		
		WebElement aboutUs = driver.findElement(By.xpath("//a[(text()='About us')]"));
		aboutUs.click();
		
		String actualTitle = driver.getTitle();
		String expTitle    = "Indian coffee house";
		if (actualTitle.equalsIgnoreCase(expTitle)) {
			
			System.out.println("Title match and Title  is  : "+actualTitle);
		}else {
			
			System.out.println("Title does not match and Title is : "+actualTitle);
		}
		
		JavascriptExecutor js =  (JavascriptExecutor)driver;//scroll down
		js.executeScript("window.scrollBy(0,550)");
		
		WebElement contact = driver.findElement(By.xpath("//li[(text()=' Contact')]"));
		contact.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement name = driver.findElement(By.xpath("//input[(@placeholder='Name')]"));
		name.sendKeys("Leena");
		
		WebElement phone = driver.findElement(By.xpath("//input[(@placeholder='Phone')]"));
		phone.sendKeys("9894673638");
		
		WebElement email = driver.findElement(By.xpath("//input[(@placeholder='Email')]"));
		email.sendKeys("leena18@gmail.com");
		
		
	}

	@AfterTest
	public void tearDown () {
		driver.close();
		
		}
		

}
