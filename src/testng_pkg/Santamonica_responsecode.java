package testng_pkg;



import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Santamonica_responsecode {
	
	ChromeDriver driver ;
	
	int brokencount = 0;
	int sucCount = 0;
	
	@BeforeTest 
	public void setUp () throws Exception {
		driver = new ChromeDriver ();
		driver.get("https://santamonicaedu.in/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("/html/body/div[7]/div/div/div[1]/button/span")).click();
		driver.manage().window().maximize();

	}
	
	@Test
	public void responceCode () throws Exception {
		List <WebElement> li= driver.findElements(By.cssSelector("a[href^='http']"));//learn this//^=starts with
		int count = li.size();
		System.out.println("Total link : "+count);
		
		for (WebElement ele :li) {
			
			String link = ele.getAttribute("href");
			count = li.size();
			verifyRCcode(link);	
		}
		
		System.out.println("=================================");
        System.out.println("Final Broken link count : " + brokencount);
        System.out.println("Final Successful link count : " + sucCount);
	}

	private void verifyRCcode(String link) throws Exception {
		URI ob =new URI (link);
		HttpURLConnection con = (HttpURLConnection)ob.toURL().openConnection();
		int resCode = con.getResponseCode();
		
		
		if (resCode == 404) {
			
			System.out.println("Link is broken");
			brokencount++;
		}
		else if (resCode ==200) {
			System.out.println("Link is successful");
			sucCount++;
		}
			else {
				System.out.println("Others");
			}
		
		}
	

	@AfterTest
	public void tearDown () {
		driver.close();
	}
		
	}
	


