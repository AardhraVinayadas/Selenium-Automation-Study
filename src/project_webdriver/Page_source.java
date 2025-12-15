package project_webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Page_source {

	
	public static String baseurl = "https://www.google.com/";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver ();
		driver.get(baseurl);
		driver.manage().window().maximize();
		String pageSrc = driver.getPageSource();
		
		if (pageSrc.contains("Gmail")) {
			System.out.println("Present");
		}
		else {
			System.out.println("Absent");
		}
		
		
		
		

	}



}
