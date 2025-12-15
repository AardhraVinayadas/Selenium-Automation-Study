package project_webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo_pg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		//ChromeDriver
        //EdgeDriver
		
		ChromeDriver driver = new ChromeDriver ();// to open browser
		driver.get("https://www.google.com/"); // to launch web site
		driver.manage().window().maximize(); // to maximize
		//driver.close(); // to close the current tab
		//driver.quit(); // to close all tabs
	}

}
